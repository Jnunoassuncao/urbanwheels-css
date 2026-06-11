package pt.ul.fc.css.urbanwheels.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ul.fc.css.urbanwheels.domain.*;
import pt.ul.fc.css.urbanwheels.repository.BicicletaRepository;
import pt.ul.fc.css.urbanwheels.repository.ManutencaoRepository;

import java.time.LocalDateTime;

@Service
public class MaintenanceService {

    private final BicicletaRepository bicicletaRepository;
    private final ManutencaoRepository manutencaoRepository;

    public MaintenanceService(BicicletaRepository bicicletaRepository,
                              ManutencaoRepository manutencaoRepository) {

        this.bicicletaRepository = bicicletaRepository;
        this.manutencaoRepository = manutencaoRepository;
    }

    // --------------------------------------------------------
    // CASO G — Registar uma operação de manutenção
    // --------------------------------------------------------
    @Transactional
    public Manutencao registarManutencao(Long bicicletaId, String descricao, double custo) {

        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descrição da manutenção não pode estar vazia.");
        }

        if (custo < 0) {
            throw new IllegalArgumentException("O custo da manutenção não pode ser negativo.");
        }

        Bicicleta bicicleta = bicicletaRepository.findById(bicicletaId)
                .orElseThrow(() -> new IllegalArgumentException("Bicicleta não encontrada com id = " + bicicletaId));

        // A bicicleta tem de estar indisponível antes de entrar em manutenção
        if (bicicleta.getEstado() == EstadoBicicleta.EM_USO) {
            throw new IllegalStateException("Não pode colocar em manutenção uma bicicleta EM_USO.");
        }

        // Mudar estado da bicicleta para EM_MANUTENCAO
        bicicleta.setEstado(EstadoBicicleta.EM_MANUTENCAO);

        Manutencao manutencao = new Manutencao(
                LocalDateTime.now(),
                descricao,
                custo,
                bicicleta
        );

        return manutencaoRepository.save(manutencao);
    }
}

