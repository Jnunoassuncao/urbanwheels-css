package pt.ul.fc.css.urbanwheels.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.ul.fc.css.urbanwheels.domain.Manutencao;

public interface ManutencaoRepository extends JpaRepository<Manutencao, Long> {
}
