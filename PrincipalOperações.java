package view;

import bibliotecaGen_Lista.ListaGenerica;
import controller.ListaOperaçoes;

public class PrincipalOperações {
    public static void main(String[] args) {
        int[] vetor = {3, 3, 9, 6, 9, 8, 9, 5, 7, 10, 4, 8, 10, 8};

        ListaOperaçoes controller = new ListaOperaçoes();
        ListaGenerica<Integer> resultado = controller.processar(vetor);

        System.out.println("Lista final:");
        resultado.exibir();
    }
}
