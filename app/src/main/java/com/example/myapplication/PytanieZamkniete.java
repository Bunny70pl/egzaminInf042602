package com.example.myapplication;

public class PytanieZamkniete extends Pytanie{
    private String trescOdpwiedzA;
    private String trescOdpwiedzB;
    private String trescOdpwiedzC;
    private char poprawnaOdpowiedz;

    public PytanieZamkniete(String trescPytania, int idZdjPytania, String trescOdpwiedzA, String trescOdpwiedzB, String trescOdpwiedzC, char poprawnaOdpowiedz) {
        super(trescPytania, idZdjPytania);
        this.trescOdpwiedzA = trescOdpwiedzA;
        this.trescOdpwiedzB = trescOdpwiedzB;
        this.trescOdpwiedzC = trescOdpwiedzC;
        this.poprawnaOdpowiedz = poprawnaOdpowiedz;
    }

    @Override
    public boolean sprawdzOdpowiedz(char odpowiedz) {
        if(odpowiedz == poprawnaOdpowiedz)
            czyPoprawne = true;
        else
            czyPoprawne = false;
        return czyPoprawne;
    }

    public String getTrescOdpwiedzA() {
        return trescOdpwiedzA;
    }

    public void setTrescOdpwiedzA(String trescOdpwiedzA) {
        this.trescOdpwiedzA = trescOdpwiedzA;
    }

    public String getTrescOdpwiedzB() {
        return trescOdpwiedzB;
    }

    public void setTrescOdpwiedzB(String trescOdpwiedzB) {
        this.trescOdpwiedzB = trescOdpwiedzB;
    }

    public String getTrescOdpwiedzC() {
        return trescOdpwiedzC;
    }

    public void setTrescOdpwiedzC(String trescOdpwiedzC) {
        this.trescOdpwiedzC = trescOdpwiedzC;
    }

    public char getPoprawnaOdpowiedz() {
        return poprawnaOdpowiedz;
    }

    public void setPoprawnaOdpowiedz(char poprawnaOdpowiedz) {
        this.poprawnaOdpowiedz = poprawnaOdpowiedz;
    }
}

