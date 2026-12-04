package cad.clientes.api.dto;

import cad.clientes.api.model.Cliente;
import cad.clientes.api.model.EstadoCivil;
import cad.clientes.api.model.Sexo;
import cad.clientes.api.model.Endereco;
import java.time.LocalDate;

public record DetalhamentoClienteResponse(
        Long id,
        String nomeCompleto,
        LocalDate dataNascimento,
        int idade,
        String cpf,
        String telefone,
        String email,
        Sexo sexo,
        EstadoCivil estadoCivil,
        String profissao,
        String nacionalidade,
        Endereco endereco) {

    public DetalhamentoClienteResponse(Cliente cliente) {
        this(cliente.getId(),
                cliente.getNomeCompleto(),
                cliente.getDataNascimento(),
                cliente.getIdade(),
                cliente.getCpf(),
                cliente.getTelefone(),
                cliente.getEmail(),
                cliente.getSexo(),
                cliente.getEstadoCivil(),
                cliente.getProfissao(),
                cliente.getNacionalidade(),
                cliente.getEndereco());
    }
}
