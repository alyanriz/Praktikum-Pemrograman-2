package com.example.praktikum7.dao;

import com.example.praktikum7.db.DatabaseConnection;
import com.example.praktikum7.model.Buku;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class BukuDAO {
    public ObservableList<Buku> getAll() {
        ObservableList<Buku> list = FXCollections.observableArrayList();
        String sql = "SELECT * FROM buku";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(new Buku(
                        rs.getInt("buku_id"),
                        rs.getString("judul"),
                        rs.getString("penulis"),
                        rs.getDouble("harga"), // ganti getInt jika di model bertipe int
                        rs.getInt("stok")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void insert(Buku b) {
        String sql = "INSERT INTO buku (judul, penulis, harga, stok) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, b.getJudul());
            stmt.setString(2, b.getPenulis());
            stmt.setDouble(3, b.getHarga());
            stmt.setInt(4, b.getStok());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void update(Buku b) {
        String sql = "UPDATE buku SET judul = ?, penulis = ?, harga = ?, stok = ? WHERE buku_id = ?";
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, b.getJudul());
            stmt.setString(2, b.getPenulis());
            stmt.setDouble(3, b.getHarga());
            stmt.setInt(4, b.getStok());
            stmt.setInt(5, b.getBukuId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM buku WHERE buku_id = ?";
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}