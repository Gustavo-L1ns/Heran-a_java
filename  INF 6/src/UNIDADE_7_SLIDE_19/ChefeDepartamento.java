package UNIDADE_7_SLIDE_19;

public class ChefeDepartamento extends Funcionario {

    private String departamento;
    private String dataPromocao;
    private float gratificacao;

    public ChefeDepartamento(String departamento, String dataPromocao, float gratificacao, String matricula, String dataAdmissao, float salario, String nome, String cpf, String dataNasc) {
        super(matricula, dataAdmissao, salario, nome, cpf, dataNasc);
        this.departamento = departamento;
        this.dataPromocao = dataPromocao;
        this.gratificacao = gratificacao;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getDataPromocao() {
        return dataPromocao;
    }

    public void setDataPromocao(String dataPromocao) {
        this.dataPromocao = dataPromocao;
    }

    public float getGratificacao() {
        return gratificacao;
    }

    public void setGratificacao(float gratificacao) {
        this.gratificacao = gratificacao;
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Departamento: " + getDepartamento());
        System.out.println("Data de promoção: " + getDataPromocao());
        System.out.println("Gratificação: " + getGratificacao());
    }

}
