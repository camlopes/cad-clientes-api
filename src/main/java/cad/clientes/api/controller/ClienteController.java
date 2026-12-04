package cad.clientes.api.controller;

import cad.clientes.api.dto.AtualizacaoClienteRequest;
import cad.clientes.api.dto.CadastroClienteRequest;
import cad.clientes.api.dto.DetalhamentoClienteResponse;
import cad.clientes.api.model.Cliente;
import cad.clientes.api.model.EstadoCivil;
import cad.clientes.api.model.Sexo;
import cad.clientes.api.repository.ClienteRepository;
import cad.clientes.api.service.ClienteService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import java.time.LocalDate;

@RestController
@RequiredArgsConstructor
@RequestMapping("clientes")
@SecurityRequirement(name = "bearer-key")
public class ClienteController {

    private final ClienteRepository repository;
    private final ClienteService service;

    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody @Valid CadastroClienteRequest dados, UriComponentsBuilder uriBuilder) {
        var cliente = new Cliente(dados);
        repository.save(cliente);
        var uri = uriBuilder.path("/clientes/{id}").buildAndExpand(cliente.getId()).toUri();

        return ResponseEntity.created(uri).body(new DetalhamentoClienteResponse(cliente));
    }

    @PutMapping
    @Transactional
    public ResponseEntity atualizar(@RequestBody @Valid AtualizacaoClienteRequest dados) {
        var cliente = service.atualizarInformacoes(dados);
        return ResponseEntity.ok(new DetalhamentoClienteResponse(cliente));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity excluir(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<DetalhamentoClienteResponse>> listar(@PageableDefault(size = 10, sort = {"nomeCompleto"}) Pageable paginacao) {
        var page = repository.findAll(paginacao).map(DetalhamentoClienteResponse::new);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/atributos")
    public ResponseEntity<Page<DetalhamentoClienteResponse>> listarPorAtributos(
            @PageableDefault(size = 10, sort = {"nomeCompleto"}) Pageable paginacao,
            @RequestParam(required = false) String nomeCompleto,
            @RequestParam(required = false) LocalDate dataNascimento,
            @RequestParam(required = false) Integer idade,
            @RequestParam(required = false) String cpf,
            @RequestParam(required = false) String telefone,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) Sexo sexo,
            @RequestParam(required = false) EstadoCivil estadoCivil,
            @RequestParam(required = false) String profissao,
            @RequestParam(required = false) String nacionalidade,
            @RequestParam(required = false) String cep,
            @RequestParam(required = false) String cidade,
            @RequestParam(required = false) String uf) {
        var page = repository.listarPorAtributos(paginacao, nomeCompleto, dataNascimento, idade, cpf, telefone, email, sexo,
                estadoCivil, profissao, nacionalidade, cep, cidade, uf).map(DetalhamentoClienteResponse::new);
        return ResponseEntity.ok(page);
    }
}
