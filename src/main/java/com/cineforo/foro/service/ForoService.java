package com.cineforo.foro.service;

import com.cineforo.foro.model.ForoTema;
import com.cineforo.foro.repository.ForoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ForoService {

    @Autowired
    private ForoRepository foroRepository;

    public List<ForoTema> getAllForos() {
        return foroRepository.findAll();
    }

    public ForoTema createForo(ForoTema foro) {
        foro.setCreatedAt(OffsetDateTime.now());
        if (foro.getLikes() == null) foro.setLikes(0);
        if (foro.getNumComentarios() == null) foro.setNumComentarios(0);
        if (foro.getCategoria() == null) foro.setCategoria("General");
        return foroRepository.save(foro);
    }

    public ForoTema toggleLike(UUID id) {
        ForoTema foro = foroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Foro no encontrado"));

        foro.setLikes(foro.getLikes() + 1);
        return foroRepository.save(foro);
    }

    public void deleteForo(UUID id) {
        foroRepository.deleteById(id);
    }

    public ForoTema getForoById(UUID id) {
        return foroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Foro no encontrado"));
    }
}