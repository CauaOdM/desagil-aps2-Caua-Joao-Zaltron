package br.edu.insper.desagil.aps2;

public class Golpe {
    private int id;
    private String desc;

    public Golpe(int id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public int getId() {
        return id;
    }

    public String getDescricao() {
        return desc;
    }

    public void setDescricao(String desc) {
        this.desc = desc;
    }
}
