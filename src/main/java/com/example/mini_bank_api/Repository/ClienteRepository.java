package com.example.mini_bank_api.Repository;

import com.example.mini_bank_api.Entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Cliente findByNumeroConta(String numeroConta);
}
