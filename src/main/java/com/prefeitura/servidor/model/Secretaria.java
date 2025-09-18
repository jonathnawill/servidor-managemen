package com.prefeitura.servidor.model;

import com.prefeitura.servidor.model.listener.EntityCreateUpdateListener;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "secretarias")
@EntityListeners(EntityCreateUpdateListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Secretaria implements DateInterface {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 100)
    private String nome;
    
    @Column(nullable = false, length = 10, unique = true)
    private String sigla;
    
    @OneToMany(mappedBy = "secretaria", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Servidor> servidores;
    
    @Embedded
    private DateEntity dateEntity;
}