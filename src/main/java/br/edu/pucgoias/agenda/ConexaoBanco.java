package br.edu.pucgoias.agenda;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConexaoBanco {
    private static final String URL_PADRAO = "jdbc:mysql://localhost:3306/agenda_telefonica"
            + "?useSSL=false&serverTimezone=America/Sao_Paulo&allowPublicKeyRetrieval=true";
    private static final String USUARIO_PADRAO = "root";
    private static final String SENHA_PADRAO = "";

    private ConexaoBanco() {
    }

    public static Connection conectar() throws SQLException {
        String url = lerConfiguracao("AGENDA_DB_URL", URL_PADRAO);
        String usuario = lerConfiguracao("AGENDA_DB_USER", USUARIO_PADRAO);
        String senha = lerConfiguracao("AGENDA_DB_PASSWORD", SENHA_PADRAO);
        return DriverManager.getConnection(url, usuario, senha);
    }

    private static String lerConfiguracao(String chave, String valorPadrao) {
        String valor = System.getenv(chave);
        if (valor == null || valor.trim().isEmpty()) {
            return valorPadrao;
        }
        return valor;
    }
}
