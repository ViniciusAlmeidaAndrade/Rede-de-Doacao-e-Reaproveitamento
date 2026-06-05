package service;

import middleware.LeitorEntrada;
import middleware.Validacoes;
import model.Doador;
import repository.DadosRepository;
import repository.ConexaoBanco;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DoadorService {
    private DadosRepository repository;
    private LeitorEntrada leitor;
    private Validacoes validacoes;

    public DoadorService(DadosRepository repository, LeitorEntrada leitor, Validacoes validacoes) {
        this.repository = repository;
        this.leitor = leitor;
        this.validacoes = validacoes;
    }

    public void cadastrarDoador() {
        System.out.println("\n===== Cadastro de Doador =====");

        String nome = leitor.lerTextoObrigatorio("Nome: ");
        String telefone = leitor.lerTextoObrigatorio("Telefone: ");
        String endereco = leitor.lerTextoObrigatorio("Endereco: ");
        String tipo = leitor.lerOpcaoValida(
                "Tipo de Doador [PF/PJ]: ",
                "tipo de doador",
                new String[]{"PF", "PJ"},
                validacoes
        );
        String email = leitor.lerTextoObrigatorio("Email: ");
        String senha = leitor.lerTextoObrigatorio("Senha: ");

        Doador doador = new Doador(nome, telefone, endereco, tipo, email, senha);
        repository.getDoadores().add(doador);
        salvarDoadorNoBanco(doador);
        System.out.println("Doador cadastrado com sucesso! " + doador);
    }

    public void listarDoadores() {
        System.out.println("\n===== Lista de Doadores =====");
        validacoes.validarListaNaoVazia(repository.getDoadores(), "doadores cadastrados");

        for (Doador doador : repository.getDoadores()) {
            System.out.println(doador);
        }
    }

    private void salvarDoadorNoBanco(Doador doador) {
        String sql = """
            INSERT INTO doadores (id, nome, telefone, endereco, tipo_doador, email, senha)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setInt(1, doador.getId());
            ps.setString(2, doador.getNome());
            ps.setString(3, doador.getTelefone());
            ps.setString(4, doador.getEndereco());
            ps.setString(5, doador.getTipoDoador());
            ps.setString(6, doador.getEmail());
            ps.setString(7, doador.getSenha());

            ps.executeUpdate();

        } catch (SQLException error) {
            System.out.println("Erro ao salvar doador no banco: " + error.getMessage());
        }
    }
}
