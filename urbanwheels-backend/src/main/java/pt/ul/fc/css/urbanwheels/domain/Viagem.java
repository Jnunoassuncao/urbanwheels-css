package pt.ul.fc.css.urbanwheels.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "viagem")
public class Viagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bicicleta_id", nullable = false)
    private Bicicleta bicicleta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "utilizador_id", nullable = false)
    private Utilizador utilizador;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estacao_origem_id", nullable = false)
    private Estacao estacaoOrigem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estacao_destino_id")
    private Estacao estacaoDestino;

    @Column(nullable = false)
    private LocalDateTime inicio;

    private LocalDateTime fim;

    public Viagem() {}

    public Viagem(Bicicleta bicicleta, Utilizador utilizador, Estacao estacaoOrigem, LocalDateTime inicio) {
        this.bicicleta = bicicleta;
        this.utilizador = utilizador;
        this.estacaoOrigem = estacaoOrigem;
        this.inicio = inicio;
    }

    // GETTERS / SETTERS

    public Long getId() { return id; }

    public Bicicleta getBicicleta() { return bicicleta; }
    public void setBicicleta(Bicicleta bicicleta) { this.bicicleta = bicicleta; }

    public Utilizador getUtilizador() { return utilizador; }
    public void setUtilizador(Utilizador utilizador) { this.utilizador = utilizador; }

    public Estacao getEstacaoOrigem() { return estacaoOrigem; }
    public void setEstacaoOrigem(Estacao estacaoOrigem) { this.estacaoOrigem = estacaoOrigem; }

    public Estacao getEstacaoDestino() { return estacaoDestino; }
    public void setEstacaoDestino(Estacao estacaoDestino) { this.estacaoDestino = estacaoDestino; }

    public LocalDateTime getInicio() { return inicio; }
    public void setInicio(LocalDateTime inicio) { this.inicio = inicio; }

    public LocalDateTime getFim() { return fim; }
    public void setFim(LocalDateTime fim) { this.fim = fim; }
}
