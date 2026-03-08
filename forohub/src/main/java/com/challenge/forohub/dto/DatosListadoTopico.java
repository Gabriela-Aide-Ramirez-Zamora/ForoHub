package com.challenge.forohub.dto;

import com.challenge.forohub.domain.topico.Topico;

public record DatosListadoTopico(
        Long id,
        String titulo,
        String mensaje,
        String autor
) {
    public DatosListadoTopico(Topico t){
        this(t.getId(), t.getTitulo(), t.getMensaje(), t.getAutor());
    }
}