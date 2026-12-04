package cad.clientes.api.dto;

import cad.clientes.api.domain.cliente.EstadoCivil;
import cad.clientes.api.domain.cliente.Sexo;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record AtualizacaoClienteRequest(
        @NotNull
        Long id,
        @Size(min = 3, max = 100)
        String nomeCompleto,
        @PastOrPresent
        LocalDate dataNascimento,
        @PositiveOrZero
        int idade,
        @Pattern(regexp = "\\d{3}\\.\\d{3}\\.\\d{3}\\-\\d{2}")
        String cpf,
        String telefone,
        @Email
        String email,
        Sexo sexo,
        EstadoCivil estadoCivil,
        String profissao,
        String nacionalidade,
        @Valid
        EnderecoRequest endereco) {
}