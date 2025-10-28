package UNIDADE_7_SLIDE_19;

public class TestaTudo {

    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("Gustavo", "00990099-88", "03/03/2005");
        Funcionario funcionario1 = new Funcionario("8899", "09/02/2003", 12000, "Gilberto", "909043-77", "09/09/2001");
        Aluno aluno1 = new Aluno("34234", "Diógenes", "0923434-66", "03/03/2006");
        ChefeDepartamento chefe1 = new ChefeDepartamento("Lost Luggage", "98/03/2026", 300f, "7799", "04/05/2045", 2000f, "Fernanda", "9456643-55", "49/07/2056");
        System.out.println("<<< " + pessoa1.getNome() + " >>>");
        pessoa1.mostrar();
        System.out.println("---------------------------");
        System.out.println("<<< " + funcionario1.getNome() + " >>>");

        funcionario1.mostrar();
        System.out.println("-----------------------------");
        System.out.println("<<< " + aluno1.getNome() + " >>>");

        aluno1.mostrar();
        System.out.println("---------------------------");
        System.out.println("<<< " + chefe1.getNome() + " >>>");

        chefe1.mostrar();

    }

}
