package service;

import middleware.LeitorEntrada;
import middleware.Validacoes;
import model.Beneficiario;
import repository.ConexaoBanco;
import repository.DadosRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BeneficiarioService {
    private DadosRepository repository;
    private LeitorEntrada leitor;
    private Validacoes validacoes;

    public BeneficiarioService(DadosRepository repository, LeitorEntrada leitor, Validacoes validacoes) {
        this.repository = repository;
        this.leitor = leitor;
        this.validacoes = validacoes;
    }

    public void cadastrarBeneficiario() {
        System.out.println("\n===== Cadastro de Beneficiário =====");

        String nome = leitor.lerTextoObrigatorio("Nome: ");
        String telefone = leitor.lerTextoObrigatorio("Telefone: ");
        String endereco = leitor.lerTextoObrigatorio("Endereco: ");
        String tipoBeneficiario = leitor.lerOpcaoValida("Tipo de Beneficiario [Familia/ONG/Escola/Abrigo]: ",
                "tipo de beneficiario",
                new String[]{"Familia", "ONG", "Escola", "Abrigo"},
                validacoes
        );
        String prioridade = leitor.lerOpcaoValida("Prioridade [Alta/Media/Baixa]: ",
                "prioridade",
                new String[]{"Alta", "Media", "Baixa"},
                validacoes
        );
        String email = leitor.lerTextoObrigatorio("Email: ");
        String senha = leitor.lerTextoObrigatorio("Senha: ");

        Beneficiario beneficiario = new Beneficiario(nome, telefone, endereco, tipoBeneficiario, prioridade, email, senha);
        repository.getBeneficiarios().add(beneficiario);
        salvarBeneficiarioNoBanco(beneficiario);
        System.out.println("Beneficiário cadastrado com sucesso! " + beneficiario);
    }

    public void listarBeneficiarios() {
        System.out.println("\n===== Lista de Beneficiários =====");
        validacoes.validarListaNaoVazia(repository.getBeneficiarios(), "beneficiarios cadastrados");

        for (Beneficiario b : repository.getBeneficiarios()) {
            System.out.println(b);
        }
    }

    private void salvarBeneficiarioNoBanco(Beneficiario beneficiario) {
        String sql = """
            INSERT INTO beneficiarios (id, nome, telefone, endereco, tipo_beneficiario, prioridade, email, senha)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setInt(1, beneficiario.getId());
            ps.setString(2, beneficiario.getNome());
            ps.setString(3, beneficiario.getTelefone());
            ps.setString(4, beneficiario.getEndereco());
            ps.setString(5, beneficiario.getTipoBeneficiario());
            ps.setString(6, beneficiario.getPrioridade());
            ps.setString(7, beneficiario.getEmail());
            ps.setString(8, beneficiario.getSenha());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao salvar beneficiario no banco: " + e.getMessage());
        }
    }
}
