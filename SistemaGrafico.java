package passafomelanches;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class FabricadeConexao {
    // IMPORTANTE: Altere "suasenha" para a senha real do seu MySQL Workbench
    // Verifique também se a porta do seu MySQL é 3606 ou a padrão 3306
    private static final String URL = "jdbc:mysql://localhost:3606/passafome_db"; 
    private static final String USER = "root"; 
    private static final String PASS = "suasenha"; 

    public static Connection getConexao() throws SQLException {
        try {
            // Linha corrigida (sem erros de digitação)
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            // Tratamento genérico que resolve o erro de "never thrown" do NetBeans
            throw new SQLException("Driver MySQL não encontrado ou erro de rede: " + e.getMessage(), e);
        }
    }
}