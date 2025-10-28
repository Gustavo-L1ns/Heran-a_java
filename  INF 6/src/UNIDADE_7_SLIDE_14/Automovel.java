package UNIDADE_7_SLIDE_14;

public class Automovel extends Terrestre {

    private String cor;
    private int numPortas;
    private String placa;
    private float combustivel;
    private int passageiros;
    private String modelo;

    public Automovel(String cor, int numPortas, String placa, float combustivel, int numRodas, int capacidade, String modelo) {
        super(numRodas, capacidade);
        this.cor = cor;
        this.numPortas = numPortas;
        this.placa = placa;
        this.combustivel = combustivel;
    }

    public int getPassageiros() {
        return passageiros;
    }

    public void setPassageiros(int passageiros) {
        this.passageiros = passageiros;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public float getCombustivel() {
        return combustivel;
    }

    public void setCombustivel(float combustivel) {
        this.combustivel = combustivel;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setNumPortas(int numPortas) {
        this.numPortas = numPortas;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public int getNumPortas() {
        return numPortas;
    }

    public String getPlaca() {
        return placa;
    }

    public void verificarCombustivel() {
        if (combustivel <= 0) {
            System.out.println("O automóvel está sem combustível");
        } else {
            System.out.println("O automóvel tem " + combustivel + " litros de combustível.");
        }

    }

    public void abastecer(float litros) {
        combustivel += litros;
        System.out.printf("Abastecido com 2.%f litros.", litros, combustivel);
    }

    @Override
    public void iniciar() {
        if (combustivel > 0) {
            System.out.println("O automóvel está em movimento");
        } else {
            System.out.println("Abastece esse bagulho ai");
        }
    }

//    @Override
//    public void descrever() {
//        System.out.println("Este é um automóvel do modelo " + modelo + " com " + numRodas + " rodas, capacidade para " + capacidade + "pessoas e " + combustivel + " litros de combustível.");
//    }

}
