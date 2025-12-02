package com.cineforo.foro.repository;

import com.cineforo.foro.model.ForoTema;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ForoRepository extends JpaRepository<ForoTema, UUID> {
    List<ForoTema> findByUserId(UUID userId);
    List<ForoTema> findByCategoria(String categoria);
}