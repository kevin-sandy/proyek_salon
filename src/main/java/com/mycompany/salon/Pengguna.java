package com.mycompany.salon;
import java.time.LocalDateTime;

public abstract class Pengguna {
    private static int idCounter = 0;
    private int id;
    private String username;
    private String password;
    private String email;
    private String phone;
    private LocalDateTime created_at;
    private String role;

    public Pengguna(String username, String password, String email, String phone) {
        this.idCounter++;
        this.id = idCounter;
        this.username = username;
        this.password = password;
        this.email = email;
        this.phone = phone;
        this.created_at = LocalDateTime.now(); 
    }

    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public void logout() {}

    public void updateProfile(String email, String phone) {
        this.email = email;
        this.phone = phone;
    }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public LocalDateTime getCreatedAt() { return created_at; }
    public String getRole() { return role; }

    public void setId(int id) { this.id = id; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(String role) { this.role = role; }  
}
