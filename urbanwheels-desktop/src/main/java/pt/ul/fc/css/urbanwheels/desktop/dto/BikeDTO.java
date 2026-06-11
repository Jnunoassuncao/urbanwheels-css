package pt.ul.fc.css.urbanwheels.desktop.dto;

public class BikeDTO {

    private Long id;
    private String modelo;
    private String estado;
    private Long estacaoAtualId;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Long getEstacaoAtualId() { return estacaoAtualId; }
    public void setEstacaoAtualId(Long estacaoAtualId) {
        this.estacaoAtualId = estacaoAtualId;
    }
}
