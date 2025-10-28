package ATIVIDADE_REVISÃO;

public class Vendedor extends Funcionario {

    private float totalVendas;

    public Vendedor(float totalVendas, String nome, float salarioBase) {
        super(nome, salarioBase);
        this.totalVendas = totalVendas;
    }

    public float getTotalVendas() {
        return totalVendas;
    }

    public void setTotalVendas(float totalVendas) {
        this.totalVendas = totalVendas;
    }

    @Override
    public void calcularSalario() {
        super.calcularSalario();
        float com = getTotalVendas() * 0.02f;
        System.out.printf("Valor da comissão: R$%2f%n", com);
        System.out.printf("Salário total: R$%.2f%n", (getSalarioBase() + com));
    }

}
