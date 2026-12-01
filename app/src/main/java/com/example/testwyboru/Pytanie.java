package com.example.testwyboru;

public class Pytanie {
    private String trescpyt;
    private String[] odp;
    private int poprawnaodp;
    private  boolean czypoprawnieodpowiedziano;

    public Pytanie(String trescpyt, int poprawnaodp, String odpA, String odpB, String odpC, String odpD) {
        this.trescpyt = trescpyt;
        this.poprawnaodp = poprawnaodp;
        odp = new String[]{
            odpA,
            odpB,
            odpC,
            odpD
        };
        this.poprawnaodp = poprawnaodp;
        czypoprawnieodpowiedziano = false;
    }

    public boolean isCzypoprawnieodpowiedziano() {
        return czypoprawnieodpowiedziano;
    }

    public int getPoprawnaodp() {
        return poprawnaodp;
    }

    public String getTrescpyt() {
        return trescpyt;
    }

    public String[] getOdp() {
        return odp;
    }
}
