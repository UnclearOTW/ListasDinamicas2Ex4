package controller;

import bibliotecaGen_Lista.ListaGenerica;

public class ListaOperaçoes {

    public ListaGenerica<Integer> processar(int[] vetor) {
        ListaGenerica<Integer> L = new ListaGenerica<>();

      
        int[] inicial = {1, 2, 6, 7, 8};
        for (int v : inicial) {
            L.addLast(v);
        }

        for (int valor : vetor) {
            if (existe(L, valor)) {
                
                L.addLast(valor);
            } else if (valor % 2 == 0) {
                
                L.add(valor, 2);
            } else {
                
                L.add(valor, 1);
            }
        }

        return L;
    }

    private boolean existe(ListaGenerica<Integer> lista, int valor) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i) == valor) {
                return true;
            }
        }
        return false;
    }
}
