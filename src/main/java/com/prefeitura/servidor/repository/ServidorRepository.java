package com.prefeitura.servidor.repository;

import com.prefeitura.servidor.model.Servidor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServidorRepository extends JpaRepository<Servidor, Long> {
    
    
    @Query("SELECT s FROM Servidor s JOIN FETCH s.secretaria WHERE s.id = :id AND s.dateEntity.ativo = true")
    Optional<Servidor> findByIdWithSecretaria(@Param("id") Long id);
    
    @Query("SELECT s FROM Servidor s JOIN FETCH s.secretaria WHERE s.dateEntity.ativo = true")
    List<Servidor> findAllWithSecretaria();
    
    @Query("SELECT s FROM Servidor s WHERE s.secretaria.id = :secretariaId AND s.dateEntity.ativo = true")
    List<Servidor> findBySecretariaId(@Param("secretariaId") Long secretariaId);
    
    @Query("SELECT COUNT(s) > 0 FROM Servidor s WHERE s.email = :email AND s.dateEntity.ativo = true")
    boolean existsByEmail(@Param("email") String email);
}
