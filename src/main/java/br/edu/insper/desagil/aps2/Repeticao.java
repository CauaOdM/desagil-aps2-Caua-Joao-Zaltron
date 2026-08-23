package br.edu.insper.desagil.aps2;

public class Repeticao {
    private Golpe golpe;
    private Boolean potencia;
    private int tempo;

    public Repeticao(Golpe golpe, Boolean potencia) {
        this.golpe = golpe;
        this.potencia = potencia;
        this.tempo = 1;
    }

    public Golpe getGolpe() {
        return golpe;
    }

    public Boolean isPotencia() {
        return potencia;
    }

    public int getTempo() {
        return tempo;
    }

    public void setTempo(int tempo) {
        this.tempo = tempo;
    }

    public void diminui() {
        if (tempo > 1) {
            tempo -=1;
        }
    }

    public void aumenta() {
        tempo +=1;
    }
}
