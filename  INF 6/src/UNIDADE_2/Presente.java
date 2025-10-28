package UNIDADE_2;

import java.util.Scanner;

public class Presente {

    String opcao;
    Pessoa relacaoPresente;

    public String getOpcao() {
        return opcao;
    }

    public void setOpcao(String opcao) {
        this.opcao = opcao;
    }

    public Pessoa getRelacaoPresente() {
        return relacaoPresente;
    }

    public void setRelacaoPresente(Pessoa relacaoPresente) {
        this.relacaoPresente = relacaoPresente;
    }

    public void definirPresente(int idade) {
        if (idade >= 10) {
            System.out.println("Brinquedo");
        } else if (idade <= 30) {
            System.out.println("Livro");
        } else {
            System.out.println("Valor em dinheiro");
        }
    }

}
