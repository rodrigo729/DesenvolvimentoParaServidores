package packageEscola;

/**
 * Subclasse Professor - HERANÇA de Pessoa
 * Aplica: herança, encapsulamento, SOBRECARGA de método calcularBonus, reescrita
 */
public class Professor extends Pessoa {

    private String registro;
    private double salario;
    private String disciplina;

    public String getRegistro() { return registro; }
    public void setRegistro(String registro) { this.registro = registro; }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }

    public String getDisciplina() { return disciplina; }
    public void setDisciplina(String disciplina) { this.disciplina = disciplina; }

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
        System.out.println("Registro:   " + this.registro);
        System.out.println("Disciplina: " + this.disciplina);
        System.out.println("Salário:    R$ " + this.salario);
        System.out.println("Bônus 10%:  R$ " + calcularBonus());
    }
}
