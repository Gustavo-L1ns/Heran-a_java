package UNIDADE_2;

import java.util.Scanner;

public class Carro {

    String cor;
    String tipo;
    String placa;
    int numPortas;
    String marca;
    String modelo;
    String anoFab;
    String tipoComb;
    Pessoa dono;

    public Carro() {
    }

    ;
    //Aqui estamos escolhendo quais dos atrbutos o contrutor ira escolher para fazer o objeto
    public Carro(String cor, String tipo, String placa, int numPortas) {
        this.cor = cor;
        this.tipo = tipo;
        this.placa = placa;
        this.numPortas = numPortas;
    }

    public Carro(String cor, String placa) {
        this.cor = cor;
        this.placa = placa;
    }

    public Carro(String cor, String tipo, String placa) {
        this.cor = cor;
        this.tipo = tipo;
        this.placa = placa;
    }
//declaração de métodos

    public void ligarCarro() {
        System.out.println("O carro está ligado.");
    }

    public void desligarCarro() {
        System.out.println("O carro está desligado.");
    }

    public void frearCarro() {
        System.out.println("O carro está freado.");
    }

    public void tipoCombu() {
        System.out.println("Qual o tipo do seu combustível?\n1: Etanol\n2: Diesel\n3: Gás\n4: Gasolina");
        System.out.print("Selecione sua opção >>>>> ");
        int combustivel = new Scanner(System.in).nextInt();
        switch (combustivel) {
            case 1:
                System.out.println("Etanol");
                break;
            case 2:
                System.out.println("Diesel");
                break;
            case 3:
                System.out.println("Gás");
                break;
            case 4:
                System.out.println("Gasolina");
                break;
            default:
                System.out.println("OPÇÃO INVÁLIDA!!!");
                break;
        }

    }

    public void acelerarCarro() {
        System.out.println("Em qual marcha você está?");
        int marcha = new Scanner(System.in).nextInt();
        if (marcha >= 1 && marcha <= 5) {
            System.out.println("Carro acelerando");
        } else if (marcha <= 0 && marcha > 5) {
            System.out.println("Marcha não existe");
        } else if (marcha == 0) {
            System.out.println("Ponto morto");
        }
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
        //THIS MOSTRA QUE A VARIAVEL PERTENCE A CLASSE E NÃO AO MÉTODO.
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public int getNumPortas() {
        return numPortas;
    }

    public void setNumPortas(int numPortas) {
        this.numPortas = numPortas;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getMarca() {
        return placa;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setAnoFab(String anoFab) {
        this.anoFab = anoFab;
    }

    public String getAnoFab() {
        return anoFab;
    }

    public void setTipoComb(String tipoComb) {
        this.tipoComb = tipoComb;
    }

    public String getTipoComb() {
        return tipoComb;
    }
}
