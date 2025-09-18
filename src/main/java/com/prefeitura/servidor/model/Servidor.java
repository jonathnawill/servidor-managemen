package com.prefeitura.servidor.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.prefeitura.servidor.model.listener.EntityCreateUpdateListener;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.Period;

@Entity
@Table(name = "servidores")
@EntityListeners(EntityCreateUpdateListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Servidor implements DateInterface {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, max = 100, message = "Nome deve ter entre 2 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;
    
    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Email deve ter um formato válido")
    @Column(nullable = false, length = 100, unique = true)
    private String email;
    
    @NotNull(message = "Data de nascimento é obrigatória")
    @Past(message = "Data de nascimento deve ser no passado")
    @Column(nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "America/Sao_Paulo")
    private LocalDate dataNascimento;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "secretaria_id", nullable = false)
    @NotNull(message = "Secretaria é obrigatória")
    private Secretaria secretaria;
    
    @AssertTrue(message = "Idade deve estar entre 18 e 75 anos")
    public boolean isValidAge() {
        if (dataNascimento == null) {
            return false;
        }
        int age = Period.between(dataNascimento, LocalDate.now()).getYears();
        return age >= 18 && age <= 75;
    }
    
    @Embedded
    private DateEntity dateEntity;
}