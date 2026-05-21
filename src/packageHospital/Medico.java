package packageHospital;

/**
 * Subclasse Medico - HERANÇA de Pessoa
 * Aplica: herança, encapsulamento, SOBRECARGA de método calcularBonus, reescrita
 */
public class Medico extends Pessoa {

    private String crm;
    private double salario;
    private String especialidade;

    public String getCrm() { return crm; }
    public void setCrm(String crm) { this.crm = crm; }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }

    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }

    // SOBRECARGA: bônus fixo 10%
    public double calcularBonus() {
        return this.salario * 0.10;
    }

    // SOBRECARGA: bônus com percentual variável
    public double calcularBonus(double percentual) {
        return this.salario * percentual;
    }

    // REESCRITA DE MÉTODO
    @Override
    public void mostraDados() {
        super.mostraDados();
        System.out.println("CRM:         " + this.crm);
        System.out.println("Especialidade: " + this.especialidade);
        System.out.println("Salário:    R$ " + this.salario);
        System.out.println("Bônus 10%:  R$ " + calcularBonus());
    }
}
