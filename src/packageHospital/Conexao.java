package packageHospital;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Classe responsável pela conexão com o banco de dados MySQL
 * @author Sistema Hospital
 */
public class Conexao {

    // Atributos de conexão ligados às bibliotecas importadas
    public Connection con = null;
    public Statement  stmt = null;
    public ResultSet  resultset = null;

    // Atributos de configuração da conexão
    private final String servidor = "jdbc:mysql://127.0.0.1:3306/hospital";
    private final String usuario  = "root";
    private final String senha    = "";           // ajuste para sua senha do MySQL
    private final String driver   = "com.mysql.cj.jdbc.Driver";

    // Método de abertura da conexão com banco de dados
    public Connection abrirConexao() {
        try {
            Class.forName(driver);
            con  = DriverManager.getConnection(servidor, usuario, senha);
            stmt = con.createStatement();
            System.out.println("Conexão aberta com sucesso");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Erro ao acessar banco de dados, verifique! " + e.getMessage());
        }
        return con;
    }

    // Método de fechamento da conexão com o banco de dados
    public void fecharConexao() {
        try {
            con.close();
            System.out.println("Conexão finalizada com sucesso");
        } catch (SQLException e) {
            System.out.println("Erro ao encerrar conexão " + e.getMessage());
        }
    }
}
