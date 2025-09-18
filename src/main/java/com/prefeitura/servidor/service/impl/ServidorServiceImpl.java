package com.prefeitura.servidor.service.impl;

import com.prefeitura.servidor.model.dto.ServidorDTO;
import com.prefeitura.servidor.model.Secretaria;
import com.prefeitura.servidor.model.Servidor;
import com.prefeitura.servidor.repository.SecretariaRepository;
import com.prefeitura.servidor.repository.ServidorRepository;
import com.prefeitura.servidor.service.ServidorService;
import com.prefeitura.servidor.utils.parser.ServidorParser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ServidorServiceImpl implements ServidorService {
    
    private final ServidorRepository servidorRepository;
    private final SecretariaRepository secretariaRepository;
    
    @Override
    @Transactional(readOnly = true)
    public List<ServidorDTO> findAll() {
        List<Servidor> servidores = servidorRepository.findAllWithSecretaria();
        return ServidorParser.toServidorDTOList(servidores);
    }
    
    @Override
    @Transactional(readOnly = true)
    public ServidorDTO findById(Long id) {
        Servidor servidor = servidorRepository.findByIdWithSecretaria(id)
                .orElseThrow(() -> new RuntimeException("Servidor não encontrado com ID: " + id));
        return ServidorParser.toDTO(servidor);
    }
    
    @Override
    public ServidorDTO save(ServidorDTO servidorDTO) {
        if (existsByEmail(servidorDTO.getEmail())) {
            throw new RuntimeException("Já existe um servidor com o email: " + servidorDTO.getEmail());
        }
        
        Secretaria secretaria = secretariaRepository.findById(servidorDTO.getSecretariaId())
                .orElseThrow(() -> new RuntimeException("Secretaria não encontrada com ID: " + servidorDTO.getSecretariaId()));
        
        Servidor servidor = ServidorParser.toEntity(servidorDTO);
        servidor.setSecretaria(secretaria);
        
        servidor = servidorRepository.save(servidor);
        return ServidorParser.toDTO(servidor);
    }
    
    @Override
    public ServidorDTO update(Long id, ServidorDTO servidorDTO) {
        Servidor existingServidor = servidorRepository.findByIdWithSecretaria(id)
                .orElseThrow(() -> new RuntimeException("Servidor não encontrado com ID: " + id));

        if (!existingServidor.getEmail().equals(servidorDTO.getEmail()) && 
            existsByEmail(servidorDTO.getEmail())) {
            throw new RuntimeException("Já existe um servidor com o email: " + servidorDTO.getEmail());
        }
        
        Secretaria secretaria = secretariaRepository.findById(servidorDTO.getSecretariaId())
                .orElseThrow(() -> new RuntimeException("Secretaria não encontrada com ID: " + servidorDTO.getSecretariaId()));
        
        existingServidor.setNome(servidorDTO.getNome());
        existingServidor.setEmail(servidorDTO.getEmail());
        existingServidor.setDataNascimento(servidorDTO.getDataNascimento());
        existingServidor.setSecretaria(secretaria);
        
        Servidor servidor = servidorRepository.save(existingServidor);
        return ServidorParser.toDTO(servidor);
    }
    
    @Override
    public void deleteById(Long id) {
        Servidor servidor = servidorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Servidor não encontrado com ID: " + id));

        servidor.getDateEntity().inativa();
        servidorRepository.save(servidor);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ServidorDTO> findBySecretariaId(Long secretariaId) {
        List<Servidor> servidores = servidorRepository.findBySecretariaId(secretariaId);
        return ServidorParser.toServidorDTOList(servidores);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return servidorRepository.existsByEmail(email);
    }
}
