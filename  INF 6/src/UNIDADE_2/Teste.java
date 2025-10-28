package UNIDADE_2;

import java.util.Scanner;

public class Teste {

    public static void main(String[] args) {
        //Carro carro1 = new Carro();
        //carro1.setCor("Preto");
        //carro1.setTipo("SUV");
        //carro1.setPlaca("IHJ1234");
        //carro1.setNumPortas(5);

        //System.out.println("A cor do carro1 é " + carro1.getCor());
        //System.out.println("O tipo do carro1 é " + carro1.getTipo());
        //System.out.println("A placa do carro1 é " + carro1.getPlaca());
        //System.out.println("O carro1 tem " + carro1.getNumPortas() + " portas ");
//        Carro meuCarro = new Carro();
//        Scanner ler = new Scanner(System.in);
//        System.out.println("cor: ");
//        meuCarro.setCor(ler.nextLine());
//        System.out.println("Tipo: ");
//        meuCarro.setTipo(ler.nextLine());
//        System.out.println("Placa: ");
//        meuCarro.setPlaca(ler.nextLine());
//        System.out.println("Número de portas: ");
//        meuCarro.setNumPortas(ler.nextInt());
//        System.out.println("Marca: ");
//        meuCarro.setMarca(ler.nextLine());
//        System.out.println("Modelo: ");
//        meuCarro.setModelo(ler.nextLine());
//        System.out.println("Ano de fabricação: ");
//        meuCarro.setAnoFab(ler.nextLine());
//        System.out.println("Tipo de combústivel: ");
//        meuCarro.setTipoComb(ler.nextLine());
//        System.out.println("------------------------------------------------------");
//        System.out.println("A cor do meuCarro é " + meuCarro.getCor());
//        System.out.println("O tipo do meuCarro é " + meuCarro.getTipo());
//        System.out.println("A placa do meuCarro é " + meuCarro.getPlaca());
//        System.out.println("O numero de portas do meuCarro é " + meuCarro.getNumPortas());
//        System.out.println("A marca do meuCarro é " + meuCarro.getMarca());
//        System.out.println("O modelo do meuCarro é " + meuCarro.getModelo());
//        System.out.println("O ano de fabricaão  do meuCarro é " + meuCarro.getAnoFab());
//        System.out.println("O tipo de combustivel do meuCarro é " + meuCarro.getTipoComb());
//
//        ler.close();
        Carro meuCarro2 = new Carro("vermelho", "IDP8989");
//         System.out.println("a cor do meuCarro 2 é: " + meuCarro2.getCor());
//         System.out.println("a placa do meuCarro 2 é : " + meuCarro2.getPlaca());
        meuCarro2.tipoCombu();

        Pessoa pessoa1 = new Pessoa("Nathalia", "Fêmea", 20);
        Presente presente1 = new Presente();

        System.out.println("O nome da pessoa 1 é: " + pessoa1.getNome());
        System.out.println("A idade da pessoa 1 é: " + pessoa1.getIdade());
        System.out.println("O sexo da pessoa 1 é: " + pessoa1.getSexo());

        System.out.println("----------------------------------------------");

        pessoa1.apresentar();

        System.out.println("----------------------------------------------");

        
       

    }

}
