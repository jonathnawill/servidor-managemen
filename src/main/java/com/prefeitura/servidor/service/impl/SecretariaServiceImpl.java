package com.prefeitura.servidor.service.impl;

import com.prefeitura.servidor.model.dto.SecretariaDTO;
import com.prefeitura.servidor.model.Secretaria;
import com.prefeitura.servidor.repository.SecretariaRepository;
import com.prefeitura.servidor.service.SecretariaService;
import com.prefeitura.servidor.utils.parser.SecretariaParser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SecretariaServiceImpl implements SecretariaService {
    
    private final SecretariaRepository secretariaRepository;
    
    @Override
    @Transactional(readOnly = true)
    public List<SecretariaDTO> findAll() {
        List<Secretaria> secretarias = secretariaRepository.findAll();
        return SecretariaParser.toSecretariaDTOList(secretarias);
    }
    
    @Override
    @Transactional(readOnly = true)
    public SecretariaDTO findById(Long id) {
        Secretaria secretaria = secretariaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Secretaria não encontrada com ID: " + id));
        return SecretariaParser.toDTO(secretaria);
    }
    
    @Override
    public SecretariaDTO save(SecretariaDTO secretariaDTO) {
        if (existsBySigla(secretariaDTO.getSigla())) {
            throw new RuntimeException("Já existe uma secretaria com a sigla: " + secretariaDTO.getSigla());
        }
        
        Secretaria secretaria = SecretariaParser.toEntity(secretariaDTO);
        secretaria = secretariaRepository.save(secretaria);
        return SecretariaParser.toDTO(secretaria);
    }
    
    @Override
    public SecretariaDTO update(Long id, SecretariaDTO secretariaDTO) {
        Secretaria existingSecretaria = secretariaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Secretaria não encontrada com ID: " + id));

        if (!existingSecretaria.getSigla().equals(secretariaDTO.getSigla()) && 
            existsBySigla(secretariaDTO.getSigla())) {
            throw new RuntimeException("Já existe uma secretaria com a sigla: " + secretariaDTO.getSigla());
        }
        
        existingSecretaria.setNome(secretariaDTO.getNome());
        existingSecretaria.setSigla(secretariaDTO.getSigla());
        
        Secretaria secretaria = secretariaRepository.save(existingSecretaria);
        return SecretariaParser.toDTO(secretaria);
    }
    
    @Override
    public void deleteById(Long id) {
        Secretaria secretaria = secretariaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Secretaria não encontrada com ID: " + id));

        secretaria.getDateEntity().inativa();
        secretariaRepository.save(secretaria);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean existsBySigla(String sigla) {
        return secretariaRepository.existsBySigla(sigla);
    }
}
