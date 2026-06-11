package pt.ul.fc.css.urbanwheels.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import pt.ul.fc.css.urbanwheels.repository.EstacaoRepository;
import pt.ul.fc.css.urbanwheels.repository.BicicletaRepository;

@Controller
public class WebController {

    private final EstacaoRepository estacaoRepository;
    private final BicicletaRepository bicicletaRepository;

    public WebController(EstacaoRepository estacaoRepository,
                         BicicletaRepository bicicletaRepository) {
        this.estacaoRepository = estacaoRepository;
        this.bicicletaRepository = bicicletaRepository;
    }

    @GetMapping("/web/estacoes")
    public String listarEstacoes(Model model) {
        model.addAttribute("estacoes", estacaoRepository.findAll());
        return "estacoes";
    }

    @GetMapping("/web/bicicletas")
    public String listarBicicletas(Model model) {
        model.addAttribute("bicicletas", bicicletaRepository.findAll());
        return "bicicletas";
    }
}
