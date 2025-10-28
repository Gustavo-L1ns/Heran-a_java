package UNIDADE_7_SLIDE_19;

public class Funcionario extends Pessoa {

    protected String matricula;
    protected String dataAdmissao;
    protected float salario;

    public Funcionario(String matricula, String dataAdmissao, float salario, String nome, String cpf, String dataNasc) {
        super(nome, cpf, dataNasc);
        this.matricula = matricula;
        this.dataAdmissao = dataAdmissao;
        this.salario = salario;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getDataAdmissao() {
        return dataAdmissao;
    }

    public void setDataAdmissao(String dataAdmissao) {
        this.dataAdmissao = dataAdmissao;
    }

    public float getSalario() {
        return salario;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Matríucla: " + getMatricula());
        System.out.println("Data de admissão: " + getDataAdmissao());
        System.out.println("Sálario: " + getSalario());
    }

}
