package com.prefeitura.servidor.service;

import com.prefeitura.servidor.model.dto.SecretariaDTO;

import java.util.List;

public interface SecretariaService {
    
    List<SecretariaDTO> findAll();
    
    SecretariaDTO findById(Long id);
    
    SecretariaDTO save(SecretariaDTO secretariaDTO);
    
    SecretariaDTO update(Long id, SecretariaDTO secretariaDTO);
    
    void deleteById(Long id);
    
    boolean existsBySigla(String sigla);
}
