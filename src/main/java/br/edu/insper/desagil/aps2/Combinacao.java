package br.edu.insper.desagil.aps2;

import java.util.List;

public class Combinacao {
    private List<Repeticao> repeticoes;
    private boolean ortodoxa = true;

    public Combinacao(List<Repeticao> repeticoes) {
        this.repeticoes = repeticoes;
    }

    public boolean isOrtodoxa() {
        return this.ortodoxa;
    }

    public List<Repeticao> getRepeticoes() {
        return this.repeticoes;
    }

    public void troca() {
        this.ortodoxa = !this.ortodoxa;
    }

    public int totalTempo() {
        int soma = 0;
        for (Repeticao rep: this.repeticoes) {
            soma += rep.getTempo();
        }
        return soma;
    }

    public int totalGolpe(int id) {
        int contagem = 0;
        for (Repeticao rep: this.repeticoes) {
            if (rep.getGolpe().getId() == id) {
                contagem++;
            }
        }
        return contagem;
    }

}
