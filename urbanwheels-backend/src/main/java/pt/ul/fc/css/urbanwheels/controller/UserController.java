package pt.ul.fc.css.urbanwheels.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ul.fc.css.urbanwheels.dto.UtilizadorDTO;
import pt.ul.fc.css.urbanwheels.dto.ViagemDTO;
import pt.ul.fc.css.urbanwheels.domain.TipoSubscricao;
import pt.ul.fc.css.urbanwheels.mapper.Mapper;
import pt.ul.fc.css.urbanwheels.services.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/utilizadores")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // --------------------------------------------------------
    // Criar Cliente
    // --------------------------------------------------------
    @PostMapping("/cliente")
    public ResponseEntity<UtilizadorDTO> criarCliente(
            @RequestParam String email,
            @RequestParam String nome,
            @RequestParam TipoSubscricao tipoSubscricao) {

        var cliente = userService.criarCliente(email, nome, tipoSubscricao);
        return ResponseEntity.ok(Mapper.toUtilizadorDTO(cliente));
    }

    // Criar Administrador
    @PostMapping("/admin/novo")
    public ResponseEntity<UtilizadorDTO> criarAdministrador(
        @RequestParam String email,
        @RequestParam String nome) {

        var admin = userService.criarAdministrador(email, nome);
        return ResponseEntity.ok(Mapper.toUtilizadorDTO(admin));
    }


    // Listar utilizadores
    @GetMapping
    public ResponseEntity<List<UtilizadorDTO>> listarUtilizadores() {
        var users = userService.listarUtilizadores();
        return ResponseEntity.ok(Mapper.toUtilizadorDTOList(users));
    }

    // Obter utilizador por ID
    @GetMapping("/{id}")
    public ResponseEntity<UtilizadorDTO> obterUtilizador(@PathVariable Long id) {
        var utilizador = userService.obterUtilizador(id);
        return ResponseEntity.ok(Mapper.toUtilizadorDTO(utilizador));
    }

    // Listar viagens do utilizador
    @GetMapping("/{id}/viagens")
    public ResponseEntity<List<ViagemDTO>> listarViagens(@PathVariable Long id) {
        var viagens = userService.listarViagensDoUtilizador(id);
        return ResponseEntity.ok(Mapper.toViagemDTOList(viagens));
    }

    // --------------------------------------------------------
    // LOGIN — Obter utilizador pelo email
    // --------------------------------------------------------
    @GetMapping("/email/{email}")
    public ResponseEntity<UtilizadorDTO> obterPorEmail(@PathVariable String email) {

        var utilizador = userService.obterPorEmail(email);

        if (utilizador == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(Mapper.toUtilizadorDTO(utilizador));
    }
}
