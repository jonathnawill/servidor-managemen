package com.prefeitura.servidor.service;

import com.prefeitura.servidor.model.dto.ServidorDTO;

import java.util.List;

public interface ServidorService {
    
    List<ServidorDTO> findAll();
    
    ServidorDTO findById(Long id);
    
    ServidorDTO save(ServidorDTO servidorDTO);
    
    ServidorDTO update(Long id, ServidorDTO servidorDTO);
    
    void deleteById(Long id);
    
    List<ServidorDTO> findBySecretariaId(Long secretariaId);
    
    boolean existsByEmail(String email);
}
