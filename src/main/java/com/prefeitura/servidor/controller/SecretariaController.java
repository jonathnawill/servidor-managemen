package com.prefeitura.servidor.controller;

import com.prefeitura.servidor.model.dto.SecretariaDTO;
import com.prefeitura.servidor.service.SecretariaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/secretarias")
@RequiredArgsConstructor
public class SecretariaController {
    
    private final SecretariaService secretariaService;
    
    @GetMapping
    public ResponseEntity<List<SecretariaDTO>> findAll() {
        List<SecretariaDTO> secretarias = secretariaService.findAll();
        return ResponseEntity.ok(secretarias);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<SecretariaDTO> findById(@PathVariable Long id) {
        try {
            SecretariaDTO secretaria = secretariaService.findById(id);
            return ResponseEntity.ok(secretaria);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping
    public ResponseEntity<?> save(@Valid @RequestBody SecretariaDTO secretariaDTO) {
        try {
            SecretariaDTO savedSecretaria = secretariaService.save(secretariaDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedSecretaria);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody SecretariaDTO secretariaDTO) {
        try {
            SecretariaDTO updatedSecretaria = secretariaService.update(id, secretariaDTO);
            return ResponseEntity.ok(updatedSecretaria);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id) {
        try {
            secretariaService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
