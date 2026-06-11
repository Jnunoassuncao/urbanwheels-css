package pt.ul.fc.css.urbanwheels.desktop.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;
import pt.ul.fc.css.urbanwheels.desktop.dto.UserDTO;

public class MainController {

    @FXML
    private Label welcomeLabel;

    private UserDTO currentUser;

    /** Chamado pelo LoginController depois do login */
    public void setUser(UserDTO user) {
        this.currentUser = user;
        if (welcomeLabel != null && user != null) {
            welcomeLabel.setText("Bem-vindo, " + user.getNome() + " (" + user.getTipo() + ")");
        }
    }

    @FXML
    public void initialize() {
        if (currentUser != null && welcomeLabel != null) {
            welcomeLabel.setText("Bem-vindo, " + currentUser.getNome() + " (" + currentUser.getTipo() + ")");
        }
    }

    /** Abre janela de utilizadores */
    @FXML
    private void onOpenUsersClicked() {
        openWindow("/users.fxml", "Lista de Utilizadores");
    }

    /** Abre janela de estações */
    @FXML
    private void onOpenStationsClicked() {
        openWindow("/estacoes.fxml", "Estações");
    }

    /** Abre janela de bicicletas */
    @FXML
    private void onOpenBikesClicked() {
        openWindow("/bikes.fxml", "Bicicletas");
    }

    /** Função genérica para abrir janelas */
    private void openWindow(String resource, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(resource));
            Scene scene = new Scene(loader.load());

            Stage dialog = new Stage();
            dialog.setTitle(title);
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setScene(scene);
            dialog.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
