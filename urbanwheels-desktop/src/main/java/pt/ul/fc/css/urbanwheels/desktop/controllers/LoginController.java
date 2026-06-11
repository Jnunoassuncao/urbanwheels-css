package pt.ul.fc.css.urbanwheels.desktop.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pt.ul.fc.css.urbanwheels.desktop.dto.UserDTO;
import pt.ul.fc.css.urbanwheels.desktop.services.ApiService;

public class LoginController {

    @FXML
    private TextField usernameField;

    private final ApiService api = new ApiService();

    @FXML
    public void onLoginClicked() {
        try {
            String email = usernameField.getText().trim();

            if (email.isEmpty()) {
                showError("O email não pode estar vazio.");
                return;
            }

            UserDTO user = api.login(email);

            if (user == null) {
                showError("Utilizador não encontrado!");
                return;
            }

            openMainWindow(user);

        } catch (Exception e) {
            e.printStackTrace();
            showError("Erro inesperado: " + e.getMessage());
        }
    }

    private void openMainWindow(UserDTO user) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/main.fxml"));
        Scene scene = new Scene(loader.load());

        MainController controller = loader.getController();
        controller.setUser(user);

        Stage stage = (Stage) usernameField.getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("UrbanWheels - Dashboard (" + user.getNome() + ")");
        stage.show();
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText("Erro no login");
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
