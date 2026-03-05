package com.rollerspeed.rollerspeed.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rollerspeed.rollerspeed.dto.UsuariosDTO;
import com.rollerspeed.rollerspeed.model.Usuarios;
import com.rollerspeed.rollerspeed.service.UsuariosService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    private UsuariosService usuariosService;

    @PostMapping(value = "/registroUsuarios")
    public String registroUsuarios(@RequestBody UsuariosDTO usuariosDTO) {
        return usuariosService.registroUsuarios(usuariosDTO);
    }

    @GetMapping("/listarUsuarios")
    public List<UsuariosDTO> listarUsuarios() {
        return usuariosService.listarUsuarios();
    }
    
}
