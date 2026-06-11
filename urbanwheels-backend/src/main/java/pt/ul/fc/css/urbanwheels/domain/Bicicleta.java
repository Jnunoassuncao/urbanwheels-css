package pt.ul.fc.css.urbanwheels.domain;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "bicicleta")
public class Bicicleta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String modelo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoBicicleta estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estacao_id")
    private Estacao estacaoAtual;

    @OneToMany(mappedBy = "bicicleta", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Manutencao> manutencoes = new ArrayList<>();

    @OneToMany(mappedBy = "bicicleta", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Viagem> viagens = new ArrayList<>();

    public Bicicleta() {
    }

    public Bicicleta(String modelo, EstadoBicicleta estado, Estacao estacaoAtual) {
        this.modelo = modelo;
        this.estado = estado;
        this.estacaoAtual = estacaoAtual;
    }

    // GETTERS / SETTERS

    public Long getId() { return id; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public EstadoBicicleta getEstado() { return estado; }
    public void setEstado(EstadoBicicleta estado) { this.estado = estado; }

    public Estacao getEstacaoAtual() { return estacaoAtual; }
    public void setEstacaoAtual(Estacao estacaoAtual) { this.estacaoAtual = estacaoAtual; }

    public List<Manutencao> getManutencoes() { return manutencoes; }

    public List<Viagem> getViagens() { return viagens; }

    // MÉTODOS ÚTEIS PARA LÓGICA DE NEGÓCIO

    public boolean isDisponivel() {
        return this.estado == EstadoBicicleta.DISPONIVEL;
    }

    public boolean isEmUso() {
        return this.estado == EstadoBicicleta.EM_USO;
    }

    public boolean isEmManutencao() {
        return this.estado == EstadoBicicleta.EM_MANUTENCAO;
    }
}


