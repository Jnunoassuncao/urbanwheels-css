package pt.ul.fc.css.urbanwheels.dto;

import pt.ul.fc.css.urbanwheels.domain.EstadoBicicleta;

public class BicicletaDTO {

    public Long id;
    public String modelo;
    public EstadoBicicleta estado;
    public Long estacaoAtualId; // pode ser null se estiver em uso

}
