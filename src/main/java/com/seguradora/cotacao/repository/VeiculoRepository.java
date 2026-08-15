package com.seguradora.cotacao.repository;

import com.seguradora.cotacao.entity.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VeiculoRepository extends JpaRepository<Veiculo, Integer> {

    // Consulta customizada que ignora maiúsculas, minúsculas E acentos!
    @Query(value = "SELECT v.* FROM veiculo v " +
                   "JOIN cliente c ON v.cliente_id = c.id " +
                   "WHERE unaccent(LOWER(c.nome)) LIKE unaccent(LOWER(CONCAT('%', :nome, '%')))", 
           nativeQuery = true)
    List<Veiculo> buscarPorNomeIgnorandoAcento(@Param("nome") String nome);
}