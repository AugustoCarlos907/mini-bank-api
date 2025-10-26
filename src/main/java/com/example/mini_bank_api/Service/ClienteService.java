package com.example.mini_bank_api.Service;

import com.example.mini_bank_api.Entity.Cliente;
import com.example.mini_bank_api.Repository.ClienteRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public Cliente cadastrarCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }


    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    public Cliente depositar(String numeroConta , BigDecimal valor) {
        Cliente cliente = buscarPorNumeroConta(numeroConta);
        cliente.setSaldo(cliente.getSaldo().add(valor));
        return clienteRepository.save(cliente);
    }

    private Cliente buscarPorNumeroConta(String numeroConta) {
        return clienteRepository.findByNumeroConta(numeroConta);

    }

    public Cliente sacar(String numeroConta, BigDecimal valor) {

        Cliente cliente = buscarPorNumeroConta(numeroConta);

        cliente.setSaldo(cliente.getSaldo().subtract(valor));

        return clienteRepository.save(cliente);
    }
}
