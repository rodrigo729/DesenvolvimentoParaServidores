package packageHospital;

import java.awt.Font;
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
 * Tela de Login do Sistema Hospital
 * Aplica: Swing GUI, ActionListener, JOptionPane, conexão com banco
 */
public class TelaLogin extends JFrame {

    // Atributos de tela - ENCAPSULAMENTO
    private final JPanel         panelTela;
    private final JTextField     txtUsuario;
    private final JPasswordField pswSenha;

    // Validar se o usuário está correto
    private boolean usuarioValido;

    // Método construtor
    public TelaLogin() {
        setLocationRelativeTo(null);
        setResizable(false);
        setTitle("Login - Sistema Hospital");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(500, 200, 426, 212);

        panelTela = new JPanel();
        panelTela.setBackground(SystemColor.gray);
        setContentPane(panelTela);
        panelTela.setLayout(null);

        // Label título
        JLabel lblTitulo = new JLabel("SISTEMA HOSPITAL");
        lblTitulo.setBounds(120, 0, 200, 39);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        panelTela.add(lblTitulo);

        // Labels e campos
        JLabel lblUsuario = new JLabel("Usuário:");
        lblUsuario.setBounds(24, 55, 80, 15);
        panelTela.add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(112, 53, 219, 19);
        txtUsuario.setColumns(10);
        panelTela.add(txtUsuario);

        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setBounds(24, 82, 80, 15);
        panelTela.add(lblSenha);

        pswSenha = new JPasswordField();
        pswSenha.setBounds(112, 80, 219, 19);
        panelTela.add(pswSenha);

        // Botão Entrar
        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setBounds(200, 126, 117, 25);
        panelTela.add(btnEntrar);

        // Botão Cadastrar
        JButton btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setBounds(50, 126, 117, 25);
        panelTela.add(btnCadastrar);

        // -------------------------------------------------------
        // AÇÃO DO BOTÃO ENTRAR
        // -------------------------------------------------------
        btnEntrar.addActionListener((ActionEvent e) -> {
            // Instancio a classe usuario
            Usuario usu = new Usuario();
            usu.setUsuario(txtUsuario.getText());
            usu.setSenha(new String(pswSenha.getPassword()));

            // Validação: campo usuário vazio
            if ("".equals(txtUsuario.getText())) {
                JOptionPane.showMessageDialog(null,
                        "Campo usuário precisa ser informado!",
                        "Atenção", JOptionPane.ERROR_MESSAGE);
                txtUsuario.grabFocus();

            // Validação: campo senha vazio
            } else if ("".equals(new String(pswSenha.getPassword()))) {
                JOptionPane.showMessageDialog(null,
                        "Campo senha precisa ser informado!",
                        "Atenção", JOptionPane.ERROR_MESSAGE);
                pswSenha.grabFocus();

            } else {
                // Verifico o usuário no banco de dados
                usuarioValido = usu.verificaUsuario(
                        usu.getUsuario(),
                        usu.getSenha());

                if (usuarioValido) {
                    JOptionPane.showMessageDialog(null,
                            "Usuário válido! Bem-vindo ao Sistema Hospital.",
                            "Atenção", JOptionPane.INFORMATION_MESSAGE);
                    // Abre o menu principal e fecha o login
                    TelaMenu menu = new TelaMenu();
                    menu.abreTela();
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Usuário inválido ou inexistente!",
                            "Atenção", JOptionPane.ERROR_MESSAGE);
                    limpaText();
                    txtUsuario.grabFocus();
                }
            }
        });

        // -------------------------------------------------------
        // AÇÃO DO BOTÃO CADASTRAR
        // -------------------------------------------------------
        btnCadastrar.addActionListener((ActionEvent e) -> {
            TelaCadastro tCadastro = new TelaCadastro();
            tCadastro.abreTela();
            dispose();
        });
    }

    public void abreTela() {
        TelaLogin tela = new TelaLogin();
        tela.setVisible(true);
    }

    // Limpa os campos de usuário e senha
    public void limpaText() {
        txtUsuario.setText("");
        pswSenha.setText("");
    }
}
