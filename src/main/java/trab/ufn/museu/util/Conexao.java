package trab.ufn.museu.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Conexao {

    public static Connection getConexao() throws SQLException {
        Properties config = new Properties();
        try (FileInputStream arquivo = new FileInputStream("db.properties")) {
            config.load(arquivo);
        } catch (IOException e) {
            throw new SQLException("Arquivo db.properties não encontrado. Copie o db.properties.example.");
        }
        return DriverManager.getConnection(
                config.getProperty("db.url"),
                config.getProperty("db.usuario"),
                config.getProperty("db.senha"));
    }
}
