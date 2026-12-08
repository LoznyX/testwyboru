package com.example.testwyboru;

public class Pytanie {
    private String trescPytania;
    private  String[] odpowiedzi;
    private  int poprawnaOdpowiedz;
    private boolean czyPoprawnieOdpowiedziano;

    private int liczbapopr = getPoprawnaOdpowiedz();
    private  int licznik = 0;



    public Pytanie(String trescPytania,
                   String odpA,String odpB,String odpC,String odpD, int poprawnaOdpowiedz) {

        this.trescPytania = trescPytania;
        this.poprawnaOdpowiedz = poprawnaOdpowiedz;
        odpowiedzi = new String[]{
                odpA,
                odpB,
                odpC,
                odpD
        };

    }



    public boolean sprawdzOdpowiedz(int odp) {
        if(odp == poprawnaOdpowiedz)
            czyPoprawnieOdpowiedziano = true;
        else
            czyPoprawnieOdpowiedziano = false;
        return czyPoprawnieOdpowiedziano;

    }

    public String[] getOdpowiedzi() {
        return odpowiedzi;
    }

    public String getTrescPytania() {
        return trescPytania;
    }

    public int getPoprawnaOdpowiedz() {
        return poprawnaOdpowiedz;
    }

    public boolean isCzyPoprawnieOdpowiedziano() {
        return czyPoprawnieOdpowiedziano;
    }
    public int LicznikPopOdp() {
        return licznik;
    }

    public void setCzyPoprawnieOdpowiedziano(boolean czyPoprawnieOdpowiedziano) {
        this.czyPoprawnieOdpowiedziano = czyPoprawnieOdpowiedziano;
    }

    public int LicznikPopOdp(int licznik,int liczbapopr) {
        if(liczbapopr == poprawnaOdpowiedz) {
         licznik++;
         return licznik;
        } else {
            return liczbapopr;
        }



    }
}