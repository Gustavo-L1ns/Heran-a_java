package UNIDADE_7_SLIDE_14;

public class Terrestre extends Transporte {

    protected int numRodas;

    public Terrestre(int numRodas, int capacidade) {
        super(capacidade);
        this.numRodas = numRodas;
    }

    public int getNumRodas() {
        return numRodas;
    }

    public void setNumRodas(int numRodas) {
        this.numRodas = numRodas;
    }

    public boolean ehMotorizado() {
        return numRodas > 2;
    }

    public void estacionar() {
        System.out.println("O transporte terrestre está estacionado.");
    }

    @Override
    public void descrever() {
        System.out.println("Este é um meio de transporte terrestre com " + numRodas + " rodas e capacidade para " + capacidade + " pessoas.");
    }

    @Override
    public void iniciar() {
        System.out.println("O transporte terrestre está em movimento...");
    }

    public int pneuReserva() {
        return numRodas = 1;
    }

}
