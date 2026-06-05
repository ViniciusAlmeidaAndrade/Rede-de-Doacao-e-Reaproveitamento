package repository;

import exception.RegraDeNegocioException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {
    private static String url = "jdbc:sqlite:data/rede_doacao.db";

    public static Connection conectar() {
        try {
            return DriverManager.getConnection(url);
        } catch (SQLException e) {
            throw new RegraDeNegocioException("Erro ao conectar com o banco de dados: " + e.getMessage());
        }
    }
}
