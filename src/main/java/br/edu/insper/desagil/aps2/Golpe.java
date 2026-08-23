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

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}
