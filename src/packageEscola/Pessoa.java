package packageEscola;

/**
 * Superclasse Pessoa - base para Aluno, Professor e Coordenador
 * Aplica: encapsulamento, getters/setters, método mostraDados (reescrito nas filhas)
 */
public class Pessoa {

    private String nome;
    private String cpf;

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public void mostraDados() {
        System.out.println("Nome: " + this.nome);
        System.out.println("CPF:  " + this.cpf);
    }
}
