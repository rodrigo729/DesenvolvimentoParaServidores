package packageHospital;

/**
 * Subclasse Diretor - HERANÇA de Medico (que herda de Pessoa)
 * Aplica: herança em cadeia, reescrita de método
 */
public class Diretor extends Medico {

    private String departamento;

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    // REESCRITA: Diretor tem bônus maior
    @Override
    public double calcularBonus() {
        return super.calcularBonus() + (this.getSalario() * 0.50) + 500;
    }

    // REESCRITA DE MÉTODO
    @Override
    public void mostraDados() {
        super.mostraDados();
        System.out.println("Departamento:      " + this.departamento);
        System.out.println("Bônus Diretor:     R$ " + calcularBonus());
    }
}
