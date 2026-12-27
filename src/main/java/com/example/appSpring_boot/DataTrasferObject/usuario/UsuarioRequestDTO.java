package com.example.appSpring_boot.DataTrasferObject.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioRequestDTO (
        @NotBlank
        @Size(min = 20, max = 100, message = "Nome insuficiente, adicione mais informações.")
       String userName,

       @NotBlank
       @Email
       String email,

       @NotBlank
       @Size(min = 6)
       String password
) {
}
