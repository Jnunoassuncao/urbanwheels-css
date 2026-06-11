package pt.ul.fc.css.urbanwheels.desktop;

import pt.ul.fc.css.urbanwheels.desktop.dto.EstacaoDTO;
import java.util.List;

public class DataModel {

    private List<EstacaoDTO> estacoes;

    public List<EstacaoDTO> getEstacoes() {
        return estacoes;
    }

    public void setEstacoes(List<EstacaoDTO> estacoes) {
        this.estacoes = estacoes;
    }
}
