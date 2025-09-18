package com.prefeitura.servidor.model.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServidorDTO {
    
    private Long id;
    private String nome;
    private String email;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "America/Sao_Paulo")
    private LocalDate dataNascimento;
    private Long secretariaId;
    private String secretariaNome;
    private String secretariaSigla;
    private LocalDateTime cadastro;
    private LocalDateTime atualizacao;
    private boolean ativo;
}
