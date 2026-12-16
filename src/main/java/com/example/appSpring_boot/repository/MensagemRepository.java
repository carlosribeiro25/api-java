package com.example.appSpring_boot.repository;

import org.springframework.stereotype.Repository;

@Repository
public class MensagemRepository {
    public String obterMensagem() {
        return "Olá repositorio";
    }
}
