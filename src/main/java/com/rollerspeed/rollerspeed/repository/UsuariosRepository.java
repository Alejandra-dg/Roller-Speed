package com.rollerspeed.rollerspeed.repository;

import com.rollerspeed.rollerspeed.model.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuariosRepository extends JpaRepository<Usuarios, Long> {

    @Query(value = "SELECT COALESCE(MAX(ID), 0) + 1 FROM USUARIOS", nativeQuery = true)
    Long obtenerSiguienteId();

}
