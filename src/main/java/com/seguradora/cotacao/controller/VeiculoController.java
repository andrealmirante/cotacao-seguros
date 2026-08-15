package com.seguradora.cotacao.controller;

import com.seguradora.cotacao.entity.Veiculo;
import com.seguradora.cotacao.service.VeiculoService;
import com.seguradora.cotacao.dto.VeiculoResponseDTO;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    private final VeiculoService veiculoService;

    public VeiculoController(VeiculoService veiculoService) {
        this.veiculoService = veiculoService;
    }

    @PostMapping
    public VeiculoResponseDTO criarVeiculo(@Valid @RequestBody Veiculo veiculo) {
        // Salvamos usando o service atualizado que já traz o cliente completo
        Veiculo veiculoSalvo = veiculoService.salvarVeiculo(veiculo);

        return new VeiculoResponseDTO(
            veiculoSalvo.getId(),
            veiculoSalvo.getPlaca(),
            veiculoSalvo.getModelo(),
            veiculoSalvo.getAnoFabricacao(),
            veiculoSalvo.getCliente() != null ? veiculoSalvo.getCliente().getNome() : null
        );
    }

    @GetMapping
    public List<Veiculo> listarVeiculos() {
        return veiculoService.listarTodos();
    }

    @PutMapping("/{id}")
    public Veiculo atualizarVeiculo(@PathVariable Integer id, @Valid @RequestBody Veiculo veiculo) {
        return veiculoService.atualizarVeiculo(id, veiculo);
    }

    @DeleteMapping("/{id}")
    public void deletarVeiculo(@PathVariable Integer id) {
        veiculoService.deletarVeiculo(id);
    }

    @GetMapping("/por-nome")
    public List<VeiculoResponseDTO> buscarPorNomeDoDono(@RequestParam String nome) {
        List<Veiculo> veiculos = veiculoService.buscarPorNomeDoDono(nome);

        return veiculos.stream()
                .map(veiculo -> new VeiculoResponseDTO(
                    veiculo.getId(),
                    veiculo.getPlaca(),
                    veiculo.getModelo(),
                    veiculo.getAnoFabricacao(),
                    veiculo.getCliente() != null ? veiculo.getCliente().getNome() : null
                ))
                .toList();
    }
}