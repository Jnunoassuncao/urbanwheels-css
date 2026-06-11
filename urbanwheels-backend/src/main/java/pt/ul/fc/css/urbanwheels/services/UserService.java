package pt.ul.fc.css.urbanwheels.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ul.fc.css.urbanwheels.domain.*;
import pt.ul.fc.css.urbanwheels.repository.UserRepository;
import pt.ul.fc.css.urbanwheels.repository.ViagemRepository;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final ViagemRepository viagemRepository;

    public UserService(UserRepository userRepository, ViagemRepository viagemRepository) {
        this.userRepository = userRepository;
        this.viagemRepository = viagemRepository;
    }

    // --------------------------------------------------------
    // CASO H — Registar novo utilizador
    // --------------------------------------------------------
    @Transactional
    public Utilizador criarCliente(String email, String nome, TipoSubscricao tipo) {

        if (email == null || email.isBlank())
            throw new IllegalArgumentException("O email não pode estar vazio.");

        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("O nome não pode estar vazio.");

        if (userRepository.existsByEmail(email))
            throw new IllegalStateException("Já existe um utilizador com o email: " + email);

        Cliente cliente = new Cliente(email, nome, tipo);
        return userRepository.save(cliente);
    }

    @Transactional
    public Utilizador criarAdministrador(String email, String nome) {

        if (email == null || email.isBlank())
            throw new IllegalArgumentException("O email não pode estar vazio.");

        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("O nome não pode estar vazio.");

        if (userRepository.existsByEmail(email))
            throw new IllegalStateException("Já existe um utilizador com o email: " + email);

        Administrador administrador = new Administrador(email, nome);
        return userRepository.save(administrador);
    }

    // --------------------------------------------------------
    // CASO I — Listar utilizadores
    // --------------------------------------------------------
    @Transactional(readOnly = true)
    public List<Utilizador> listarUtilizadores() {
        return userRepository.findAll();
    }

    // --------------------------------------------------------
    // CASO J — Detalhes do utilizador (inclui viagens)
    // --------------------------------------------------------
    @Transactional(readOnly = true)
    public Utilizador obterUtilizador(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Utilizador não encontrado com id = " + id));
    }

    @Transactional(readOnly = true)
    public List<Viagem> listarViagensDoUtilizador(Long utilizadorId) {

        Utilizador utilizador = userRepository.findById(utilizadorId)
                .orElseThrow(() -> new IllegalArgumentException("Utilizador não encontrado"));

        return viagemRepository.findByUtilizador(utilizador);
    }

    // --------------------------------------------------------
    // LOGIN — procurar utilizador por email
    // --------------------------------------------------------
    @Transactional(readOnly = true)
    public Utilizador obterPorEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Transactional(readOnly = true)
    public Utilizador encontrarPorEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
