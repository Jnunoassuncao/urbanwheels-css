package pt.ul.fc.css.urbanwheels.domain;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "estacao")
public class Estacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nome;

    @Column(nullable = false)
    private double latitude;

    @Column(nullable = false)
    private double longitude;

    @Column(name = "capacidade_maxima", nullable = false)
    private int capacidadeMaxima;

    @OneToMany(mappedBy = "estacaoAtual", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Bicicleta> bicicletas = new ArrayList<>();

    public Estacao() {
    }

    public Estacao(String nome, double latitude, double longitude, int capacidadeMaxima) {
        this.nome = nome;
        this.latitude = latitude;
        this.longitude = longitude;
        this.capacidadeMaxima = capacidadeMaxima;
    }

    // HELPERS DE DOMÍNIO

    public void adicionarBicicleta(Bicicleta bicicleta) {
        if (bicicleta == null) return;
        if (!bicicletas.contains(bicicleta)) {
            if (!temCapacidadeDisponivel()) {
                throw new IllegalStateException("Estação sem capacidade para mais bicicletas.");
            }
            bicicletas.add(bicicleta);
            bicicleta.setEstacaoAtual(this);
        }
    }

    public void removerBicicleta(Bicicleta bicicleta) {
        if (bicicleta == null) return;
        if (bicicletas.remove(bicicleta)) {
            bicicleta.setEstacaoAtual(null);
        }
    }

    public boolean temCapacidadeDisponivel() {
        return bicicletas.size() < capacidadeMaxima;
    }

    // GETTERS / SETTERS

    public Long getId() { return id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public int getCapacidadeMaxima() { return capacidadeMaxima; }
    public void setCapacidadeMaxima(int capacidadeMaxima) { this.capacidadeMaxima = capacidadeMaxima; }

    public List<Bicicleta> getBicicletas() { return bicicletas; }
}
