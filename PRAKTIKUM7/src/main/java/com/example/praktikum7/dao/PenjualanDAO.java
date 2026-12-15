package com.example.praktikum7.dao;

import com.example.praktikum7.db.DatabaseConnection;
import com.example.praktikum7.model.Buku;
import com.example.praktikum7.model.Pelanggan;
import com.example.praktikum7.model.Penjualan;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class PenjualanDAO {

    public ObservableList<Penjualan> getAll() {
        ObservableList<Penjualan> list = FXCollections.observableArrayList();
        String sql = "SELECT p.penjualan_id, p.jumlah, p.total_harga, p.tanggal, " +
                "pel.pelanggan_id, pel.nama, pel.email, pel.telepon, " +
                "b.buku_id, b.judul, b.penulis, b.harga, b.stok " +
                "FROM penjualan p " +
                "JOIN pelanggan pel ON p.pelanggan_id = pel.pelanggan_id " +
                "JOIN buku b ON p.buku_id = b.buku_id";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Pelanggan pel = new Pelanggan(
                        rs.getInt("pelanggan_id"),
                        rs.getString("nama"),
                        rs.getString("email"),
                        rs.getString("telepon")
                );
                Buku buku = new Buku(
                        rs.getInt("buku_id"),
                        rs.getString("judul"),
                        rs.getString("penulis"),
                        rs.getDouble("harga"),
                        rs.getInt("stok")
                );
                list.add(new Penjualan(
                        rs.getInt("penjualan_id"),
                        rs.getInt("jumlah"),
                        rs.getDouble("total_harga"),
                        rs.getString("tanggal"),
                        buku,
                        pel
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void insert(Penjualan pj) {
        String sql = "INSERT INTO penjualan (pelanggan_id, buku_id, jumlah, total_harga, tanggal) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, pj.getPelanggan().getPelangganId());
            stmt.setInt(2, pj.getBuku().getBukuId());
            stmt.setInt(3, pj.getJumlah());
            stmt.setDouble(4, pj.getTotalHarga());
            stmt.setDate(5, Date.valueOf(pj.getTanggal()));
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void update(Penjualan pj) {
        String sql = "UPDATE penjualan SET pelanggan_id = ?, buku_id = ?, jumlah = ?, total_harga = ?, tanggal = ? WHERE penjualan_id = ?";
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, pj.getPelanggan().getPelangganId());
            stmt.setInt(2, pj.getBuku().getBukuId());
            stmt.setInt(3, pj.getJumlah());
            stmt.setDouble(4, pj.getTotalHarga());
            stmt.setDate(5, Date.valueOf(pj.getTanggal()));
            stmt.setInt(6, pj.getPenjualanId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM penjualan WHERE penjualan_id = ?";
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}