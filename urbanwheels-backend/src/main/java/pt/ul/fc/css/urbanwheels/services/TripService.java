package pt.ul.fc.css.urbanwheels.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ul.fc.css.urbanwheels.domain.*;
import pt.ul.fc.css.urbanwheels.repository.ViagemRepository;

import java.time.LocalDateTime;

@Service
public class TripService {

    private final BikeService bikeService;
    private final UserService userService;
    private final StationService stationService;
    private final ViagemRepository viagemRepository;

    public TripService(BikeService bikeService,
                       UserService userService,
                       StationService stationService,
                       ViagemRepository viagemRepository) {

        this.bikeService = bikeService;
        this.userService = userService;
        this.stationService = stationService;
        this.viagemRepository = viagemRepository;
    }

    // --------------------------------------------------------
    // CASO K — Levantar bicicleta
    // --------------------------------------------------------
    @Transactional
    public Viagem levantarBicicleta(Long utilizadorId, Long estacaoId, Long bicicletaId) {

        Utilizador utilizador = userService.obterUtilizador(utilizadorId);
        Estacao estacao = stationService.obterEstacao(estacaoId);
        Bicicleta bicicleta = bikeService.obterObrigatoria(bicicletaId);

        // Validar que a bicicleta está na estação
        if (bicicleta.getEstacaoAtual() == null ||
            !bicicleta.getEstacaoAtual().getId().equals(estacaoId)) {

            throw new IllegalStateException("A bicicleta não se encontra na estação indicada.");
        }

        // Bicicleta tem de estar disponível
        if (!bicicleta.isDisponivel()) {
            throw new IllegalStateException("A bicicleta não está disponível para levantamento.");
        }

        // Remover bicicleta da estação
        estacao.removerBicicleta(bicicleta);
        bicicleta.setEstacaoAtual(null);
        bicicleta.setEstado(EstadoBicicleta.EM_USO);

        // Criar nova viagem
        Viagem viagem = new Viagem(
                bicicleta,
                utilizador,
                estacao,
                LocalDateTime.now()
        );

        return viagemRepository.save(viagem);
    }

    // --------------------------------------------------------
    // CASO L — Entregar bicicleta
    // --------------------------------------------------------
    @Transactional
    public Viagem entregarBicicleta(Long viagemId, Long estacaoDestinoId) {

        Viagem viagem = viagemRepository.findById(viagemId)
                .orElseThrow(() -> new IllegalArgumentException("Viagem não encontrada."));

        Estacao destino = stationService.obterEstacao(estacaoDestinoId);
        Bicicleta bicicleta = viagem.getBicicleta();

        if (viagem.getFim() != null) {
            throw new IllegalStateException("A viagem já foi concluída.");
        }

        // Estação tem de ter espaço
        if (!destino.temCapacidadeDisponivel()) {
            throw new IllegalStateException("A estação de destino não tem capacidade disponível.");
        }

        // Finalizar viagem
        viagem.setFim(LocalDateTime.now());
        viagem.setEstacaoDestino(destino);

        // Bicicleta volta a ficar disponível
        bicicleta.setEstado(EstadoBicicleta.DISPONIVEL);
        bicicleta.setEstacaoAtual(destino);

        // Atualizar relação bidirecional
        destino.adicionarBicicleta(bicicleta);

        return viagemRepository.save(viagem);
    }
}
