package com.example.appSpring_boot.controle;

import com.example.appSpring_boot.services.MensagemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MensagemControle {

    @Autowired
    MensagemService mensagemService;

    public MensagemControle(MensagemService mensagemService) {
        this.mensagemService = mensagemService;
    }

    @GetMapping("/mensagem")
    public String obterMensagem() {
        return mensagemService.obterMensagem();
    }
}
