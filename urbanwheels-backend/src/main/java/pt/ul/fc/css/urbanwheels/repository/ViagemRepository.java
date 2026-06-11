package pt.ul.fc.css.urbanwheels.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.ul.fc.css.urbanwheels.domain.Utilizador;
import pt.ul.fc.css.urbanwheels.domain.Viagem;

import java.util.List;

public interface ViagemRepository extends JpaRepository<Viagem, Long> {

    List<Viagem> findByUtilizador(Utilizador utilizador);
}
