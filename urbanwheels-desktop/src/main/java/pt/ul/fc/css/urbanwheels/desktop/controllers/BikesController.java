package pt.ul.fc.css.urbanwheels.desktop.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import pt.ul.fc.css.urbanwheels.desktop.dto.BikeDTO;
import pt.ul.fc.css.urbanwheels.desktop.services.ApiService;

import java.util.List;

public class BikesController {

    @FXML private TableView<BikeDTO> bikesTable;
    @FXML private TableColumn<BikeDTO, Long> idColumn;
    @FXML private TableColumn<BikeDTO, String> estadoColumn;
    @FXML private TableColumn<BikeDTO, Long> estacaoColumn;

    private final ApiService api = new ApiService();

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        estadoColumn.setCellValueFactory(new PropertyValueFactory<>("estado"));
        estacaoColumn.setCellValueFactory(new PropertyValueFactory<>("estacaoAtualId"));
        loadBikes();
    }

    private void loadBikes() {
        try {
            List<BikeDTO> bikes = api.getAllBikes();
            bikesTable.setItems(FXCollections.observableArrayList(bikes));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
