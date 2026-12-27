package com.example.appSpring_boot.DataTrasferObject.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UsuarioUpdateDTO(
        String userName,

        @Email(message = "Formato de email inválido")
        String email

) {
}
