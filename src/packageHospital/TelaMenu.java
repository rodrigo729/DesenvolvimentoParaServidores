package packageHospital;

import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * Tela Menu Principal do Sistema Hospital
 * Aparece após o login bem-sucedido
 * Demonstra o uso das classes de domínio (Paciente, Medico, Diretor)
 */
public class TelaMenu extends JFrame {

    private final JPanel panelMenu;

    public TelaMenu() {
        setLocationRelativeTo(null);
        setResizable(false);
        setTitle("Menu Principal - Sistema Hospital");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(400, 150, 460, 320);

        panelMenu = new JPanel();
        panelMenu.setBackground(SystemColor.control);
        setContentPane(panelMenu);
        panelMenu.setLayout(null);

        // Título
        JLabel lblTitulo = new JLabel("SISTEMA HOSPITAL - MENU PRINCIPAL");
        lblTitulo.setBounds(60, 10, 360, 30);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        panelMenu.add(lblTitulo);

        JLabel lblSub = new JLabel("Selecione uma opção:");
        lblSub.setBounds(150, 45, 200, 20);
        panelMenu.add(lblSub);

        // Botão Paciente
        JButton btnPaciente = new JButton("Registrar Paciente");
        btnPaciente.setBounds(130, 80, 180, 35);
        panelMenu.add(btnPaciente);

        // Botão Médico
        JButton btnMedico = new JButton("Registrar Médico");
        btnMedico.setBounds(130, 130, 180, 35);
        panelMenu.add(btnMedico);

        // Botão Diretor
        JButton btnDiretor = new JButton("Dados do Diretor");
        btnDiretor.setBounds(130, 180, 180, 35);
        panelMenu.add(btnDiretor);

        // Botão Sair
        JButton btnSair = new JButton("Sair");
        btnSair.setBounds(170, 235, 100, 30);
        panelMenu.add(btnSair);

        // -------------------------------------------------------
        // AÇÃO BOTÃO PACIENTE - demonstra uso da classe Paciente
        // -------------------------------------------------------
        btnPaciente.addActionListener((ActionEvent e) -> {
            Paciente p = new Paciente();
            p.setNome("João Silva");
            p.setCpf("123.456.789-00");
            p.setProntuario("P2024001");
            p.setSetor("Clínica Geral");
            p.setIndice_saude(7.5);

            JOptionPane.showMessageDialog(null,
                "=== DADOS DO PACIENTE ===\n" +
                "Nome:       " + p.getNome()               + "\n" +
                "CPF:        " + p.getCpf()                + "\n" +
                "Prontuário: " + p.getProntuario()         + "\n" +
                "Setor:      " + p.getSetor()              + "\n" +
                "Índice Saúde: " + p.getIndice_saude()     + "\n" +
                "Status:     " + p.calcularStatusSaude(),
                "Paciente", JOptionPane.INFORMATION_MESSAGE);
        });

        // -------------------------------------------------------
        // AÇÃO BOTÃO MÉDICO - demonstra sobrecarga de método
        // -------------------------------------------------------
        btnMedico.addActionListener((ActionEvent e) -> {
            Medico m = new Medico();
            m.setNome("Dr. Carlos Mendes");
            m.setCpf("111.222.333-44");
            m.setCrm("CRM-123456");
            m.setEspecialidade("Cardiologia");
            m.setSalario(8000.00);

            JOptionPane.showMessageDialog(null,
                "=== DADOS DO MÉDICO ===\n" +
                "Nome:         " + m.getNome()             + "\n" +
                "CRM:          " + m.getCrm()              + "\n" +
                "Especialidade: " + m.getEspecialidade()   + "\n" +
                "Salário:      R$ " + m.getSalario()       + "\n\n" +
                "--- SOBRECARGA DE MÉTODO ---\n" +
                "Bônus fixo (10%):    R$ " + m.calcularBonus()      + "\n" +
                "Bônus variável (25%): R$ " + m.calcularBonus(0.25),
                "Médico", JOptionPane.INFORMATION_MESSAGE);
        });

        // -------------------------------------------------------
        // AÇÃO BOTÃO DIRETOR - demonstra herança em cadeia + reescrita
        // -------------------------------------------------------
        btnDiretor.addActionListener((ActionEvent e) -> {
            Diretor d = new Diretor();
            d.setNome("Dra. Ana Paula Costa");
            d.setCpf("555.666.777-88");
            d.setCrm("CRM-987654");
            d.setEspecialidade("Gestão Hospitalar");
            d.setSalario(12000.00);
            d.setDepartamento("Administração Hospitalar");

            JOptionPane.showMessageDialog(null,
                "=== DADOS DO DIRETOR ===\n" +
                "Nome:          " + d.getNome()            + "\n" +
                "CRM:           " + d.getCrm()             + "\n" +
                "Departamento:  " + d.getDepartamento()    + "\n" +
                "Salário:       R$ " + d.getSalario()      + "\n\n" +
                "--- REESCRITA DE MÉTODO (@Override) ---\n" +
                "Bônus Diretor: R$ " + d.calcularBonus(),
                "Diretor", JOptionPane.INFORMATION_MESSAGE);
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
