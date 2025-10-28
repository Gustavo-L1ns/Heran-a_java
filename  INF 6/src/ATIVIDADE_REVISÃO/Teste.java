package ATIVIDADE_REVISÃO;

public class Teste {

    public static void main(String[] args) {
        Funcionario funcionario1 = new Funcionario("Diógenes", 2000f);
        Gerente gerente1 = new Gerente(3000f, "Alcides", 1200f);
        Vendedor vendedor1 = new Vendedor(4f, "João", 1500f);
        
        
        funcionario1.calcularSalario();
        System.out.println("-----------------------");
        gerente1.calcularSalario();
        System.out.println("------------------------");
        vendedor1.calcularSalario();

    }

}
