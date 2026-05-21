package packageEscola;

import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * Tela Menu Principal do Sistema Escola
 * Aparece após o login bem-sucedido
 * Demonstra o uso das classes de domínio (Aluno, Professor, Coordenador)
 */
public class TelaMenu extends JFrame {

    private final JPanel panelMenu;

    public TelaMenu() {
        setLocationRelativeTo(null);
        setResizable(false);
        setTitle("Menu Principal - Sistema Escola");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(400, 150, 460, 320);

        panelMenu = new JPanel();
        panelMenu.setBackground(SystemColor.control);
        setContentPane(panelMenu);
        panelMenu.setLayout(null);

        // Título
        JLabel lblTitulo = new JLabel("SISTEMA ESCOLA - MENU PRINCIPAL");
        lblTitulo.setBounds(60, 10, 360, 30);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        panelMenu.add(lblTitulo);

        JLabel lblSub = new JLabel("Selecione uma opção:");
        lblSub.setBounds(150, 45, 200, 20);
        panelMenu.add(lblSub);

        // Botão Aluno
        JButton btnAluno = new JButton("Cadastrar Aluno");
        btnAluno.setBounds(130, 80, 180, 35);
        panelMenu.add(btnAluno);

        // Botão Professor
        JButton btnProfessor = new JButton("Cadastrar Professor");
        btnProfessor.setBounds(130, 130, 180, 35);
        panelMenu.add(btnProfessor);

        // Botão Coordenador
        JButton btnCoordenador = new JButton("Dados do Coordenador");
        btnCoordenador.setBounds(130, 180, 180, 35);
        panelMenu.add(btnCoordenador);

        // Botão Sair
        JButton btnSair = new JButton("Sair");
        btnSair.setBounds(170, 235, 100, 30);
        panelMenu.add(btnSair);

        // -------------------------------------------------------
        // AÇÃO BOTÃO ALUNO - demonstra uso da classe Aluno
        // -------------------------------------------------------
        btnAluno.addActionListener((ActionEvent e) -> {
            Aluno a = new Aluno();
            a.setNome("Carlos Souza");
            a.setCpf("123.456.789-00");
            a.setMatricula("2024001");
            a.setCurso("Análise e Desenvolvimento de Sistemas");
            a.setNotaFinal(7.5);

            JOptionPane.showMessageDialog(null,
                "=== DADOS DO ALUNO ===\n" +
                "Nome:      " + a.getNome()           + "\n" +
                "CPF:       " + a.getCpf()            + "\n" +
                "Matrícula: " + a.getMatricula()      + "\n" +
                "Curso:     " + a.getCurso()          + "\n" +
                "Nota:      " + a.getNotaFinal()      + "\n" +
                "Situação:  " + a.calcularSituacao(),
                "Aluno", JOptionPane.INFORMATION_MESSAGE);
        });

        // -------------------------------------------------------
        // AÇÃO BOTÃO PROFESSOR - demonstra sobrecarga de método
        // -------------------------------------------------------
        btnProfessor.addActionListener((ActionEvent e) -> {
            Professor p = new Professor();
            p.setNome("Marcos Costa");
            p.setCpf("111.222.333-44");
            p.setRegistro("PROF-001");
            p.setDisciplina("Desenvolvimento para Servidores I");
            p.setSalario(5000.00);

            JOptionPane.showMessageDialog(null,
                "=== DADOS DO PROFESSOR ===\n" +
                "Nome:        " + p.getNome()               + "\n" +
                "Registro:    " + p.getRegistro()           + "\n" +
                "Disciplina:  " + p.getDisciplina()         + "\n" +
                "Salário:     R$ " + p.getSalario()         + "\n\n" +
                "--- SOBRECARGA DE MÉTODO ---\n" +
                "Bônus fixo (10%):    R$ " + p.calcularBonus()      + "\n" +
                "Bônus variável (25%): R$ " + p.calcularBonus(0.25),
                "Professor", JOptionPane.INFORMATION_MESSAGE);
        });

        // -------------------------------------------------------
        // AÇÃO BOTÃO COORDENADOR - demonstra herança em cadeia + reescrita
        // -------------------------------------------------------
        btnCoordenador.addActionListener((ActionEvent e) -> {
            Coordenador c = new Coordenador();
            c.setNome("Ana Paula Ferreira");
            c.setCpf("555.666.777-88");
            c.setRegistro("COORD-001");
            c.setDisciplina("Engenharia de Software");
            c.setSalario(8500.00);
            c.setDepartamento("Tecnologia da Informação");

            JOptionPane.showMessageDialog(null,
                "=== DADOS DO COORDENADOR ===\n" +
                "Nome:          " + c.getNome()          + "\n" +
                "Registro:      " + c.getRegistro()      + "\n" +
                "Departamento:  " + c.getDepartamento()  + "\n" +
                "Salário:       R$ " + c.getSalario()    + "\n\n" +
                "--- REESCRITA DE MÉTODO (@Override) ---\n" +
                "Bônus Coordenador: R$ " + c.calcularBonus(),
                "Coordenador", JOptionPane.INFORMATION_MESSAGE);
        });

        // -------------------------------------------------------
        // AÇÃO BOTÃO SAIR - volta para o Login
        // -------------------------------------------------------
        btnSair.addActionListener((ActionEvent e) -> {
            int opcao = JOptionPane.showConfirmDialog(null,
                "Deseja sair do sistema?", "Sair",
                JOptionPane.YES_NO_OPTION);
            if (opcao == 0) {
                TelaLogin tLogin = new TelaLogin();
                tLogin.abreTela();
                dispose();
            }
        });
    }

    public void abreTela() {
        TelaMenu tela = new TelaMenu();
        tela.setVisible(true);
    }
}
