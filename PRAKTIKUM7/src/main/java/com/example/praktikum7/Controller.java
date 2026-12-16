package com.example.praktikum7;

import com.example.praktikum7.dao.BukuDAO;
import com.example.praktikum7.dao.PelangganDAO;
import com.example.praktikum7.dao.PenjualanDAO;
import com.example.praktikum7.model.Buku;
import com.example.praktikum7.model.Pelanggan;
import com.example.praktikum7.model.Penjualan;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class Controller {
    @FXML
    private Button btnAddBuku;

    @FXML
    private Button btnAddPelanggan;

    @FXML
    private Button btnAddPenjualan;

    @FXML
    private Button btnDeleteBuku;

    @FXML
    private Button btnDeletePelanggan;

    @FXML
    private Button btnDeletePenjualan;

    @FXML
    private Button btnEditBuku;

    @FXML
    private Button btnEditPelanggan;

    @FXML
    private Button btnEditPenjualan;

    @FXML
    private ComboBox<Buku> cmbBuku;

    @FXML
    private ComboBox<Pelanggan> cmbPelanggan;

    @FXML
    private TableColumn<Penjualan, Buku> colBuku;

    @FXML
    private TableColumn<Pelanggan, String> colEmail;

    @FXML
    private TableColumn<Buku, Double> colHarga;

    @FXML
    private TableColumn<Buku, String> colJudul;

    @FXML
    private TableColumn<Penjualan, Integer> colJumlah;

    @FXML
    private TableColumn<Pelanggan, String> colNama;

    @FXML
    private TableColumn<Penjualan, Pelanggan> colPelanggan;

    @FXML
    private TableColumn<Buku, String> colPenulis;

    @FXML
    private TableColumn<Buku, Integer> colStok;

    @FXML
    private TableColumn<Penjualan, String> colTanggal;

    @FXML
    private TableColumn<Pelanggan, String> colTelepon;

    @FXML
    private TableColumn<Penjualan, Double> colTotalHarga;

    @FXML
    private DatePicker dpTanggal;

    @FXML
    private TableView<Buku> tableBuku;

    @FXML
    private TableView<Pelanggan> tablePelanggan;

    @FXML
    private TableView<Penjualan> tablePenjualan;

    @FXML
    private TextField tfEmail;

    @FXML
    private TextField tfHarga;

    @FXML
    private TextField tfJudul;

    @FXML
    private TextField tfJumlah;

    @FXML
    private TextField tfNama;

    @FXML
    private TextField tfPenulis;

    @FXML
    private TextField tfStok;

    @FXML
    private TextField tfTelepon;

    private ObservableList<Pelanggan> listPelanggan = FXCollections.observableArrayList();
    private Pelanggan selectedPelanggan;
    private PelangganDAO pelangganDAO = new PelangganDAO();

    private ObservableList<Buku> listBuku = FXCollections.observableArrayList();
    private Buku selectedBuku;
    private BukuDAO bukuDAO = new BukuDAO();

    private ObservableList<Penjualan> listPenjualan = FXCollections.observableArrayList();
    private Penjualan selectedPenjualan;
    private PenjualanDAO penjualanDAO = new PenjualanDAO();

    public void initialize() {
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colTelepon.setCellValueFactory((new PropertyValueFactory<>("telepon")));
        tablePelanggan.setItems(listPelanggan);

        loadDataPelanggan();

        tablePelanggan.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                selectedPelanggan = newVal;

                tfNama.setText(newVal.getNama());
                tfEmail.setText(newVal.getEmail());
                tfTelepon.setText(newVal.getTelepon());
            }
        });

        colJudul.setCellValueFactory(new PropertyValueFactory<>("judul"));
        colPenulis.setCellValueFactory(new PropertyValueFactory<>("penulis"));
        colHarga.setCellValueFactory(new PropertyValueFactory<>("harga"));
        colStok.setCellValueFactory(new PropertyValueFactory<>("stok"));
        tableBuku.setItems(listBuku);

        loadDataBuku();

        tableBuku.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                selectedBuku = newVal;

                tfJudul.setText(newVal.getJudul());
                tfPenulis.setText(newVal.getPenulis());
                tfHarga.setText(String.valueOf(newVal.getHarga()));
                tfStok.setText(String.valueOf(newVal.getStok()));
            }
        });

        colPelanggan.setCellValueFactory(new PropertyValueFactory<>("pelanggan"));
        colBuku.setCellValueFactory(new PropertyValueFactory<>("buku"));
        colJumlah.setCellValueFactory(new PropertyValueFactory<>("jumlah"));
        colTotalHarga.setCellValueFactory(new PropertyValueFactory<>("totalHarga"));
        colTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggal"));

        cmbPelanggan.setItems(listPelanggan);
        cmbBuku.setItems(listBuku);
        tablePenjualan.setItems(listPenjualan);

        loadDataPenjualan();

        tablePenjualan.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                selectedPenjualan = newVal;
                cmbPelanggan.setValue(newVal.getPelanggan());
                cmbBuku.setValue(newVal.getBuku());
                tfJumlah.setText(String.valueOf(newVal.getJumlah()));
                dpTanggal.setValue(LocalDate.parse(newVal.getTanggal()));
            }
        });
    }

    private void loadDataPelanggan() {
        listPelanggan.setAll(pelangganDAO.getAll());
    }

    private void loadDataBuku() {
        listBuku.setAll(bukuDAO.getAll());
    }

    private void loadDataPenjualan() {
        listPenjualan.setAll(penjualanDAO.getAll());
    }

    @FXML
    private void handleAddPelanggan() {
        if (tfNama.getText().isEmpty() || tfEmail.getText().isEmpty() || tfTelepon.getText().isEmpty()) {
            showAlert("Peringatan", "Semua field pelanggan harus diisi!");
            return;
        }

        Pelanggan baru = new Pelanggan(0, tfNama.getText(), tfEmail.getText(), tfTelepon.getText());
        pelangganDAO.insert(baru);

        loadDataPelanggan();
        clearFormPelanggan();
    }

    @FXML
    private void handleEditPelanggan() {
        if (selectedPelanggan == null) {
            showAlert("Peringatan", "Pilih data pelanggan di tabel terlebih dahulu!");
            return;
        }

        Pelanggan update = new Pelanggan(
                selectedPelanggan.getPelangganId(),
                tfNama.getText(),
                tfEmail.getText(),
                tfTelepon.getText()
        );
        pelangganDAO.update(update);

        loadDataPelanggan();
        clearFormPelanggan();
    }

    @FXML
    private void handleDeletePelanggan() {
        if (selectedPelanggan == null) {
            showAlert("Peringatan", "Pilih data pelanggan yang ingin dihapus!");
            return;
        }

        pelangganDAO.delete(selectedPelanggan.getPelangganId());

        loadDataPelanggan();
        clearFormPelanggan();
    }

    private void clearFormPelanggan() {
        tfNama.clear();
        tfEmail.clear();
        tfTelepon.clear();
        selectedPelanggan = null;
    }

    @FXML
    private void handleAddBuku() {
        if (tfJudul.getText().isEmpty() || tfPenulis.getText().isEmpty() || tfHarga.getText().isEmpty() || tfStok.getText().isEmpty()) {
            showAlert("Peringatan", "Semua field pelanggan harus diisi!");
            return;
        }

        try {
            double harga = Double.parseDouble(tfHarga.getText());
            int stok = Integer.parseInt(tfStok.getText());

            Buku baru = new Buku(0, tfJudul.getText(), tfPenulis.getText(), harga, stok);
            bukuDAO.insert(baru);

            loadDataBuku();
            clearFormBuku();
        } catch (NumberFormatException e) {
            showAlert("Format Salah", "Harga dan stok harus berbentuk angka");
        }
    }

    @FXML
    private void handleEditBuku() {
        if (selectedBuku == null) {
            showAlert("Peringatan", "Pilih data buku di tabel terlebih dahulu!");
            return;
        }

        try {
            double harga = Double.parseDouble(tfHarga.getText());
            int stok = Integer.parseInt(tfStok.getText());

            Buku update = new Buku(
                    selectedBuku.getBukuId(),
                    tfJudul.getText(),
                    tfPenulis.getText(),
                    harga,
                    stok
            );
            bukuDAO.update(update);

            loadDataBuku();
            clearFormBuku();
        } catch (NumberFormatException e) {
            showAlert("Format Salah", "Harga dan stok harus berbentuk angka");
        }
    }

    @FXML
    private void handleDeleteBuku() {
        if (selectedBuku == null) {
            showAlert("Peringatan", "Pilih data buku yang ingin dihapus!");
            return;
        }

        bukuDAO.delete(selectedBuku.getBukuId());

        loadDataBuku();
        clearFormBuku();
    }

    private void clearFormBuku() {
        tfJudul.clear();
        tfPenulis.clear();
        tfHarga.clear();
        tfStok.clear();
        selectedBuku = null;
    }

    @FXML
    private void handleAddPenjualan() {
        if (cmbPelanggan.getValue() == null || cmbBuku.getValue() == null || tfJumlah.getText().isEmpty() || dpTanggal.getValue() == null) {
            showAlert("Peringatan", "Semua field penjualan harus diisi!");
            return;
        }

        Pelanggan pel = cmbPelanggan.getValue();
        Buku buku = cmbBuku.getValue();
        int jumlah = Integer.parseInt(tfJumlah.getText());
        double totalHarga = buku.getHarga() * jumlah;
        String tanggal = dpTanggal.getValue().toString();

        Penjualan baru = new Penjualan(0, jumlah, totalHarga, tanggal, buku, pel);
        penjualanDAO.insert(baru);

        loadDataPenjualan();
        clearFormPenjualan();
    }

    @FXML
    private void handleEditPenjualan() {
        if (selectedPenjualan == null) {
            showAlert("Peringatan", "Pilih data penjualan di tabel terlebih dahulu!");
            return;
        }

        Pelanggan pel = cmbPelanggan.getValue();
        Buku buku = cmbBuku.getValue();
        int jumlah = Integer.parseInt(tfJumlah.getText());
        double totalHarga = buku.getHarga() * jumlah;
        String tanggal = dpTanggal.getValue().toString();

        Penjualan baru = new Penjualan(selectedPenjualan.getPenjualanId(), jumlah, totalHarga, tanggal, buku, pel);
        penjualanDAO.update(baru);

        loadDataPenjualan();
        clearFormPenjualan();
    }

    @FXML
    private void handleDeletePenjualan() {
        if (selectedPenjualan == null) {
            showAlert("Peringatan", "Pilih data penjualan yang ingin dihapus!");
            return;
        }

        penjualanDAO.delete(selectedPenjualan.getPenjualanId());

        loadDataPenjualan();
        clearFormPenjualan();
    }

    private void clearFormPenjualan() {
        cmbPelanggan.setValue(null);
        cmbBuku.setValue(null);
        tfJumlah.clear();
        dpTanggal.setValue(null);
        selectedPenjualan = null;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}