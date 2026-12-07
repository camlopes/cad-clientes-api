package cad.clientes.api.service;

import cad.clientes.api.dto.AtualizacaoClienteRequest;
import cad.clientes.api.dto.CadastroClienteRequest;
import cad.clientes.api.dto.DetalhamentoClienteResponse;
import cad.clientes.api.model.Cliente;
import cad.clientes.api.model.EstadoCivil;
import cad.clientes.api.model.Sexo;
import cad.clientes.api.repository.ClienteRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository repository;

    @Transactional
    public Cliente cadastrarCliente(CadastroClienteRequest dados) {
        var cliente = new Cliente(dados);
        repository.save(cliente);
        return cliente;
    }

    @Transactional
    public Cliente atualizarInformacoes(AtualizacaoClienteRequest dados) {
        var cliente = repository.getReferenceById(dados.id());

        if (dados.nomeCompleto() != null) {
            cliente.setNomeCompleto(dados.nomeCompleto());
        }
        if (dados.dataNascimento() != null){
            cliente.setDataNascimento(dados.dataNascimento());
            cliente.setIdade(cliente.calculaIdade(dados.dataNascimento()));
        }
        if (dados.idade() != 0){
            cliente.setIdade(dados.idade());
            var anoNascimentoCorreta = LocalDate.now().getYear() - dados.idade();
            cliente.setDataNascimento(cliente.getDataNascimento().withYear(anoNascimentoCorreta));
        }
        if (dados.cpf() != null) {
            cliente.setCpf(dados.cpf());
        }
        if (dados.telefone() != null) {
            cliente.setTelefone(dados.telefone());
        }
        if (dados.email() != null) {
            cliente.setEmail(dados.email());
        }
        if (dados.sexo() != null) {
            cliente.setSexo(dados.sexo());
        }
        if (dados.estadoCivil() != null) {
            cliente.setEstadoCivil(dados.estadoCivil());
        }
        if (dados.profissao() != null) {
            cliente.setProfissao(dados.profissao());
        }
        if (dados.nacionalidade() != null) {
            cliente.setNacionalidade(dados.nacionalidade());
        }
        if (dados.endereco() != null) {
            cliente.getEndereco().atualizarInformacoes(dados.endereco());
        }
        return cliente;
    }

    @Transactional
    public void excluirCliente(Long id) {
        repository.deleteById(id);
    }

    public Page<DetalhamentoClienteResponse> buscarClientePorId(Pageable paginacao) {
        return repository.findAll(paginacao).map(DetalhamentoClienteResponse::new);
    }

    public Page<DetalhamentoClienteResponse> buscarClientePorAtributos(Pageable paginacao, String nomeCompleto, LocalDate dataNascimento,
                                                                       Integer idade, String cpf, String telefone, String email, Sexo sexo,
                                                                       EstadoCivil estadoCivil, String profissao, String nacionalidade, String cep,
                                                                       String cidade, String uf) {
        return repository.listarPorAtributos(paginacao, nomeCompleto, dataNascimento, idade, cpf, telefone, email, sexo,
                estadoCivil, profissao, nacionalidade, cep, cidade, uf).map(DetalhamentoClienteResponse::new);
    }
}
