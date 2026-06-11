package pt.ul.fc.css.urbanwheels.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "manutencao")
public class Manutencao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime data;

    @Column(nullable = false)
    private String descricao;

    @Column(nullable = false)
    private double custo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bicicleta_id", nullable = false)
    private Bicicleta bicicleta;

    public Manutencao() {}

    public Manutencao(LocalDateTime data, String descricao, double custo, Bicicleta bicicleta) {
        this.data = data;
        this.descricao = descricao;
        this.custo = custo;
        this.bicicleta = bicicleta;
    }

    // GETTERS / SETTERS

    public Long getId() { return id; }
    public LocalDateTime getData() { return data; }
    public void setData(LocalDateTime data) { this.data = data; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getCusto() { return custo; }
    public void setCusto(double custo) { this.custo = custo; }

    public Bicicleta getBicicleta() { return bicicleta; }
    public void setBicicleta(Bicicleta bicicleta) { this.bicicleta = bicicleta; }
}
