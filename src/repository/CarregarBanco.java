package repository;

import middleware.Validacoes;
import model.Beneficiario;
import model.DoacaoEfetivada;
import model.Doador;
import model.ItemDoacao;
import model.Solicitacao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CarregarBanco {
    public static DadosRepository carregar() {
        DadosRepository repository = new DadosRepository();

        try (Connection conexao = ConexaoBanco.conectar()) {
            new Validacoes().validarConexaoBanco(conexao);
            carregarDoadores(conexao, repository);
            carregarBeneficiarios(conexao, repository);
            carregarItens(conexao, repository);
            carregarSolicitacoes(conexao, repository);
            carregarDoacoesEfetivadas(conexao, repository);

        } catch (SQLException e) {
            System.out.println("Erro ao carregar dados do banco: " + e.getMessage());
        }

        return repository;
    }

    private static void carregarDoadores(Connection conexao, DadosRepository repository) throws SQLException {
        String sql = "SELECT id, nome, telefone, endereco, tipo_doador, email, senha FROM doadores";

        try (Statement statement = conexao.createStatement();
             ResultSet resultado = statement.executeQuery(sql)) {

            while (resultado.next()) {
                Doador doador = new Doador(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getString("telefone"),
                        resultado.getString("endereco"),
                        resultado.getString("tipo_doador"),
                        resultado.getString("email"),
                        resultado.getString("senha")
                );

                repository.getDoadores().add(doador);
            }
        }
    }

    private static void carregarBeneficiarios(Connection conexao, DadosRepository repository) throws SQLException {
        String sql = "SELECT id, nome, telefone, endereco, tipo_beneficiario, prioridade, email, senha FROM beneficiarios";

        try (Statement statement = conexao.createStatement();
             ResultSet resultado = statement.executeQuery(sql)) {

            while (resultado.next()) {
                Beneficiario beneficiario = new Beneficiario(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getString("telefone"),
                        resultado.getString("endereco"),
                        resultado.getString("tipo_beneficiario"),
                        resultado.getString("prioridade"),
                        resultado.getString("email"),
                        resultado.getString("senha")
                );

                repository.getBeneficiarios().add(beneficiario);
            }
        }
    }

    private static void carregarItens(Connection conexao, DadosRepository repository) throws SQLException {
        String sql = "SELECT id, nome, categoria, descricao, quantidade, conservacao, data_cadastro, status, doador_id FROM itens_doacao";

        try (Statement statement = conexao.createStatement();
             ResultSet resultado = statement.executeQuery(sql)) {

            while (resultado.next()) {
                Doador doador = buscarDoadorPorId(repository, resultado.getInt("doador_id"));

                if (doador == null) {
                    System.out.println("Item ignorado: doador nao encontrado para o ID " + resultado.getInt("doador_id"));
                    continue;
                }

                ItemDoacao item = new ItemDoacao(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getString("categoria"),
                        resultado.getString("descricao"),
                        resultado.getInt("quantidade"),
                        resultado.getString("conservacao"),
                        resultado.getString("data_cadastro"),
                        resultado.getString("status"),
                        doador
                );

                repository.getItens().add(item);
            }
        }
    }

    private static void carregarSolicitacoes(Connection conexao, DadosRepository repository) throws SQLException {
        String sql = "SELECT id, beneficiario_id, item_id, quantidade_solicitada, justificativa, status, data_solicitacao FROM solicitacoes";

        try (Statement statement = conexao.createStatement();
             ResultSet resultado = statement.executeQuery(sql)) {

            while (resultado.next()) {
                Beneficiario beneficiario = buscarBeneficiarioPorId(repository, resultado.getInt("beneficiario_id"));
                ItemDoacao item = buscarItemPorId(repository, resultado.getInt("item_id"));

                if (beneficiario == null || item == null) {
                    System.out.println("Solicitacao ignorada: beneficiario ou item nao encontrado.");
                    continue;
                }

                Solicitacao solicitacao = new Solicitacao(
                        resultado.getInt("id"),
                        beneficiario,
                        item,
                        resultado.getInt("quantidade_solicitada"),
                        resultado.getString("justificativa"),
                        resultado.getString("status"),
                        resultado.getString("data_solicitacao")
                );

                repository.getSolicitacoes().add(solicitacao);
            }
        }
    }

    private static void carregarDoacoesEfetivadas(Connection conexao, DadosRepository repository) throws SQLException {
        String sql = "SELECT id, item_id, quantidade_entregue, doador_id, beneficiario_id, data_entrega FROM doacoes_efetivadas";

        try (Statement statement = conexao.createStatement();
             ResultSet resultado = statement.executeQuery(sql)) {

            while (resultado.next()) {
                ItemDoacao item = buscarItemPorId(repository, resultado.getInt("item_id"));
                Doador doador = buscarDoadorPorId(repository, resultado.getInt("doador_id"));
                Beneficiario beneficiario = buscarBeneficiarioPorId(repository, resultado.getInt("beneficiario_id"));

                if (item == null || doador == null || beneficiario == null) {
                    System.out.println("Doacao ignorada: item, doador ou beneficiario nao encontrado.");
                    continue;
                }

                DoacaoEfetivada doacao = new DoacaoEfetivada(
                        resultado.getInt("id"),
                        item,
                        resultado.getInt("quantidade_entregue"),
                        doador,
                        beneficiario,
                        resultado.getString("data_entrega")
                );

                repository.getDoacoesEfetivadas().add(doacao);
            }
        }
    }

    private static Doador buscarDoadorPorId(DadosRepository repository, int idDoador) {
        for (Doador doador : repository.getDoadores()) {
            if (doador.getId() == idDoador) {
                return doador;
            }
        }

        return null;
    }

    private static Beneficiario buscarBeneficiarioPorId(DadosRepository repository, int idBeneficiario) {
        for (Beneficiario beneficiario : repository.getBeneficiarios()) {
            if (beneficiario.getId() == idBeneficiario) {
                return beneficiario;
            }
        }

        return null;
    }

    private static ItemDoacao buscarItemPorId(DadosRepository repository, int idItem) {
        for (ItemDoacao item : repository.getItens()) {
            if (item.getId() == idItem) {
                return item;
            }
        }

        return null;
    }
}
