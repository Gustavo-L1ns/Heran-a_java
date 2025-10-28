package UNIDADE_7_SLIDE_14;

public class teste {

    public static void main(String[] args) {
        Automovel carro1 = new Automovel("Amarelo", 4, "IDP-7878", 100, 4, 7, "Conversível");
        Terrestre terrestre1 = new Terrestre(4, 7);
        carro1.iniciar();
        System.out.println("O carro possue " + carro1.getNumRodas() + " rodas");
        carro1.descrever();
        System.out.println("A capacidade máxima de passageiros do carro é: " + carro1.getCapacidade());
        System.out.println("A condição que fala se o carro está cheio é: " + carro1.estaCheio(8));
        System.out.println("A condição que fala se o carro é motorizado é: " + carro1.ehMotorizado());
        terrestre1.iniciar();
        terrestre1.descrever();
        carro1.verificarCombustivel();

    }

}
