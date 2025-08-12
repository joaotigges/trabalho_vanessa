package org.example.vetor;

public class Vetor {

    private String[] nomes;
    private int tamanhos;

    public Vetor(int tamanhos) {
        this.tamanhos = tamanhos;
        this.nomes = new String[this.tamanhos];
    }

    public void getNomes() {
        for (String nome : nomes) {
            System.out.println(nome);
        }
    }

    public void adicionaNome(String nome) {
        for (int i = 0; i < nomes.length; i++) {
            if (this.nomes[i] == null) {
                this.nomes[i] = nome;
                break;
            }
        }
    }

    public void removeNome(String nome) {
        for (int i = 0; i < nomes.length; i++) {
            if (this.nomes[i] != null && this.nomes[i].equals(nome)) {
                this.nomes[i] = null;
                break;
            }
        }
    }

    public void lerNomes() {
        for (int i = 0; i < nomes.length; i++) {
            System.out.println("Posição " + i + ": " + this.nomes[i]);
        }
    }

    public int tamanho() {
        return this.nomes.length;
    }


    public String retornaNome(int pos) {
        if (pos >= 0 && pos < nomes.length) {
            return this.nomes[pos];
        } else {
            return null; // Ou lançar uma exceção, se preferir
        }
    }
}
