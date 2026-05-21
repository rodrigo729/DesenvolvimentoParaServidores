package packageHospital;

/**
 * Subclasse Paciente - HERANÇA de Pessoa
 * Aplica: herança, encapsulamento, reescrita de método
 */
public class Paciente extends Pessoa {

    private String prontuario;
    private String setor;
    private double indice_saude;

    public String getProntuario() { return prontuario; }
    public void setProntuario(String prontuario) { this.prontuario = prontuario; }

    public String getSetor() { return setor; }
    public void setSetor(String setor) { this.setor = setor; }

    public double getIndice_saude() { return indice_saude; }
    public void setIndice_saude(double indice_saude) { this.indice_saude = indice_saude; }

    public String calcularStatusSaude() {
        return (this.indice_saude >= 6.0) ? "ALTA POSSÍVEL" : "INTERNADO";
    }

    // REESCRITA DE MÉTODO
    @Override
    public void mostraDados() {
        super.mostraDados();
        System.out.println("Prontuário: " + this.prontuario);
        System.out.println("Setor:      " + this.setor);
        System.out.println("Saúde:      " + this.indice_saude);
        System.out.println("Status:     " + calcularStatusSaude());
    }
}
