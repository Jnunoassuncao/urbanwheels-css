package pt.ul.fc.css.urbanwheels.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ul.fc.css.urbanwheels.dto.EstacaoDTO;
import pt.ul.fc.css.urbanwheels.mapper.Mapper;
import pt.ul.fc.css.urbanwheels.services.StationService;

import java.util.List;

@RestController
@RequestMapping("/api/estacoes")
public class StationController {

    private final StationService stationService;

    public StationController(StationService stationService) {
        this.stationService = stationService;
    }

    // --------------------------------------------------------
    // Caso A — Criar estação
    // --------------------------------------------------------
    @PostMapping
    public ResponseEntity<EstacaoDTO> criarEstacao(
            @RequestParam String nome,
            @RequestParam double latitude,
            @RequestParam double longitude,
            @RequestParam int capacidadeMaxima) {

        var estacao = stationService.criarEstacao(nome, latitude, longitude, capacidadeMaxima);
        return ResponseEntity.ok(Mapper.toEstacaoDTO(estacao));
    }

    // --------------------------------------------------------
    // Caso B — Listar todas as estações
    // --------------------------------------------------------
    @GetMapping
    public ResponseEntity<List<EstacaoDTO>> listarEstacoes() {
        var estacoes = stationService.listarEstacoes();
        return ResponseEntity.ok(Mapper.toEstacaoDTOList(estacoes));
    }

    // --------------------------------------------------------
    // Caso C — Obter detalhes da estação
    // --------------------------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<EstacaoDTO> obterEstacao(@PathVariable Long id) {
        var estacao = stationService.obterEstacao(id);
        return ResponseEntity.ok(Mapper.toEstacaoDTO(estacao));
    }
}


