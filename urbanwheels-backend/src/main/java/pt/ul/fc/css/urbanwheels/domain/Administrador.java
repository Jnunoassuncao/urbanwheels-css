package pt.ul.fc.css.urbanwheels.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "administrador")
public class Administrador extends Utilizador {

    public Administrador() {
        super();
    }

    public Administrador(String email, String nome) {
        super(email, nome);
    }
}
