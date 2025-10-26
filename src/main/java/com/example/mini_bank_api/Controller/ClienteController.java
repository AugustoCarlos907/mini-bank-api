package com.example.mini_bank_api.Controller;

import com.example.mini_bank_api.Entity.Cliente;
import com.example.mini_bank_api.Service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    //Método  cadastrar cliente
    @PostMapping("/cadastrar")
    public ResponseEntity <Cliente> cadastrar(@RequestBody Cliente cliente){
        Cliente clienteSalvo = clienteService.cadastrarCliente(cliente);
        return ResponseEntity.ok(clienteSalvo);
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Cliente>> listarTodos(){
        List <Cliente> clientes = clienteService.listarClientes();
        return ResponseEntity.ok(clientes);
    }

    //Depósito
    @PostMapping("{numeroConta}/deposito")
    public ResponseEntity<Cliente> depositar(
            @PathVariable String numeroConta,
            @RequestParam BigDecimal valor){

        Cliente cliente = clienteService.depositar(numeroConta , valor);
        return ResponseEntity.ok(cliente);
    }

    //Sacar
    @PostMapping("/{numeroConta}/saque")
    public ResponseEntity<Cliente> sacar(
            @PathVariable String numeroConta,
            @RequestParam BigDecimal valor){
        Cliente cliente = clienteService.sacar(numeroConta,valor);
        return ResponseEntity.ok(cliente);
    }


}
