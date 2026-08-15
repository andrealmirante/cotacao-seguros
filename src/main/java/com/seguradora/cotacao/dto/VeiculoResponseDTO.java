package com.seguradora.cotacao.dto;

public record VeiculoResponseDTO(
    Integer id,
    String placa,
    String modelo,
    Integer anoFabricacao,
    String nomeDono
) {
}