package pt.ul.fc.css.urbanwheels.dto;

import java.time.LocalDateTime;

public class ViagemDTO {

    public Long id;

    public Long bicicletaId;
    public Long utilizadorId;

    public Long estacaoOrigemId;
    public Long estacaoDestinoId; // null enquanto viagem está aberta

    public LocalDateTime inicio;
    public LocalDateTime fim;     // null enquanto viagem está aberta

}
