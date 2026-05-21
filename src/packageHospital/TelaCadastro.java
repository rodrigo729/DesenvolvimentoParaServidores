package packageHospital;

import java.awt.Font;
import java.awt.HeadlessException;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 * Tela de Cadastro de usuários no Sistema Hospital
 * Aplica: Swing GUI, ActionListener, JOptionPane, conexão com banco
 */
public class TelaCadastro extends JFrame {

    // Atributos de tela - ENCAPSULAMENTO
    private final JPanel         tela;
    private final JTextField     txtNome;
    private final JTextField     txtUsuario;
    private final JPasswordField passSenha;
    private final JPasswordField passConfSenha;

    // Validações de usuário e cadastro
    private boolean usuarioValido;
    private boolean cadastroValido;

    // Mensagens para JOptionPane
    private String mensagemJOption;
    private int    mensagemTipo = 0; // 0 = ERROR, 1 = INFORMATION

    // Método construtor
    public TelaCadastro() {
        setLocationRelativeTo(null);
        setResizable(false);
        setTitle("Cadastro");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(500, 200, 426, 240);

        tela = new JPanel();
        tela.setBackground(SystemColor.gray);
        setContentPane(tela);
        tela.setLayout(null);

        // Label título
        JLabel lblTitulo = new JLabel("Informar campos para cadastro");
        lblTitulo.setBounds(60, 0, 320, 39);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        tela.add(lblTitulo);

        // Nome
        JLabel lblNome = new JLabel("Nome:");
        lblNome.setBounds(24, 50, 80, 15);
        tela.add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(120, 48, 219, 19);
        txtNome.setColumns(10);
        tela.add(txtNome);

        // Usuário
        JLabel lblUsuario = new JLabel("Usuário:");
        lblUsuario.setBounds(24, 75, 80, 15);
        tela.add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(120, 73, 219, 19);
        txtUsuario.setColumns(10);
        tela.add(txtUsuario);

        // Senha
        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setBounds(24, 100, 80, 15);
        tela.add(lblSenha);

        passSenha = new JPasswordField();
        passSenha.setBounds(120, 98, 219, 19);
        tela.add(passSenha);

        // Confirmar Senha
        JLabel lblConfSenha = new JLabel("Confirmar Senha:");
        lblConfSenha.setBounds(24, 125, 110, 15);
        tela.add(lblConfSenha);

        passConfSenha = new JPasswordField();
        passConfSenha.setBounds(120, 123, 219, 19);
        tela.add(passConfSenha);

        // Botão Cancelar
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(50, 160, 117, 25);
        tela.add(btnCancelar);

        // Botão Cadastrar
        JButton btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setBounds(200, 160, 117, 25);
        tela.add(btnCadastrar);

        // -------------------------------------------------------
        // AÇÃO DO BOTÃO CANCELAR - volta para o Login
        // -------------------------------------------------------
        btnCancelar.addActionListener((ActionEvent e) -> {
            TelaLogin tLogin = new TelaLogin();
            tLogin.abreTela();
            dispose();
        });

        // -------------------------------------------------------
        // AÇÃO DO BOTÃO CADASTRAR
        // -------------------------------------------------------
        btnCadastrar.addActionListener((ActionEvent e) -> {
            try {
                Usuario usu = new Usuario();
                usu.setNome(txtNome.getText());
                usu.setUsuario(txtUsuario.getText());
                usu.setSenha(new String(passSenha.getPassword()));

                // Validações de preenchimento
                if ("".equals(usu.getNome())) {
                    mensagemJOption = "Campo nome precisa ser informado!";
                    mensagemTipo    = 0;

                } else if ("".equals(usu.getUsuario())) {
                    mensagemJOption = "Campo usuário precisa ser informado!";
                    mensagemTipo    = 0;

                } else if ("".equals(usu.getSenha())) {
                    mensagemJOption = "Campo senha precisa ser informado!";
                    mensagemTipo    = 0;

                } else if (!usu.getSenha().equals(new String(passConfSenha.getPassword()))) {
                    mensagemJOption = "Campos senha e confirmação de senha não coincidem!";
                    mensagemTipo    = 0;

                } else if (!usu.verificaPadraoSenha(usu.getSenha())) {
                    mensagemJOption = "O campo senha deve ter no mínimo 6 caracteres!";
                    mensagemTipo    = 0;

                } else {
                    // Verifico duplicidade de usuário no banco
                    usuarioValido = usu.verificaUsuario(usu.getUsuario());

                    if (usuarioValido) {
                        mensagemJOption = "Usuário já existente na base de dados!";
                        mensagemTipo    = 0;
                    } else {
                        // Cadastra o usuário no banco de dados
                        cadastroValido = usu.cadastraUsuario(
                                usu.getNome(),
                                usu.getUsuario(),
                                usu.getSenha());

                        if (cadastroValido) {
                            mensagemJOption = "Usuário cadastrado corretamente!";
                            mensagemTipo    = 1;
                        } else {
                            mensagemJOption = "Problemas ao inserir o usuário!";
                            mensagemTipo    = 0;
                        }
                    }
                }

                // Exibe a mensagem
                JOptionPane.showMessageDialog(null,
                        mensagemJOption, "Atenção", mensagemTipo);

                // Se cadastro OK, volta para o Login
                if (mensagemTipo == 1) {
                    TelaLogin tLogin = new TelaLogin();
                    tLogin.abreTela();
                    dispose();
                }

            } catch (HeadlessException ec) {
                System.out.println("Erro no cadastro do usuário " + ec.getMessage());
            }
        });
    }

    public void abreTela() {
        TelaCadastro panelCadastro = new TelaCadastro();
        panelCadastro.setVisible(true);
    }
}
