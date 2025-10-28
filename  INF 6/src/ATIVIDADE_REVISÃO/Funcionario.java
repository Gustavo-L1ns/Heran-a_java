package ATIVIDADE_REVISÃO;

public class Funcionario {

    protected String nome;
    protected float salarioBase;

    public Funcionario(String nome, float salarioBase) {
        super();
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    public String getNome() {
        return nome.toUpperCase();
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(float salarioBase) {
        this.salarioBase = salarioBase;
    }

    public void calcularSalario() {
        System.out.println("Nome: " + getNome());
        System.out.println("Sálario base: " + getSalarioBase());
    }

}
