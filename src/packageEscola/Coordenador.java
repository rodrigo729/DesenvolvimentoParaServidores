package packageEscola;

/**
 * Subclasse Coordenador - HERANÇA de Professor (que herda de Pessoa)
 * Aplica: herança em cadeia, reescrita de método
 */
public class Coordenador extends Professor {

    private String departamento;

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    // REESCRITA: Coordenador tem bônus maior
    @Override
    public double calcularBonus() {
        return super.calcularBonus() + (this.getSalario() * 0.50) + 500;
    }

    // REESCRITA DE MÉTODO
    @Override
    public void mostraDados() {
        super.mostraDados();
        System.out.println("Departamento:      " + this.departamento);
        System.out.println("Bônus Coordenador: R$ " + calcularBonus());
    }
}
