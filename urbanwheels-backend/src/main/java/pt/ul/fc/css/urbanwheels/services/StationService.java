package pt.ul.fc.css.urbanwheels.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ul.fc.css.urbanwheels.domain.Estacao;
import pt.ul.fc.css.urbanwheels.repository.EstacaoRepository;

import java.util.List;

@Service
public class StationService {

    private final EstacaoRepository estacaoRepository;

    public StationService(EstacaoRepository estacaoRepository) {
        this.estacaoRepository = estacaoRepository;
    }

    // Caso A: Criar nova estação
    @Transactional
    public Estacao criarEstacao(String nome, double latitude, double longitude, int capacidadeMaxima) {

        if (capacidadeMaxima <= 0) {
            throw new IllegalArgumentException("A capacidade máxima deve ser maior que 0.");
        }

        Estacao estacao = new Estacao(nome, latitude, longitude, capacidadeMaxima);
        return estacaoRepository.save(estacao);
    }

    // Caso B: Listar todas as estações
    @Transactional(readOnly = true)
    public List<Estacao> listarEstacoes() {
        return estacaoRepository.findAll();
    }

    // Caso C: Obter detalhes de uma estação (inclui bicicletas)
    @Transactional(readOnly = true)
    public Estacao obterEstacao(Long id) {
        return estacaoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Estação não encontrada"));
    }
}

