package UNIDADE_7_SLIDE_19;

public class Aluno extends Pessoa {

    private String matricula;

    public Aluno(String matricula, String nome, String cpf, String dataNasc) {
        super(nome, cpf, dataNasc);
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Matrícula: " + getMatricula());

    }

}
