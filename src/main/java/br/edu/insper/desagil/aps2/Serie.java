package br.edu.insper.desagil.aps2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Serie {

    private List<Combinacao> combinacoes;
    private Map<String, Integer> dicio;

    public Serie() {
        this.combinacoes = new ArrayList<>();
        this.dicio = new HashMap<>();
    }

    public void adiciona(Combinacao combinacao) {
        combinacoes.add(combinacao);
    }

    public int totalTempo() {
        int soma = 0;
        for (Combinacao comb : this.combinacoes) {
            soma += comb.totalTempo();
        }
        return soma;
    }

    public int totalGolpe(int id) {
        int repeticoes = 0;
        for (Combinacao comb : this.combinacoes) {
            repeticoes += comb.totalGolpe(id);
        }
        return repeticoes;
    }

    public void acertaGolpe(int id) {

    }

}
