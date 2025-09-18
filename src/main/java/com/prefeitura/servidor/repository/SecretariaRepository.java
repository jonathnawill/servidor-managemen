package com.prefeitura.servidor.repository;

import com.prefeitura.servidor.model.Secretaria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SecretariaRepository extends JpaRepository<Secretaria, Long> {

    @Query("SELECT COUNT(s) > 0 FROM Secretaria s WHERE s.sigla = :sigla AND s.dateEntity.ativo = true")
    boolean existsBySigla(@Param("sigla") String sigla);
    
    @Query("SELECT s FROM Secretaria s WHERE s.dateEntity.ativo = true")
    List<Secretaria> findAll();
    
    @Query("SELECT s FROM Secretaria s WHERE s.id = :id AND s.dateEntity.ativo = true")
    Optional<Secretaria> findById(@Param("id") Long id);
}
