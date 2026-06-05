package service;

import exception.RegraDeNegocioException;
import middleware.LeitorEntrada;
import middleware.Validacoes;
import model.Doador;
import model.ItemDoacao;
import repository.ConexaoBanco;
import repository.DadosRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ItemDoacaoService {
    private DadosRepository repository;
    private LeitorEntrada leitor;
    private Validacoes validacoes;

    public ItemDoacaoService(DadosRepository repository, LeitorEntrada leitor, Validacoes validacoes) {
        this.repository = repository;
        this.leitor = leitor;
        this.validacoes = validacoes;
    }

    public void cadastrarItem() {
        System.out.println("\n===== Cadastro de Item para Doação =====");

        String nome = leitor.lerTextoObrigatorio("Nome do item: ");
        String categoria = leitor.lerOpcaoValida(
                "Categoria [Roupa/Alimento/Movel/Material Escolar/Outro]: ",
                "categoria",
                new String[]{"Roupa", "Alimento", "Movel", "Material Escolar", "Outro"},
                validacoes
        );
        String descricao = leitor.lerTextoObrigatorio("Descricao: ");
        int quantidade = leitor.lerInteiro("Quantidade: ");
        validacoes.validarQuantidade(quantidade, "quantidade");

        String conservacao = leitor.lerOpcaoValida(
                "Estado de conservacao [Novo/Bom/Regular]: ",
                "estado de conservacao",
                new String[]{"Novo", "Bom", "Regular"},
                validacoes
        );
        String dataCadastro = leitor.lerTextoObrigatorio("Data de cadastro [dd/mm/aaaa]: ");

        System.out.println("==== Doadores Cadastrados ====\n");

        validacoes.validarListaNaoVazia(repository.getDoadores(), "doadores cadastrados");
        for(Doador doador : repository.getDoadores()){
            System.out.println(doador);
        }
        int idDoador = leitor.lerInteiro("Informe o ID do doador: ");
        Doador doador = buscarDoadorPorId(idDoador);

        ItemDoacao item = new ItemDoacao(
                nome,
                categoria,
                descricao,
                quantidade,
                conservacao,
                dataCadastro,
                "Disponivel",
                doador
        );
        repository.getItens().add(item);
        salvarItemNoBanco(item);
        System.out.println("Item cadastrado com sucesso! " + item);
    }

    public void listarItens() {
        System.out.println("\n===== Lista de Itens =====");
        validacoes.validarListaNaoVazia(repository.getItens(), "itens cadastrados");

        for (ItemDoacao i : repository.getItens()) {
            System.out.println(i);
        }
    }

    public void listarItensDisponiveis() {
        List<ItemDoacao> itensDisponiveis = new ArrayList<>();

        for (ItemDoacao item : repository.getItens()) {
            if (item.getStatus().equalsIgnoreCase("Disponivel")) {
                itensDisponiveis.add(item);
            }
        }

        validacoes.validarListaNaoVazia(itensDisponiveis, "itens disponiveis");

        System.out.println("\n===== Itens Disponiveis =====");
        for (ItemDoacao item : itensDisponiveis) {
            System.out.println(item);
        }
    }

    public void filtrarItensPorCategoria() {
        validacoes.validarListaNaoVazia(repository.getItens(), "itens cadastrados");

        String categoria = leitor.lerOpcaoValida(
                "Categoria para filtro [Roupa/Alimento/Movel/Material Escolar/Outro]: ",
                "categoria",
                new String[]{"Roupa", "Alimento", "Movel", "Material Escolar", "Outro"},
                validacoes
        );

        List<ItemDoacao> itensFiltrados = new ArrayList<>();

        for (ItemDoacao item : repository.getItens()) {
            if (item.getCategoria().equalsIgnoreCase(categoria)) {
                itensFiltrados.add(item);
            }
        }

        if (itensFiltrados.isEmpty()) {
            throw new RegraDeNegocioException("Nenhum item encontrado para a categoria informada.");
        }

        System.out.println("\n===== Itens Filtrados por Categoria =====");
        for (ItemDoacao item : itensFiltrados) {
            System.out.println(item);
        }
    }

    public void filtrarItensPorStatus() {
        validacoes.validarListaNaoVazia(repository.getItens(), "itens cadastrados");

        String status = leitor.lerOpcaoValida(
                "Status para filtro [Disponivel/Esgotado]: ",
                "status",
                new String[]{"Disponivel", "Esgotado"},
                validacoes
        );

        List<ItemDoacao> itensFiltrados = new ArrayList<>();

        for (ItemDoacao item : repository.getItens()) {
            if (item.getStatus().equalsIgnoreCase(status)) {
                itensFiltrados.add(item);
            }
        }

        if (itensFiltrados.isEmpty()) {
            throw new RegraDeNegocioException("Nenhum item encontrado para o status informado.");
        }

        System.out.println("\n===== Itens Filtrados por Status =====");
        for (ItemDoacao item : itensFiltrados) {
            System.out.println(item);
        }
    }

    public ItemDoacao buscarItemPorId(int id) {
        for (ItemDoacao item : repository.getItens()) {
            if (item.getId() == id) {
                return item;
            }
        }

        throw new RegraDeNegocioException("Item nao encontrado para o ID informado.");
    }

    public Doador buscarDoadorPorId(int idDoador){
        for (Doador doador : repository.getDoadores()) {
            if (doador.getId() == idDoador) {
                return doador;
            }
        }
        throw new RegraDeNegocioException("Doador com esse ID nao foi encontrado .");
    }

    private void salvarItemNoBanco(ItemDoacao item) {
        String sql = """
            INSERT INTO itens_doacao (
                id, nome, categoria, descricao, quantidade, conservacao, data_cadastro, status, doador_id
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setInt(1, item.getId());
            ps.setString(2, item.getNome());
            ps.setString(3, item.getCategoria());
            ps.setString(4, item.getDescricao());
            ps.setInt(5, item.getQuantidade());
            ps.setString(6, item.getConservacao());
            ps.setString(7, item.getDataCadastro());
            ps.setString(8, item.getStatus());
            ps.setInt(9, item.getDoador().getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao salvar item no banco: " + e.getMessage());
        }
    }

    private void atualizarItemNoBanco(ItemDoacao item) {
        String sql = """
            UPDATE itens_doacao SET quantidade = ?, status = ? WHERE id = ?
            """;

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, item.getQuantidade());
            comando.setString(2, item.getStatus());
            comando.setInt(3, item.getId());

            comando.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar item no banco: " + e.getMessage());
        }
    }

    public void baixarEstoque(ItemDoacao item, int quantidade) {
        validacoes.validarEstoque(quantidade, item);
        item.setQuantidade(item.getQuantidade() - quantidade);
        atualizarStatusConformeEstoque(item);
        atualizarItemNoBanco(item);
    }

    public void atualizarStatusConformeEstoque(ItemDoacao item) {
        if (item.getQuantidade() <= 0) {
            item.setStatus("Esgotado");
        } else {
            item.setStatus("Disponivel");
        }
    }
}
