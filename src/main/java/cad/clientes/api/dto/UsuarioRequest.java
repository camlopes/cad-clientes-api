package cad.clientes.api.dto;

import jakarta.validation.constraints.NotBlank;

public record UsuarioRequest(
        @NotBlank
        String nome,
        @NotBlank
        String email) {
}
