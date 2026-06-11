package pt.ul.fc.css.urbanwheels.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ul.fc.css.urbanwheels.domain.Bicicleta;
import pt.ul.fc.css.urbanwheels.domain.Estacao;
import pt.ul.fc.css.urbanwheels.domain.EstadoBicicleta;
import pt.ul.fc.css.urbanwheels.repository.BicicletaRepository;
import pt.ul.fc.css.urbanwheels.repository.EstacaoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class BikeService {

    private final BicicletaRepository bicicletaRepository;
    private final EstacaoRepository estacaoRepository;

    public BikeService(BicicletaRepository bicicletaRepository,
                       EstacaoRepository estacaoRepository) {
        this.bicicletaRepository = bicicletaRepository;
        this.estacaoRepository = estacaoRepository;
    }

    // --------------------------------------------------------
    // CASO D — Criar bicicleta numa estação
    // --------------------------------------------------------
    @Transactional
    public Bicicleta criarBicicleta(String modelo, Long estacaoId) {

        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("O modelo da bicicleta não pode estar vazio.");
        }

        Estacao estacao = estacaoRepository.findById(estacaoId)
                .orElseThrow(() -> new IllegalArgumentException("Estação não encontrada com id = " + estacaoId));

        if (!estacao.temCapacidadeDisponivel()) {
            throw new IllegalStateException("A estação " + estacao.getNome() + " não tem capacidade disponível.");
        }

        Bicicleta bicicleta = new Bicicleta(modelo, EstadoBicicleta.DISPONIVEL, estacao);
        estacao.adicionarBicicleta(bicicleta); // mantém a relação bidirecional consistente

        return bicicletaRepository.save(bicicleta);
    }

    // --------------------------------------------------------
    // CASO E — Listar bicicletas (com ou sem filtro por estado)
    // --------------------------------------------------------
    @Transactional(readOnly = true)
    public List<Bicicleta> listarBicicletas(EstadoBicicleta estado) {
        if (estado != null) {
            return bicicletaRepository.findByEstado(estado);
        }
        return bicicletaRepository.findAll();
    }

    // --------------------------------------------------------
    // CASO F — Alterar o estado de uma bicicleta
    // --------------------------------------------------------
    @Transactional
    public Bicicleta alterarEstado(Long bicicletaId, EstadoBicicleta novoEstado) {

        Bicicleta bicicleta = bicicletaRepository.findById(bicicletaId)
                .orElseThrow(() -> new IllegalArgumentException("Bicicleta não encontrada com id = " + bicicletaId));

        EstadoBicicleta estadoAtual = bicicleta.getEstado();

        // Validações de transição de estados
        if (estadoAtual == EstadoBicicleta.EM_USO && novoEstado == EstadoBicicleta.DISPONIVEL) {
            throw new IllegalStateException("Uma bicicleta EM_USO só pode voltar a DISPONIVEL depois de ser devolvida (caso L).");
        }

        if (estadoAtual == EstadoBicicleta.DISPONIVEL && novoEstado == EstadoBicicleta.EM_USO) {
            throw new IllegalStateException("Não pode colocar uma bicicleta como EM_USO sem iniciar uma viagem (caso K).");
        }

        // Se bicicleta deixar de estar disponível, remover da estação
        if (estadoAtual == EstadoBicicleta.DISPONIVEL && novoEstado != EstadoBicicleta.DISPONIVEL) {
            if (bicicleta.getEstacaoAtual() != null) {
                bicicleta.getEstacaoAtual().removerBicicleta(bicicleta);
            }
        }

        bicicleta.setEstado(novoEstado);
        return bicicletaRepository.save(bicicleta);
    }

    // --------------------------------------------------------
    // Útil para TripService — obter bicicleta obrigatoriamente
    // --------------------------------------------------------
    @Transactional(readOnly = true)
    public Bicicleta obterObrigatoria(Long id) {
        return bicicletaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Bicicleta não encontrada com id = " + id));
    }

    // --------------------------------------------------------
    // Get clássico (opcional)
    // --------------------------------------------------------
    @Transactional(readOnly = true)
    public Optional<Bicicleta> obterPorId(Long id) {
        return bicicletaRepository.findById(id);
    }
}

