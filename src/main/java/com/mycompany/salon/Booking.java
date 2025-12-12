package com.mycompany.salon;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Booking {
    private static int idCounter = 0;
    private int id;
    private Pelanggan pelanggan; 
    private Kapster kapster;
    private List<Katalog> listKatalog; 
    private LocalDateTime tanggal;
    private boolean status;
    private double totalHarga;
    private Promo promo;

    public Booking(Pelanggan pelanggan, Kapster kapster, LocalDateTime tanggal, Promo promo) {
        this.idCounter++;
        this.id = idCounter;
        this.pelanggan = pelanggan;
        this.kapster = kapster;
        this.tanggal = tanggal;
        this.promo = promo;
        this.listKatalog = new ArrayList<>();
        this.status = false;
        this.totalHarga = 0.0;
    }

    public double calculateTotal() {
        double subtotal = 0;
        
        for (Katalog k : listKatalog) {
            subtotal += k.getHarga();
        }

        if (this.promo != null) {
            subtotal -= this.promo.getDiskon();
        }

        if (subtotal < 0) {
            subtotal = 0;
        }

        this.totalHarga = subtotal;
        return this.totalHarga;
    }

    public void updateStatus() {
        this.status = true;
    }

    public void addLayanan(Katalog layanan) {
        this.listKatalog.add(layanan);
        calculateTotal();
    }

    public int getId() { return id; }
    public Pelanggan getPelanggan() { return pelanggan; }
    public Kapster getKapster() { return kapster; }
    public List<Katalog> getListKatalog() { return listKatalog; }
    public LocalDateTime getTanggal() { return tanggal; }
    public boolean isStatus() { return status; }
    public double getTotalHarga() { return totalHarga; }
    
    public void setPelanggan(Pelanggan pelanggan) { this.pelanggan = pelanggan; }
}