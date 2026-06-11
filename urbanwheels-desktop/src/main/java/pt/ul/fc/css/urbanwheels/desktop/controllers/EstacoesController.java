package pt.ul.fc.css.urbanwheels.desktop.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import pt.ul.fc.css.urbanwheels.desktop.dto.EstacaoDTO;
import pt.ul.fc.css.urbanwheels.desktop.services.ApiService;

public class EstacoesController {

    @FXML private TableView<EstacaoDTO> tabelaEstacoes;
    @FXML private TableColumn<EstacaoDTO, Long> colId;
    @FXML private TableColumn<EstacaoDTO, String> colNome;
    @FXML private TableColumn<EstacaoDTO, Double> colLat;
    @FXML private TableColumn<EstacaoDTO, Double> colLon;
    @FXML private TableColumn<EstacaoDTO, Integer> colCap;
    @FXML private TableColumn<EstacaoDTO, Integer> colBikes;

    private final ApiService api = new ApiService();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colLat.setCellValueFactory(new PropertyValueFactory<>("latitude"));
        colLon.setCellValueFactory(new PropertyValueFactory<>("longitude"));
        colCap.setCellValueFactory(new PropertyValueFactory<>("capacidadeMaxima"));
        colBikes.setCellValueFactory(new PropertyValueFactory<>("bicicletasAtuais"));

        carregarEstacoes();
    }

    private void carregarEstacoes() {
        try {
            var lista = api.getAllStations();
            tabelaEstacoes.getItems().setAll(lista);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
