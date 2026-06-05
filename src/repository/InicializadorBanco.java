package repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class InicializadorBanco {

    public static void inicializar() {
        try (Connection conexao = ConexaoBanco.conectar();
             Statement statement = conexao.createStatement()) {

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS doadores (
                        id INTEGER PRIMARY KEY,
                        nome TEXT NOT NULL,
                        telefone TEXT NOT NULL,
                        endereco TEXT NOT NULL,
                        tipo_doador TEXT NOT NULL,
                        email TEXT NOT NULL,
                        senha TEXT NOT NULL
                    )
                    """);

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS beneficiarios (
                        id INTEGER PRIMARY KEY,
                        nome TEXT NOT NULL,
                        telefone TEXT NOT NULL,
                        endereco TEXT NOT NULL,
                        tipo_beneficiario TEXT NOT NULL,
                        prioridade TEXT NOT NULL,
                        email TEXT NOT NULL,
                        senha TEXT NOT NULL
                    )
                    """);

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS itens_doacao (
                        id INTEGER PRIMARY KEY,
                        nome TEXT NOT NULL,
                        categoria TEXT NOT NULL,
                        descricao TEXT NOT NULL,
                        quantidade INTEGER NOT NULL,
                        conservacao TEXT NOT NULL,
                        data_cadastro TEXT NOT NULL,
                        status TEXT NOT NULL,
                        doador_id INTEGER NOT NULL,
                        FOREIGN KEY (doador_id) REFERENCES doadores(id)
                    )
                    """);

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS solicitacoes (
                        id INTEGER PRIMARY KEY,
                        beneficiario_id INTEGER NOT NULL,
                        item_id INTEGER NOT NULL,
                        quantidade_solicitada INTEGER NOT NULL,
                        justificativa TEXT NOT NULL,
                        status TEXT NOT NULL,
                        data_solicitacao TEXT NOT NULL,
                        FOREIGN KEY (beneficiario_id) REFERENCES beneficiarios(id),
                        FOREIGN KEY (item_id) REFERENCES itens_doacao(id)
                    )
                    """);

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS doacoes_efetivadas (
                        id INTEGER PRIMARY KEY,
                        item_id INTEGER NOT NULL,
                        quantidade_entregue INTEGER NOT NULL,
                        doador_id INTEGER NOT NULL,
                        beneficiario_id INTEGER NOT NULL,
                        data_entrega TEXT NOT NULL,
                        FOREIGN KEY (item_id) REFERENCES itens_doacao(id),
                        FOREIGN KEY (doador_id) REFERENCES doadores(id),
                        FOREIGN KEY (beneficiario_id) REFERENCES beneficiarios(id)
                    )
                    """);

        } catch (SQLException e) {
            System.out.println("Erro ao inicializar banco de dados: " + e.getMessage());
        }
    }
}
