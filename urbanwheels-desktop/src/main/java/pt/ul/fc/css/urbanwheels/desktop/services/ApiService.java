package pt.ul.fc.css.urbanwheels.desktop.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import pt.ul.fc.css.urbanwheels.desktop.dto.UserDTO;
import pt.ul.fc.css.urbanwheels.desktop.dto.EstacaoDTO;
import pt.ul.fc.css.urbanwheels.desktop.dto.BikeDTO;


import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ApiService {

    private static final String USERS_URL = "http://localhost:8081/api/utilizadores";
    private static final String ESTACOES_URL = "http://localhost:8081/api/estacoes";

    private final ObjectMapper mapper = new ObjectMapper();

    // ============================================
    //                  LOGIN
    // ============================================
    public UserDTO login(String email) throws Exception {

        String urlStr = USERS_URL + "/email/" + email;
        URL url = new URL(urlStr);

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Accept", "application/json");

        if (conn.getResponseCode() != 200) {
            return null;  // utilizador não encontrado
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder json = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            json.append(line);
        }

        conn.disconnect();

        return mapper.readValue(json.toString(), UserDTO.class);
    }

    // ============================================
    //          LISTAR UTILIZADORES
    // ============================================
    public List<UserDTO> getAllUsers() throws Exception {

        URL url = new URL(USERS_URL);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Accept", "application/json");

        if (conn.getResponseCode() != 200) {
            conn.disconnect();
            return Collections.emptyList();
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder json = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            json.append(line);
        }

        conn.disconnect();

        UserDTO[] arr = mapper.readValue(json.toString(), UserDTO[].class);
        return Arrays.asList(arr);
    }

    // ============================================
    //          LISTAR ESTAÇÕES
    // ============================================
    public List<EstacaoDTO> getAllStations() throws Exception {

        URL url = new URL(ESTACOES_URL);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Accept", "application/json");

        if (conn.getResponseCode() != 200) {
            conn.disconnect();
            return Collections.emptyList();
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder json = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            json.append(line);
        }

        conn.disconnect();

        EstacaoDTO[] arr = mapper.readValue(json.toString(), EstacaoDTO[].class);
        return Arrays.asList(arr);
    }

    /** Buscar todas as bicicletas */
    public java.util.List<BikeDTO> getAllBikes() throws Exception {
        String urlStr = "http://localhost:8081/api/bicicletas";  // endpoint do backend
        URL url = new URL(urlStr);

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Accept", "application/json");

        if (conn.getResponseCode() != 200) {
            conn.disconnect();
            return java.util.Collections.emptyList();
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder json = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            json.append(line);
        }

        conn.disconnect();

        // JSON → List<BikeDTO>
        BikeDTO[] arr = mapper.readValue(json.toString(), BikeDTO[].class);
        return java.util.Arrays.asList(arr);
    }

}
