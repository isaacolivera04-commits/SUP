import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

class Conexaobd {
    private static final String URL = "jdbc:mysql://localhost:3306/bibliotecabd";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conectado com sucesso!");
            return conn;
        } catch (SQLException e) {
            throw new RuntimeException("Erro na conexão com o banco de dados", e);
        }
    }
}