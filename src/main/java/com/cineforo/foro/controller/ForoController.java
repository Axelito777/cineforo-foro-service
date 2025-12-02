package com.cineforo.foro.controller;

import com.cineforo.foro.model.ForoTema;
import com.cineforo.foro.service.ForoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/foros")
@CrossOrigin(origins = "*")
public class ForoController {

    @Autowired
    private ForoService foroService;

    @GetMapping
    public ResponseEntity<List<ForoTema>> getAllForos() {
        return ResponseEntity.ok(foroService.getAllForos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ForoTema> getForoById(@PathVariable UUID id) {
        return ResponseEntity.ok(foroService.getForoById(id));
    }

    @PostMapping
    public ResponseEntity<ForoTema> createForo(@RequestBody ForoTema foro) {
        return ResponseEntity.ok(foroService.createForo(foro));
    }

    @PutMapping("/{id}/like")
    public ResponseEntity<ForoTema> toggleLike(@PathVariable UUID id) {
        return ResponseEntity.ok(foroService.toggleLike(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteForo(@PathVariable UUID id) {
        foroService.deleteForo(id);
        return ResponseEntity.noContent().build();
    }
}