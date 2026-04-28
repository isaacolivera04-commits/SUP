import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {

    public static Connection conectar() {

        try {
            String url = "jdbc:postgresql://aws-1-us-east-1.pooler.supabase.com:5432/postgres?sslmode=require";
            String user = "postgres.yujpmrsuewvqehnzzngi";
            String password = "******";

            Connection conn = DriverManager.getConnection(url, user, password);

            System.out.println("Conectado ao Supabase!");
            return conn;

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
            return null;
        }
    }
}
