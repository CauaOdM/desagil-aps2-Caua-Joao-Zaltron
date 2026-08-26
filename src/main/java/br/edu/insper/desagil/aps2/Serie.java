package br.edu.insper.desagil.aps2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Serie {

    private List<Combinacao> combinacoes;
    private Map<Integer,Integer> dicio;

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

    public int acertosGolpe(int id) {
        if (this.dicio.containsKey(id)) {
            return this.dicio.get(id);
        }
        return 0;
    }

    public void acertaGolpe(int id) {
        if (this.dicio.containsKey(id)){
            int valor = this.dicio.get(id);
            this.dicio.put(id, valor+1);
        } else {
            this.dicio.put(id,1);
        }
    }

    public double taxaGolpe(int id) {
        int total = totalGolpe(id);
        if (total == 0) {
            return Double.POSITIVE_INFINITY;
        }
        double acertos = acertosGolpe(id);
        return acertos/total;
    }
}
