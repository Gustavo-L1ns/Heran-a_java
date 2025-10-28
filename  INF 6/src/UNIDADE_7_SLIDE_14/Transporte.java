package UNIDADE_7_SLIDE_14;

public class Transporte {

    protected int capacidade;

    public Transporte(int capacidade) {
        super();
        this.capacidade = capacidade;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public void descrever() {
        System.out.println("Este é um meio de transporte com capacidade para " + capacidade + " pessoas.");
    }

    public boolean estaCheio(int passageiros) {
        return passageiros >= capacidade;
    }

    public void iniciar() {
        System.out.println("O transporte está iniciando...");
    }




}
