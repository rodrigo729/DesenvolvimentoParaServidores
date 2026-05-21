package packageEscola;

/**
 * Subclasse Aluno - HERANÇA de Pessoa
 * Aplica: herança, encapsulamento, reescrita de método
 */
public class Aluno extends Pessoa {

    private String matricula;
    private String curso;
    private double notaFinal;

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    public double getNotaFinal() { return notaFinal; }
    public void setNotaFinal(double notaFinal) { this.notaFinal = notaFinal; }

    public String calcularSituacao() {
        return (this.notaFinal >= 6.0) ? "APROVADO" : "REPROVADO";
    }

    // REESCRITA DE MÉTODO
    @Override
    public void mostraDados() {
        super.mostraDados();
        System.out.println("Matrícula: " + this.matricula);
        System.out.println("Curso:     " + this.curso);
        System.out.println("Nota:      " + this.notaFinal);
        System.out.println("Situação:  " + calcularSituacao());
    }
}
