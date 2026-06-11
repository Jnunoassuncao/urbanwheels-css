package pt.ul.fc.css.urbanwheels.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "utilizador")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Utilizador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String nome;

    public Utilizador() { }

    public Utilizador(String email, String nome) {
        this.email = email;
        this.nome = nome;
    }

    // GETTERS / SETTERS

    public Long getId() { return id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
}
