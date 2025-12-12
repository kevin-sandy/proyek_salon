package com.mycompany.salon;

public class Katalog {
    private static int idCounter = 0;
    private int id;
    private String namaLayanan; 
    private double harga;       

    public Katalog(int id, String namaLayanan, double harga) {
        this.idCounter++;
        this.id = idCounter;
        this.namaLayanan = namaLayanan;
        this.harga = harga;
    }

    public int getId() { return id; }
    public String getNamaLayanan() { return namaLayanan; }
    public double getHarga() { return harga; }

    public void setNamaLayanan(String namaLayanan) { this.namaLayanan = namaLayanan; }
    public void setHarga(double harga) { this.harga = harga; }
}