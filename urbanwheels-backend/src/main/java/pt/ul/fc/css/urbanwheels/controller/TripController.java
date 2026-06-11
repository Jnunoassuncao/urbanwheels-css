package pt.ul.fc.css.urbanwheels.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ul.fc.css.urbanwheels.dto.ViagemDTO;
import pt.ul.fc.css.urbanwheels.mapper.Mapper;
import pt.ul.fc.css.urbanwheels.services.TripService;

@RestController
@RequestMapping("/api/viagens")
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    // --------------------------------------------------------
    // Caso K — Levantar bicicleta
    // --------------------------------------------------------
    @PostMapping("/levantar")
    public ResponseEntity<ViagemDTO> levantarBicicleta(
            @RequestParam Long utilizadorId,
            @RequestParam Long estacaoId,
            @RequestParam Long bicicletaId) {

        var viagem = tripService.levantarBicicleta(utilizadorId, estacaoId, bicicletaId);
        return ResponseEntity.ok(Mapper.toViagemDTO(viagem));
    }

    // --------------------------------------------------------
    // Caso L — Entregar bicicleta
    // --------------------------------------------------------
    @PostMapping("/{viagemId}/entregar")
    public ResponseEntity<ViagemDTO> entregarBicicleta(
            @PathVariable Long viagemId,
            @RequestParam Long estacaoDestinoId) {

        var viagem = tripService.entregarBicicleta(viagemId, estacaoDestinoId);
        return ResponseEntity.ok(Mapper.toViagemDTO(viagem));
    }
}
