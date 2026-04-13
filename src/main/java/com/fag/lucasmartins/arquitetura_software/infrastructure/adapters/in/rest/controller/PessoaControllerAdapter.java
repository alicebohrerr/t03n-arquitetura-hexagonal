package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.PessoaServicePort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto.PessoaDTO;

@RestController
@RequestMapping("/pessoas")
public class PessoaControllerAdapter{

    private final PessoaServicePort service;

    public PessoaControllerAdapter(PessoaServicePort service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> salvar(@RequestBody PessoaDTO dto) {

        PessoaBO pessoa = new PessoaBO();

        pessoa.setNomeCompleto(dto.getNomeCompleto());
        pessoa.setCpf(dto.getCpf());
        pessoa.setDataNascimento(dto.getDataNascimento());
        pessoa.setEmail(dto.getEmail());
        pessoa.setTelefone(dto.getTelefone());

        PessoaBO salva = service.salvar(pessoa);

        return ResponseEntity.ok(salva);
    }
}