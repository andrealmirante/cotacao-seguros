package com.seguradora.cotacao.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // O @NotBlank garante que a placa não seja nula nem enviada vazia ""
    @NotBlank(message = "A placa do veículo é obrigatória")
    private String placa;

    @NotBlank(message = "O modelo do veículo não pode ficar em branco")
    private String modelo;

    // Usamos @NotNull para números (Integer)
    @NotNull(message = "O ano de fabricação é obrigatório")
    private Integer anoFabricacao;

    // Construtor vazio (obrigatório para o banco de dados)
    public Veiculo() {
    }

    // ==========================================
    //           GETTERS E SETTERS
    // ==========================================

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getAnoFabricacao() {
        return anoFabricacao;
    }

    public void setAnoFabricacao(Integer anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    @jakarta.persistence.ManyToOne
    @jakarta.persistence.JoinColumn(name = "cliente_id")
    
    private Cliente cliente;

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}