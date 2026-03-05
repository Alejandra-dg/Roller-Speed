package com.rollerspeed.rollerspeed.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rollerspeed.rollerspeed.dto.UsuariosDTO;
import com.rollerspeed.rollerspeed.model.Roles;
import com.rollerspeed.rollerspeed.model.Usuarios;
import com.rollerspeed.rollerspeed.repository.UsuariosRepository;

@Service
public class UsuariosService {

    @Autowired
    private UsuariosRepository usuariosRepository;

    @Autowired
    private ModelMapper modelMapper;

    public List<UsuariosDTO> listarUsuarios() {
        return usuariosRepository.findAll()
            .stream()
            .map(usuario -> modelMapper.map(usuario, UsuariosDTO.class))
            .collect(Collectors.toList());
    }

    public String registroUsuarios(UsuariosDTO usuariosDTO) {
        
        Usuarios usuario = new Usuarios();
        Long id = usuariosRepository.obtenerSiguienteId();
        usuario.setId(id);
        usuario.setNombre(usuariosDTO.getNombre());
        usuario.setCorreo(usuariosDTO.getCorreo());
        usuario.setContrasena(usuariosDTO.getContrasena());
        usuario.setTelefono(usuariosDTO.getTelefono());
        usuario.setFechaNacimiento(usuariosDTO.getFechaNacimiento());
        usuario.setGenero(usuariosDTO.getGenero());
        usuario.setActivo(true);
        usuario.setFechaRegistro(LocalDate.now());

        Roles rol = new Roles();
        rol.setId(usuariosDTO.getRol().getId());

        usuario.setRol(rol);

        usuariosRepository.save(usuario);
        return "Registro de usuarios";
    }

}
