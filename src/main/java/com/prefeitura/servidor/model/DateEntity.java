package com.prefeitura.servidor.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DateEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Column(name = "CADASTRO", updatable = false, nullable = false)
    private LocalDateTime cadastro;

    @Column(name = "ATUALIZACAO", nullable = false)
    private LocalDateTime atualizacao;

    @Column(name = "ATIVO")
    private boolean ativo;

    public DateEntity(boolean ativo) {
        super();
        this.ativo = ativo;
    }

    public void inativa() {
        this.ativo = false;
    }

    public Boolean isAtivo() {
        return ativo;
    }
}
