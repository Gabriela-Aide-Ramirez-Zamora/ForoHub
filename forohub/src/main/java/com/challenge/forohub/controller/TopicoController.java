package com.challenge.forohub.controller;

import com.challenge.forohub.domain.topico.*;
import com.challenge.forohub.dto.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    @GetMapping
    public List<DatosListadoTopico> listar(){

        return repository.findAll()
                .stream()
                .map(DatosListadoTopico::new)
                .toList();
    }

    @PostMapping
    public void crear(@RequestBody DatosRegistroTopico datos){

        Topico topico = new Topico(
                datos.titulo(),
                datos.mensaje(),
                datos.autor());

        repository.save(topico);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){

        repository.deleteById(id);
    }
}