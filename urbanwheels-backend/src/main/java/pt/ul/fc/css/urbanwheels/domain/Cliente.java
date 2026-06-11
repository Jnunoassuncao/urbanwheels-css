package pt.ul.fc.css.urbanwheels.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "cliente")
public class Cliente extends Utilizador {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoSubscricao tipoSubscricao;

    public Cliente() {
        super();
    }

    public Cliente(String email, String nome, TipoSubscricao tipoSubscricao) {
        super(email, nome);
        this.tipoSubscricao = tipoSubscricao;
    }

    public TipoSubscricao getTipoSubscricao() {
        return tipoSubscricao;
    }

    public void setTipoSubscricao(TipoSubscricao tipoSubscricao) {
        this.tipoSubscricao = tipoSubscricao;
    }
}

