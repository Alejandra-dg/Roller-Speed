package com.rollerspeed.rollerspeed.dto;

import java.time.LocalDate;

public class UsuariosDTO {

    private Long id;
    private String nombre;
    private String correo;
    private String contrasena;
    private String telefono;
    private LocalDate fechaNacimiento;
    private String genero;
    private RolesDTO rol;

    public UsuariosDTO() {}
    
    public UsuariosDTO(Long id, String nombre, String correo, String contrasena, String telefono, LocalDate fechaNacimiento,
            String genero, RolesDTO rol) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
        this.rol = rol;
    }

    public RolesDTO getRol() {
        return rol;
    }

    public void setRol(RolesDTO rol) {
        this.rol = rol;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
}
