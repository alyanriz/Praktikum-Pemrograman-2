package application;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Controller {
    @FXML private TableView<Mahasiswa> tableMahasiswa;
    @FXML private TableColumn<Mahasiswa, String> colNim;
    @FXML private TableColumn<Mahasiswa, String> colNama;
    
    ObservableList<Mahasiswa> list = FXCollections.observableArrayList(
    		new Mahasiswa(1, "Jane", "123"),
    		new Mahasiswa(2, "Kazuha", "2910"),
    		new Mahasiswa(3, "Harumasa", "197"),
    		new Mahasiswa(4, "Mitya", "082"),
    		new Mahasiswa(5, "Suo", "283"),
    		new Mahasiswa(6, "Vivian", "104"),
    		new Mahasiswa(7, "Aria", "076"),
    		new Mahasiswa(8, "Linnea", "235"),
    		new Mahasiswa(9, "Miyabi", "196"),
    		new Mahasiswa(10, "Columbina", "141")
    		);
    
    public void initialize() {
    	colNim.setCellValueFactory(new PropertyValueFactory<>("nim"));
    	colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
    	
    	tableMahasiswa.setItems(list);
    }
}