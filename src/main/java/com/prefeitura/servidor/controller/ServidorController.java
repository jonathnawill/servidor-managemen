package com.prefeitura.servidor.controller;

import com.prefeitura.servidor.model.dto.ServidorDTO;
import com.prefeitura.servidor.service.ServidorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/servidores")
@RequiredArgsConstructor
public class ServidorController {
    
    private final ServidorService servidorService;
    
    @GetMapping
    public ResponseEntity<List<ServidorDTO>> findAll() {
        List<ServidorDTO> servidores = servidorService.findAll();
        return ResponseEntity.ok(servidores);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ServidorDTO> findById(@PathVariable Long id) {
        try {
            ServidorDTO servidor = servidorService.findById(id);
            return ResponseEntity.ok(servidor);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/secretaria/{secretariaId}")
    public ResponseEntity<List<ServidorDTO>> findBySecretariaId(@PathVariable Long secretariaId) {
        List<ServidorDTO> servidores = servidorService.findBySecretariaId(secretariaId);
        return ResponseEntity.ok(servidores);
    }
    
    @PostMapping
    public ResponseEntity<?> save(@Valid @RequestBody ServidorDTO servidorDTO) {
        try {
            ServidorDTO savedServidor = servidorService.save(servidorDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedServidor);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody ServidorDTO servidorDTO) {
        try {
            ServidorDTO updatedServidor = servidorService.update(id, servidorDTO);
            return ResponseEntity.ok(updatedServidor);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id) {
        try {
            servidorService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
