package pt.ul.fc.css.urbanwheels.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.ul.fc.css.urbanwheels.domain.Utilizador;

public interface UserRepository extends JpaRepository<Utilizador, Long> {

    boolean existsByEmail(String email);

    // NECESSÁRIO PARA LOGIN
    Utilizador findByEmail(String email);
}
