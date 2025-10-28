package UNIDADE_2;

public class Pessoa {

    String nome;
    String sexo;
    int idade;
    Presente relacaoPessoa;

    public Presente getRelacaoPessoa() {
        return relacaoPessoa;
    }

    public void setRelacaoPessoa(Presente relacaoPessoa) {
        this.relacaoPessoa = relacaoPessoa;
    }

    public Pessoa(String nome, String sexo, int idade) {
        this.nome = nome;
        this.sexo = sexo;
        this.idade = idade;
    }

    public void apresentar() {
        System.out.println("Seu nome é: " + nome + "\n" + "Sua idade é: " + idade + "\n" + "Seu gênero é: " + sexo);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public int getIdade() {
        return idade;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getSexo() {
        return sexo;
    }

}
