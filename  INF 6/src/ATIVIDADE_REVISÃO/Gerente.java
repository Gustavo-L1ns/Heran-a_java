package ATIVIDADE_REVISÃO;

public class Gerente extends Funcionario {

    private float bonusAnual;

    public Gerente(float bonusAnual, String nome, float salarioBase) {
        super(nome, salarioBase);
        this.bonusAnual = bonusAnual;
    }

    public float getBonusAnual() {
        return bonusAnual;
    }

    public void setBonusAnual(float bonusAnual) {
        this.bonusAnual = bonusAnual;
    }

    @Override
    public void calcularSalario() {
        super.calcularSalario();
        System.out.println("Bônus anual: " + getBonusAnual());
        System.out.printf("Salário total:  R$%.2f%n", (getSalarioBase() + getBonusAnual()));
    }

}
