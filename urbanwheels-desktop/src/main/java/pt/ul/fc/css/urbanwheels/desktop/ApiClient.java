package pt.ul.fc.css.urbanwheels.desktop;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.entity.UrlEncodedFormEntity;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.NameValuePair;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.message.BasicNameValuePair;

import pt.ul.fc.css.urbanwheels.desktop.dto.EstacaoDTO;
import pt.ul.fc.css.urbanwheels.desktop.dto.UserDTO;

import java.util.ArrayList;
import java.util.List;

public class ApiClient {

    private static final String BASE_URL = "http://localhost:8080/api";
    private final ObjectMapper mapper = new ObjectMapper();

    // -------------------------------------------------------------
    // GET /estacoes
    // -------------------------------------------------------------
    public List<EstacaoDTO> listarEstacoes() throws Exception {
        String url = BASE_URL + "/estacoes";

        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(url);
            var response = client.execute(request);
            String json = EntityUtils.toString(response.getEntity());
            return mapper.readValue(json, new TypeReference<>() {});
        }
    }

    // -------------------------------------------------------------
    // GET /estacoes/{id}
    // -------------------------------------------------------------
    public EstacaoDTO obterEstacao(long id) throws Exception {
        String url = BASE_URL + "/estacoes/" + id;

        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(url);
            var response = client.execute(request);
            String json = EntityUtils.toString(response.getEntity());
            return mapper.readValue(json, EstacaoDTO.class);
        }
    }

    // -------------------------------------------------------------
    // POST /estacoes
    // -------------------------------------------------------------
    public EstacaoDTO criarEstacao(String nome, double lat, double lon, int capacidade) throws Exception {
        String url = BASE_URL + "/estacoes";

        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPost request = new HttpPost(url);

            List<NameValuePair> params = new ArrayList<>();
            params.add(new BasicNameValuePair("nome", nome));
            params.add(new BasicNameValuePair("latitude", String.valueOf(lat)));
            params.add(new BasicNameValuePair("longitude", String.valueOf(lon)));
            params.add(new BasicNameValuePair("capacidadeMaxima", String.valueOf(capacidade)));

            request.setEntity(new UrlEncodedFormEntity(params));

            var response = client.execute(request);
            String json = EntityUtils.toString(response.getEntity());
            return mapper.readValue(json, EstacaoDTO.class);
        }
    }

        // -------------------------------------------------------------
        // GET /utilizadores/email/{email}  (Login mock)
        // -------------------------------------------------------------
    public UserDTO login(String email) throws Exception {
        String url = BASE_URL + "/utilizadores/email/" + email;

        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(url);
            var response = client.execute(request);

            if (response.getCode() != 200) {
                return null; // user inválido
            }

            String json = EntityUtils.toString(response.getEntity());
            return mapper.readValue(json, UserDTO.class);
        }
    }

}
