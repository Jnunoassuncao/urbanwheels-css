package pt.ul.fc.css.urbanwheels.desktop.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import pt.ul.fc.css.urbanwheels.desktop.dto.UserDTO;
import pt.ul.fc.css.urbanwheels.desktop.services.ApiService;

import java.util.List;

public class UsersController {

    @FXML
    private TableView<UserDTO> usersTable;

    @FXML
    private TableColumn<UserDTO, Long> idColumn;

    @FXML
    private TableColumn<UserDTO, String> nomeColumn;

    @FXML
    private TableColumn<UserDTO, String> emailColumn;

    @FXML
    private TableColumn<UserDTO, String> tipoColumn;

    private final ApiService api = new ApiService();

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nomeColumn.setCellValueFactory(new PropertyValueFactory<>("nome"));   // CERTO
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        tipoColumn.setCellValueFactory(new PropertyValueFactory<>("tipo"));   // CERTO

        loadUsers();
    }

    private void loadUsers() {
        try {
            List<UserDTO> users = api.getAllUsers();
            usersTable.setItems(FXCollections.observableArrayList(users));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
