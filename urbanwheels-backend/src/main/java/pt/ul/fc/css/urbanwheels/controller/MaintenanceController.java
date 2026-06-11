package pt.ul.fc.css.urbanwheels.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ul.fc.css.urbanwheels.dto.ManutencaoDTO;
import pt.ul.fc.css.urbanwheels.mapper.Mapper;
import pt.ul.fc.css.urbanwheels.services.MaintenanceService;

@RestController
@RequestMapping("/api/manutencoes")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    public MaintenanceController(MaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    // --------------------------------------------------------
    // Caso G — Registar uma manutenção
    // --------------------------------------------------------
    @PostMapping
    public ResponseEntity<ManutencaoDTO> registarManutencao(
            @RequestParam Long bicicletaId,
            @RequestParam String descricao,
            @RequestParam double custo) {

        var manutencao = maintenanceService.registarManutencao(bicicletaId, descricao, custo);

        return ResponseEntity.ok(Mapper.toManutencaoDTO(manutencao));
    }
}

