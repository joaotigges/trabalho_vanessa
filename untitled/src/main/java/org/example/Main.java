package org.example;

import org.example.vetor.Vetor;

public class Main {
    public static void main(String[] args) {

        Vetor Vetor = new Vetor(5);

        Vetor.adicionaNome("Carlos");
        Vetor.adicionaNome("Tripa Seca");
        Vetor.adicionaNome("Paulo");
        Vetor.adicionaNome("Rodrigo");

        Vetor.getNomes();
        Vetor.lerNomes();
        Vetor.retornaNome(2);
        Vetor.tamanho();
        Vetor.lerNomes();

        Vetor.removeNome("Carlos");

        Vetor.lerNomes();
    }
}