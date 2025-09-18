package com.prefeitura.servidor.utils.parser;

import com.prefeitura.servidor.model.dto.SecretariaDTO;
import com.prefeitura.servidor.model.Secretaria;

import java.util.List;
import java.util.stream.Collectors;

public class SecretariaParser {

    public static SecretariaDTO toDTO(Secretaria secretaria) {
        if (secretaria == null) {
            return null;
        }

        SecretariaDTO dto = new SecretariaDTO();
        dto.setId(secretaria.getId());
        dto.setNome(secretaria.getNome());
        dto.setSigla(secretaria.getSigla());

        if (secretaria.getDateEntity() != null) {
            dto.setCadastro(secretaria.getDateEntity().getCadastro());
            dto.setAtualizacao(secretaria.getDateEntity().getAtualizacao());
            dto.setAtivo(secretaria.getDateEntity().isAtivo());
        }

        if (secretaria.getServidores() != null) {
            dto.setServidores(secretaria.getServidores().stream()
                    .map(ServidorParser::toDTO)
                    .collect(Collectors.toList()));
        }

        return dto;
    }

    public static Secretaria toEntity(SecretariaDTO dto) {
        if (dto == null) {
            return null;
        }

        Secretaria secretaria = new Secretaria();
        secretaria.setId(dto.getId());
        secretaria.setNome(dto.getNome());
        secretaria.setSigla(dto.getSigla());

        return secretaria;
    }

    public static List<SecretariaDTO> toSecretariaDTOList(List<Secretaria> secretarias) {
        if (secretarias == null) {
            return null;
        }

        return secretarias.stream()
                .map(SecretariaParser::toDTO)
                .collect(Collectors.toList());
    }

}
