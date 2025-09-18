package com.prefeitura.servidor.utils.parser;

import com.prefeitura.servidor.model.dto.ServidorDTO;
import com.prefeitura.servidor.model.Servidor;

import java.util.List;
import java.util.stream.Collectors;

public class ServidorParser {

    public static Servidor toEntity(ServidorDTO dto) {
        if (dto == null) {
            return null;
        }

        Servidor servidor = new Servidor();
        servidor.setId(dto.getId());
        servidor.setNome(dto.getNome());
        servidor.setEmail(dto.getEmail());
        servidor.setDataNascimento(dto.getDataNascimento());

        return servidor;
    }

    public static ServidorDTO toDTO(Servidor servidor) {
        if (servidor == null) {
            return null;
        }

        ServidorDTO dto = new ServidorDTO();
        dto.setId(servidor.getId());
        dto.setNome(servidor.getNome());
        dto.setEmail(servidor.getEmail());
        dto.setDataNascimento(servidor.getDataNascimento());

        if (servidor.getDateEntity() != null) {
            dto.setCadastro(servidor.getDateEntity().getCadastro());
            dto.setAtualizacao(servidor.getDateEntity().getAtualizacao());
            dto.setAtivo(servidor.getDateEntity().isAtivo());
        }

        if (servidor.getSecretaria() != null) {
            dto.setSecretariaId(servidor.getSecretaria().getId());
            dto.setSecretariaNome(servidor.getSecretaria().getNome());
            dto.setSecretariaSigla(servidor.getSecretaria().getSigla());
        }

        return dto;
    }


    public static List<ServidorDTO> toServidorDTOList(List<Servidor> servidores) {
        if (servidores == null) {
            return null;
        }

        return servidores.stream()
                .map(ServidorParser::toDTO)
                .collect(Collectors.toList());
    }


}
