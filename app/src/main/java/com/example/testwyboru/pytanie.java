package com.example.testwyboru;

public class pytanie {
    private String trescpyt;
    private String[] odp;
    private int poprawnaodp;
    private  boolean czypoprawnieodpowiedziano;

    public pytanie(String trescpyt, int poprawnaodp,String odpA,String odpB,String odpC,String odpD) {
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
}
