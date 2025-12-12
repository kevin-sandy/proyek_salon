package com.mycompany.salon;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DataSalon {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/nama_database_anda";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "";

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    public static List<Kapster> getAllKapster() {
        List<Kapster> listKapster = new ArrayList<>();
        String query = "SELECT * FROM kapster";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                // Mapping dari SQL ke Object Java
                Kapster k = new Kapster(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("spesialisasi"),
                    rs.getDouble("rating")
                );
                // Set status secara manual karena tidak masuk constructor
                k.setStatus(rs.getBoolean("status")); 
                listKapster.add(k);
            }
        } catch (SQLException e) {
            System.out.println("Error ambil data kapster: " + e.getMessage());
        }
        return listKapster;
    }

    public static Kapster getKapsterById(int id) {
        Kapster k = null;
        String query = "SELECT * FROM kapster WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                k = new Kapster(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("spesialisasi"),
                    rs.getDouble("rating")
                );
                k.setStatus(rs.getBoolean("status"));
            }
        } catch (SQLException e) {
            System.out.println("Error cari kapster: " + e.getMessage());
        }
        return k;
    }

    public static List<Katalog> getAllKatalog() {
        List<Katalog> listKatalog = new ArrayList<>();
        String query = "SELECT * FROM katalog";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                listKatalog.add(new Katalog(
                    rs.getInt("id"),
                    rs.getString("nama_layanan"),
                    rs.getDouble("harga")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error ambil katalog: " + e.getMessage());
        }
        return listKatalog;
    }

    public static Katalog getKatalogById(int id) {
        Katalog kat = null;
        String query = "SELECT * FROM katalog WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                kat = new Katalog(
                    rs.getInt("id"),
                    rs.getString("nama_layanan"),
                    rs.getDouble("harga")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error cari katalog: " + e.getMessage());
        }
        return kat;
    }

    public static void saveBooking(Booking booking) {
        String query = "INSERT INTO booking (username_pelanggan, id_kapster, tanggal, total_harga, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, booking.getPelanggan().getUsername()); 
            stmt.setInt(2, booking.getKapster().getId());
            stmt.setTimestamp(3, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setDouble(4, booking.calculateTotal()); 
            stmt.setString(5, "Pending");

            stmt.executeUpdate();
            System.out.println("Data booking berhasil disimpan ke Database.");

        } catch (SQLException e) {
            System.out.println("Gagal simpan booking: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Mengambil List Booking milik user tertentu
    public static List<Booking> getBookingsByPelanggan(String username) {
        List<Booking> hasil = new ArrayList<>();
        String query = "SELECT * FROM booking WHERE username = ?";

        try (Connection conn = getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int idKapster = rs.getInt("id_kapster");
                Kapster k = getKapsterById(idKapster); 
            }
        } catch (SQLException e) {
            System.out.println("Error ambil history booking: " + e.getMessage());
        }
        return hasil;
    }

    public static Booking getBookingById(int idBooking) {
        Booking booking = null;
        String query = "SELECT * FROM booking WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, idBooking);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int idKapster = rs.getInt("id_kapster");
                Timestamp tgl = rs.getTimestamp("tanggal");
                String usernamePelanggan = rs.getString("username_pelanggan"); 
                
                Kapster k = getKapsterById(idKapster);

                Pelanggan p = new Pelanggan(usernamePelanggan, "dummyPass", "dummy@mail.com", "000", "Dummy Name");

                booking = new Booking(p, k, tgl.toLocalDateTime(), null);
            }
        } catch (SQLException e) {
            System.out.println("Error cari booking by ID: " + e.getMessage());
        }
        return booking;
    }
    
    public static List<Booking> getBookingsById(int id) {
        List<Booking> listBookingSaya = new ArrayList<>();
        String query = "SELECT * FROM booking WHERE id = ?";

        try (Connection conn = getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id); 
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int idBooking = rs.getInt("id");
                int idKapster = rs.getInt("id_kapster");
                Timestamp tgl = rs.getTimestamp("tanggal");
                
                Kapster k = getKapsterById(idKapster);
                
                Booking b = new Booking(null, k, tgl.toLocalDateTime(), null);
                
                listBookingSaya.add(b);
            }
        } catch (SQLException e) {
            System.out.println("Error ambil history booking: " + e.getMessage());
        }
        return listBookingSaya;
    }

    public static void saveFeedback(int idBooking, int rating, String komentar) {
        String query = "INSERT INTO feedback (id_booking, rating, komentar) VALUES (?, ?, ?)";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, idBooking);
            stmt.setInt(2, rating);
            stmt.setString(3, komentar);
            
            stmt.executeUpdate();
            System.out.println("Feedback berhasil disimpan ke Database.");
            
        } catch (SQLException e) {
            System.out.println("Gagal simpan feedback: " + e.getMessage());
        }
    }
    
    public static List<Promo> getAllPromo() {
        List<Promo> listPromo = new ArrayList<>();
        String query = "SELECT * FROM promo";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                listPromo.add(new Promo(
                    rs.getInt("id"),
                    rs.getString("kode"),
                    rs.getDouble("diskon")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error ambil promo: " + e.getMessage());
        }
        return listPromo;
    }

    public static void savePromo(Promo promo) {
        String query = "INSERT INTO promo (kode, diskon) VALUES (?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, promo.getKodePromo());
            stmt.setDouble(2, promo.getDiskon());
            stmt.executeUpdate();
            System.out.println("[DB] Promo berhasil disimpan.");

        } catch (SQLException e) {
            System.out.println("Gagal simpan promo: " + e.getMessage());
        }
    }

    public static void updatePromo(Promo promo) {
        String query = "UPDATE promo SET kode = ?, diskon = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, promo.getKodePromo());
            stmt.setDouble(2, promo.getDiskon());
            stmt.setInt(3, promo.getId());
            
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal update promo: " + e.getMessage());
        }
    }

    public static boolean deletePromo(int idPromo) {
        String query = "DELETE FROM promo WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, idPromo);
            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Gagal hapus promo: " + e.getMessage());
            return false;
        }
    }

    public static void saveKapster(Kapster k) {
        String query = "INSERT INTO kapster (nama, spesialisasi, rating, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, k.getNama());
            stmt.setString(2, k.getSpesialisasi());
            stmt.setDouble(3, k.getRating());
            stmt.setBoolean(4, k.isReady());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal tambah kapster: " + e.getMessage());
        }
    }

    public static void updateKapster(Kapster k) {
        String query = "UPDATE kapster SET nama=?, spesialisasi=?, status=? WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, k.getNama());
            stmt.setString(2, k.getSpesialisasi());
            stmt.setBoolean(3, k.isReady());
            stmt.setInt(4, k.getId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal update kapster: " + e.getMessage());
        }
    }

    public static boolean deleteKapster(int id) {
        String query = "DELETE FROM kapster WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public static void saveKatalog(Katalog k) {
        String query = "INSERT INTO katalog (nama_layanan, harga) VALUES (?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, k.getNamaLayanan());
            stmt.setDouble(2, k.getHarga());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal tambah katalog: " + e.getMessage());
        }
    }

    public static void updateKatalog(Katalog k) {
        String query = "UPDATE katalog SET nama_layanan=?, harga=? WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, k.getNamaLayanan());
            stmt.setDouble(2, k.getHarga());
            stmt.setInt(3, k.getId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal update katalog: " + e.getMessage());
        }
    }

    public static boolean deleteKatalog(int id) {
        String query = "DELETE FROM katalog WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public static List<Booking> getAllBookings() {
        List<Booking> listBooking = new ArrayList<>();
        String query = "SELECT * FROM booking";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int idKapster = rs.getInt("id_kapster");
                Kapster k = getKapsterById(idKapster); 
                
                Booking b = new Booking(null, k, rs.getTimestamp("tanggal").toLocalDateTime(), null);
                
                listBooking.add(b);
            }
        } catch (SQLException e) {
            System.out.println("Error ambil semua booking: " + e.getMessage());
        }
        return listBooking;
    }

    public static boolean deleteBooking(int id) {
        String query = "DELETE FROM booking WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }
    
    public static List<Pengguna> getAllPengguna() {
        List<Pengguna> listUser = new ArrayList<>();
        String query = "SELECT * FROM pelanggan"; 

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Pelanggan p = new Pelanggan(
                    rs.getString("username"), 
                    rs.getString("password"), 
                    rs.getString("email"), 
                    rs.getString("phone"),
                    rs.getString("nama")
                );
                p.setId(rs.getInt("id"));
                listUser.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error ambil user: " + e.getMessage());
        }
        return listUser;
    }

    public static void savePengguna(Pengguna p) {
        String query = "INSERT INTO pelanggan (username, password, email, phone, role, nama) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, p.getUsername());
            stmt.setString(2, p.getPassword());
            stmt.setString(3, p.getEmail());
            stmt.setString(4, p.getPhone());
            stmt.setString(5, p.getRole());

            if (p instanceof Pelanggan) {
                Pelanggan pel = (Pelanggan) p;
                stmt.setString(6, pel.getNama());
                stmt.setBoolean(7, pel.isMember());
            } else {
                stmt.setString(6, p.getUsername());
                stmt.setBoolean(7, false);
            }

            stmt.executeUpdate();
            System.out.println("[DB] Pengguna baru berhasil disimpan.");

        } catch (SQLException e) {
            System.out.println("Gagal simpan pengguna: " + e.getMessage());
        }
    }

    public static void updatePengguna(Pengguna p) {
        String query = "UPDATE pelanggan SET email = ?, phone = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, p.getEmail());
            stmt.setString(2, p.getPhone());
            

            if (p instanceof Pelanggan) {
                Pelanggan pel = (Pelanggan) p;
                stmt.setString(4, pel.getNama());
            } else {
                stmt.setString(4, p.getUsername());
            }

            stmt.setInt(5, p.getId());

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("[DB] Data pengguna berhasil diperbarui.");
            } else {
                System.out.println("[DB] Gagal update: ID Pengguna tidak ditemukan.");
            }

        } catch (SQLException e) {
            System.out.println("Gagal update pengguna: " + e.getMessage());
        }
    }

    public static boolean deletePengguna(int id) {
        String query = "DELETE FROM pelanggan WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }
}