package pt.ul.fc.css.urbanwheels.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ul.fc.css.urbanwheels.dto.BicicletaDTO;
import pt.ul.fc.css.urbanwheels.domain.EstadoBicicleta;
import pt.ul.fc.css.urbanwheels.services.BikeService;
import pt.ul.fc.css.urbanwheels.mapper.Mapper;

import java.util.List;

@RestController
@RequestMapping("/api/bicicletas")
public class BikeController {

    private final BikeService bikeService;

    public BikeController(BikeService bikeService) {
        this.bikeService = bikeService;
    }

    // --------------------------------------------------------
    // Caso D — Criar nova bicicleta
    // --------------------------------------------------------
    @PostMapping
    public ResponseEntity<BicicletaDTO> criarBicicleta(
            @RequestParam String modelo,
            @RequestParam Long estacaoId) {

        var bicicleta = bikeService.criarBicicleta(modelo, estacaoId);
        return ResponseEntity.ok(Mapper.toBicicletaDTO(bicicleta));
    }

    // --------------------------------------------------------
    // Caso E — Listar bicicletas (com filtro opcional por estado)
    // --------------------------------------------------------
    @GetMapping
    public ResponseEntity<List<BicicletaDTO>> listarBicicletas(
            @RequestParam(required = false) EstadoBicicleta estado) {

        var bicicletas = bikeService.listarBicicletas(estado);
        return ResponseEntity.ok(Mapper.toBicicletaDTOList(bicicletas));
    }

    // --------------------------------------------------------
    // Caso F — Alterar estado da bicicleta
    // --------------------------------------------------------
    @PutMapping("/{bicicletaId}/estado")
    public ResponseEntity<BicicletaDTO> alterarEstado(
            @PathVariable Long bicicletaId,
            @RequestParam EstadoBicicleta novoEstado) {

        var bicicleta = bikeService.alterarEstado(bicicletaId, novoEstado);
        return ResponseEntity.ok(Mapper.toBicicletaDTO(bicicleta));
    }

    // Extra — obter bicicleta por id
    @GetMapping("/{id}")
    public ResponseEntity<BicicletaDTO> obterPorId(@PathVariable Long id) {
        var bicicleta = bikeService.obterPorId(id)
                .orElse(null);

        if (bicicleta == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(Mapper.toBicicletaDTO(bicicleta));
    }
}


