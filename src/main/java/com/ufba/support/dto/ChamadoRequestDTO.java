package com.ufba.support.dto;

import com.ufba.support.model.Prioridade;
import com.ufba.support.model.Status;

public record ChamadoRequestDTO(
        String titulo,
        String solicitante,
        String setor,
        Prioridade prioridade,
        Status status
) {
}
