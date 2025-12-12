package com.mycompany.salon;

import java.util.List;

public class Admin extends Pengguna {

    // Constructor
    public Admin(String username, String password, String email, String phone) {
        super(username, password, email, phone);
        this.setRole("Admin");
    }

    public List<Promo> viewPromo() {
        return DataSalon.getAllPromo(); 
    }

    public void addPromo(Promo promo) {
        DataSalon.savePromo(promo); 
    }

    public void editPromo(Promo promo) {
        DataSalon.updatePromo(promo);
    }

    public boolean delPromo(int idPromo) {
        boolean sukses = DataSalon.deletePromo(idPromo); 
        return sukses;
    }

    public List<Katalog> viewKatalog() {
        return DataSalon.getAllKatalog(); 
    }

    public void addKatalog(Katalog katalog) {
        DataSalon.saveKatalog(katalog);
    }

    public void editKatalog(Katalog katalog) {
        DataSalon.updateKatalog(katalog);
    }

    public boolean delKatalog(int idKatalog) {
        boolean sukses = DataSalon.deleteKatalog(idKatalog);
        return sukses;
    }

    public List<Kapster> viewKapster() {
        return DataSalon.getAllKapster(); 
    }

    public void addKapster(Kapster kapster) {
        DataSalon.saveKapster(kapster);
    }

    public void editKapster(Kapster kapster) {
        DataSalon.updateKapster(kapster);
    }

    public boolean delKapster(int idKapster) {
        boolean sukses = DataSalon.deleteKapster(idKapster);
        return sukses;
    }

    public List<Pengguna> viewPengguna() {
        return DataSalon.getAllPengguna(); 
    }

    public void addPengguna(Pengguna pengguna) {
        DataSalon.savePengguna(pengguna); 
    }

    public void editPengguna(Pengguna pengguna) {
        DataSalon.updatePengguna(pengguna);
    }

    public boolean delPengguna(int idPengguna) {
        boolean sukses = DataSalon.deletePengguna(idPengguna);
        return sukses;
    }
    
    public List<Booking> viewHistory() {
        return DataSalon.getAllBookings(); 
    }
    
    public void delHistory(Booking history) {
       DataSalon.deleteBooking(history.getId());
    }
}