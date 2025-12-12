package com.mycompany.salon;

public class Promo {
    private static int idCounter = 0;
    private int id;
    private String kodePromo; 
    private double diskon;   

    public Promo(int id, String kodePromo, double diskon) {
        this.idCounter++;
        this.id = idCounter;
        this.kodePromo = kodePromo;
        this.diskon = diskon;
    }

    public int getId() { return id; } 
    public String getKodePromo() { return kodePromo; }
    public double getDiskon() { return diskon; }
}