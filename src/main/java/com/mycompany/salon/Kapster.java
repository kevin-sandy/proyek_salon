package com.mycompany.salon;

public class Kapster {
    private int id;
    private String nama;
    private String spesialisasi; 
    private boolean status;      
    private double rating;       
    private String foto;         

    public Kapster(int id, String nama, String spesialisasi, double rating) {
        this.id = id;
        this.nama = nama;
        this.spesialisasi = spesialisasi;
        this.rating = rating;
        this.status = true;
        this.foto = "default_kapster.jpg";
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void updateRating(double ratingBaru) {
        this.rating = ratingBaru;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getSpesialisasi() { return spesialisasi; }
    public boolean isReady() { return status; }
    public double getRating() { return rating; }
    public String getFoto() { return foto; }

    public void setNama(String nama) { this.nama = nama; }
    public void setFoto(String foto) { this.foto = foto; }
}