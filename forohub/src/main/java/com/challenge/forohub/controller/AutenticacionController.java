package com.challenge.forohub.controller;

import com.challenge.forohub.dto.*;
import com.challenge.forohub.domain.usuario.Usuario;
import com.challenge.forohub.infra.security.TokenService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public DatosTokenJWT login(@RequestBody DatosAutenticacionUsuario datos){

        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(
                        datos.login(),
                        datos.clave());

        Authentication usuarioAutenticado =
                authenticationManager.authenticate(authToken);

        Usuario usuario = (Usuario) usuarioAutenticado.getPrincipal();

        String token = tokenService.generarToken(usuario.getLogin());

        return new DatosTokenJWT(token);
    }
}