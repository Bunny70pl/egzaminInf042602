package com.example.myapplication;

public abstract class Pytanie {
    protected String trescPytania;
    protected int idZdjPytania;
    protected boolean czyPoprawne;

    public Pytanie(String trescPytania, int idPlikuZdjPytania) {
        this.trescPytania = trescPytania;
        this.idZdjPytania = idPlikuZdjPytania;
        this.czyPoprawne = false;
    }

    public String getTrescPytania() {
        return trescPytania;
    }

    public void setTrescPytania(String trescPytania) {
        this.trescPytania = trescPytania;
    }

    public int getIdZdjPytania() {
        return idZdjPytania;
    }

    public void setIdZdjPytania(int idZdjPytania) {
        this.idZdjPytania = idZdjPytania;
    }

    public boolean isCzyPoprawne() {
        return czyPoprawne;
    }

    public void setCzyPoprawne(boolean czyPoprawne) {
        this.czyPoprawne = czyPoprawne;
    }

    public abstract boolean sprawdzOdpowiedz(char odpowiedz);
}
