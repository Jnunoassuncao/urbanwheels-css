package pt.ul.fc.css.urbanwheels.mapper;

import java.util.ArrayList;
import java.util.List;

import pt.ul.fc.css.urbanwheels.domain.*;
import pt.ul.fc.css.urbanwheels.dto.*;

public class Mapper {

    // -----------------------------------------------------
    // ESTACAO
    // -----------------------------------------------------
    public static EstacaoDTO toEstacaoDTO(Estacao estacao) {
        if (estacao == null) return null;

        EstacaoDTO dto = new EstacaoDTO();
        dto.id = estacao.getId();
        dto.nome = estacao.getNome();
        dto.latitude = estacao.getLatitude();
        dto.longitude = estacao.getLongitude();
        dto.capacidadeMaxima = estacao.getCapacidadeMaxima();
        dto.bicicletasAtuais = estacao.getBicicletas().size();

        return dto;
    }

    public static List<EstacaoDTO> toEstacaoDTOList(List<Estacao> estacoes) {
        List<EstacaoDTO> list = new ArrayList<>();
        if (estacoes != null) {
            for (Estacao e : estacoes) {
                list.add(toEstacaoDTO(e));
            }
        }
        return list;
    }


    // -----------------------------------------------------
    // BICICLETA
    // -----------------------------------------------------
    public static BicicletaDTO toBicicletaDTO(Bicicleta bicicleta) {
        if (bicicleta == null) return null;

        BicicletaDTO dto = new BicicletaDTO();
        dto.id = bicicleta.getId();
        dto.modelo = bicicleta.getModelo();
        dto.estado = bicicleta.getEstado();
        dto.estacaoAtualId = (bicicleta.getEstacaoAtual() != null)
                ? bicicleta.getEstacaoAtual().getId()
                : null;

        return dto;
    }

    public static List<BicicletaDTO> toBicicletaDTOList(List<Bicicleta> bicicletas) {
        List<BicicletaDTO> list = new ArrayList<>();
        if (bicicletas != null) {
            for (Bicicleta b : bicicletas) {
                list.add(toBicicletaDTO(b));
            }
        }
        return list;
    }


    // -----------------------------------------------------
    // UTILIZADOR
    // -----------------------------------------------------
    public static UtilizadorDTO toUtilizadorDTO(Utilizador u) {
        if (u == null) return null;

        UtilizadorDTO dto = new UtilizadorDTO();
        dto.id = u.getId();
        dto.email = u.getEmail();
        dto.nome = u.getNome();

        if (u instanceof Administrador) dto.tipo = "ADMINISTRADOR";
        else dto.tipo = "CLIENTE";

        return dto;
    }

    public static List<UtilizadorDTO> toUtilizadorDTOList(List<Utilizador> users) {
        List<UtilizadorDTO> list = new ArrayList<>();
        if (users != null) {
            for (Utilizador u : users) {
                list.add(toUtilizadorDTO(u));
            }
        }
        return list;
    }


    // -----------------------------------------------------
    // VIAGEM
    // -----------------------------------------------------
    public static ViagemDTO toViagemDTO(Viagem v) {
        if (v == null) return null;

        ViagemDTO dto = new ViagemDTO();
        dto.id = v.getId();
        dto.bicicletaId = v.getBicicleta().getId();
        dto.utilizadorId = v.getUtilizador().getId();
        dto.estacaoOrigemId = v.getEstacaoOrigem().getId();

        dto.estacaoDestinoId = (v.getEstacaoDestino() != null)
                ? v.getEstacaoDestino().getId()
                : null;

        dto.inicio = v.getInicio();
        dto.fim = v.getFim();

        return dto;
    }

    public static List<ViagemDTO> toViagemDTOList(List<Viagem> viagens) {
        List<ViagemDTO> list = new ArrayList<>();
        if (viagens != null) {
            for (Viagem v : viagens) {
                list.add(toViagemDTO(v));
            }
        }
        return list;
    }


    // -----------------------------------------------------
    // MANUTENCAO
    // -----------------------------------------------------
    public static ManutencaoDTO toManutencaoDTO(Manutencao m) {
        if (m == null) return null;

        ManutencaoDTO dto = new ManutencaoDTO();
        dto.id = m.getId();
        dto.bicicletaId = m.getBicicleta().getId();
        dto.data = m.getData();
        dto.descricao = m.getDescricao();
        dto.custo = m.getCusto();

        return dto;
    }

    public static List<ManutencaoDTO> toManutencaoDTOList(List<Manutencao> manuts) {
        List<ManutencaoDTO> list = new ArrayList<>();
        if (manuts != null) {
            for (Manutencao m : manuts) {
                list.add(toManutencaoDTO(m));
            }
        }
        return list;
    }
}
