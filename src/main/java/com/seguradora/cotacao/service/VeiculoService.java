package com.seguradora.cotacao.service;

import com.seguradora.cotacao.entity.Cliente;
import com.seguradora.cotacao.entity.Veiculo;
import com.seguradora.cotacao.repository.ClienteRepository;
import com.seguradora.cotacao.repository.VeiculoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeiculoService {

    private final VeiculoRepository veiculoRepository;
    private final ClienteRepository clienteRepository;

    public VeiculoService(VeiculoRepository veiculoRepository, ClienteRepository clienteRepository) {
        this.veiculoRepository = veiculoRepository;
        this.clienteRepository = clienteRepository;
    }

    public Veiculo salvarVeiculo(Veiculo veiculo) {
        // Busca o cliente completo no banco usando o ID informado para preencher o nome
        if (veiculo.getCliente() != null && veiculo.getCliente().getId() != null) {
            Cliente clienteCompleto = clienteRepository.findById(veiculo.getCliente().getId())
                    .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
            veiculo.setCliente(clienteCompleto);
        }
        return veiculoRepository.save(veiculo);
    }

    public List<Veiculo> listarTodos() {
        return veiculoRepository.findAll();
    }

    public Veiculo buscarPorId(Integer id) {
        return veiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado"));
    }

    public Veiculo atualizarVeiculo(Integer id, Veiculo veiculoAtualizado) {
        Veiculo veiculoExistente = buscarPorId(id);
        veiculoExistente.setPlaca(veiculoAtualizado.getPlaca());
        veiculoExistente.setModelo(veiculoAtualizado.getModelo());
        veiculoExistente.setAnoFabricacao(veiculoAtualizado.getAnoFabricacao());

        return veiculoRepository.save(veiculoExistente);
    }

    public void deletarVeiculo(Integer id) {
        Veiculo veiculo = buscarPorId(id);
        veiculoRepository.delete(veiculo);
    }

    public List<Veiculo> buscarPorNomeDoDono(String nome) {
        return veiculoRepository.buscarPorNomeIgnorandoAcento(nome);
    }
}