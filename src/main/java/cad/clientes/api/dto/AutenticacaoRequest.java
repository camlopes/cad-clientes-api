package cad.clientes.api.dto;

public record AutenticacaoRequest(
        String email,
        String senha) {
}
