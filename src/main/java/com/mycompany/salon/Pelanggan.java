package com.mycompany.salon;

import java.time.LocalDateTime;
import java.util.List;

public class Pelanggan extends Pengguna implements Feedback {
    private String nama;
    private boolean is_member;

    public Pelanggan(String username, String password, String email, String phone, String nama) {
        super(username, password, email, phone);
        this.nama = nama;
        this.is_member = false;
        this.setRole("Pelanggan");
    }

    public Booking booking(int idKapster, int idKatalog) {
        Kapster kapsterDipilih = DataSalon.getKapsterById(idKapster);
        Katalog katalogDipilih = DataSalon.getKatalogById(idKatalog);
        
        if (kapsterDipilih != null && katalogDipilih != null) {
            if (!kapsterDipilih.isReady()) {
                System.out.println("Gagal: Kapster sedang sibuk.");
                return null;
            }

            Booking bookingBaru = new Booking(this, kapsterDipilih, LocalDateTime.now(), null);
            bookingBaru.addLayanan(katalogDipilih);

            DataSalon.saveBooking(bookingBaru);
           
            return bookingBaru;
        } 
        return null;
    }

    public List<Kapster> viewKapster() {
        return DataSalon.getAllKapster();
    }

    public List<Katalog> viewKatalog() {
        return DataSalon.getAllKatalog();
    }

    public List<Booking> viewBooking() {
        List<Booking> myBookings = DataSalon.getBookingsById(this.getId());
        
        for (Booking b : myBookings) {
            b.setPelanggan(this); 
        }
        
        return myBookings;
    }

    @Override
    public void giveFeedback(int idBooking, String komentar, int rating) {
        Booking target = DataSalon.getBookingById(idBooking);

        if (target != null) {
            if (target.getPelanggan().getUsername().equals(this.getUsername())) {
                DataSalon.saveFeedback(idBooking, rating, komentar);
            }
        }
    }

    public String getNama() { return nama; }
    public boolean isMember() { return is_member; }
    public void setMember(boolean status) { this.is_member = status; }
}