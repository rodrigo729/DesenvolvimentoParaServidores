package packageHospital;

import java.sql.SQLException;

/**
 * Classe que representa o usuário do sistema com operações no banco de dados
 * Aplica: encapsulamento, getters/setters, sobrecarga de método
 */
public class Usuario {

    // Atributos privados - ENCAPSULAMENTO
    private String  nome;
    private String  usuario;
    private String  senha;

    // Atributos de retorno do banco de dados
    private boolean resultUsuario;
    private boolean resultCadastro;
    private boolean resultadoPadraoSenha;

    // -------------------------------------------------------
    // GETTERS e SETTERS
    // -------------------------------------------------------
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    // -------------------------------------------------------
    // Verifica tamanho mínimo da senha (mínimo 6 caracteres)
    // -------------------------------------------------------
    public boolean verificaPadraoSenha(String senha) {
        if (senha.length() < 6) {
            resultadoPadraoSenha = false;
        } else {
            resultadoPadraoSenha = true;
        }
        return resultadoPadraoSenha;
    }

    // -------------------------------------------------------
    // SOBRECARGA DE MÉTODO: verificaUsuario com usuário E senha (Login)
    // -------------------------------------------------------
    public boolean verificaUsuario(String usuario, String senha) {
        Conexao banco = new Conexao();
        try {
            banco.abrirConexao();
            banco.stmt = banco.con.createStatement();

            banco.resultset = banco.stmt.executeQuery(
                "SELECT * FROM usuario " +
                "WHERE usuario = '" + usuario + "' " +
                "AND senha = md5('" + senha + "')"
            );

            if (banco.resultset.next()) {
                resultUsuario = true;
            } else {
                resultUsuario = false;
            }

            banco.fecharConexao();

        } catch (SQLException ec) {
            System.out.println("Erro ao consultar usuário " + ec.getMessage());
        }
        return resultUsuario;
    }

    // -------------------------------------------------------
    // SOBRECARGA DE MÉTODO: verificaUsuario só com usuário (Cadastro - evita duplicidade)
    // -------------------------------------------------------
    public boolean verificaUsuario(String usuario) {
        Conexao banco = new Conexao();
        try {
            banco.abrirConexao();
            banco.stmt = banco.con.createStatement();

            banco.resultset = banco.stmt.executeQuery(
                "SELECT * FROM usuario " +
                "WHERE usuario = '" + usuario + "'"
            );

            if (banco.resultset.next()) {
                resultUsuario = true;
            } else {
                resultUsuario = false;
            }

            banco.fecharConexao();

        } catch (SQLException ec) {
            System.out.println("Erro ao consultar usuário " + ec.getMessage());
        }
        return resultUsuario;
    }

    // -------------------------------------------------------
    // Cadastra um novo usuário no banco de dados
    // -------------------------------------------------------
    public boolean cadastraUsuario(String nome, String usuario, String senha) {
        Conexao banco = new Conexao();
        try {
            banco.abrirConexao();
            banco.stmt = banco.con.createStatement();

            banco.stmt.execute(
                "INSERT INTO usuario (nome, usuario, senha) " +
                "VALUES ('" + nome + "','" + usuario + "', md5('" + senha + "'))"
            );

            resultCadastro = true;
            banco.fecharConexao();

        } catch (SQLException ec) {
            System.out.println("Erro ao inserir o usuário " + ec.getMessage());
            resultCadastro = false;
        }
        return resultCadastro;
    }
}
