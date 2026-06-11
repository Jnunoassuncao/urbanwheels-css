package pt.ul.fc.css.urbanwheels.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.ul.fc.css.urbanwheels.domain.Bicicleta;
import pt.ul.fc.css.urbanwheels.domain.EstadoBicicleta;

import java.util.List;

public interface BicicletaRepository extends JpaRepository<Bicicleta, Long> {

    List<Bicicleta> findByEstado(EstadoBicicleta estado);
}
