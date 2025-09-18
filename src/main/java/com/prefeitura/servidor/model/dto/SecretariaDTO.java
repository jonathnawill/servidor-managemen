package com.prefeitura.servidor.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SecretariaDTO {
    
    private Long id;
    private String nome;
    private String sigla;
    private List<ServidorDTO> servidores;
    private LocalDateTime cadastro;
    private LocalDateTime atualizacao;
    private boolean ativo;
}
