package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.PedidoEstoque.Mapper;

import java.util.ArrayList;
import java.util.List;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoProdutoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.ProdutoBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.PedidoEstoque.DTO.PedidoDto;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.PedidoEstoque.DTO.PedidoEstoqueDto;

public class PedidoMapper {

    public static PedidoBO toBO(PedidoDto dto) {

        PedidoBO pedidoBO = new PedidoBO();

        
        pedidoBO.setCep(String.valueOf(dto.getZipCode()));

        
        PessoaBO pessoaBO = new PessoaBO();
        pessoaBO.setId(dto.getCustomerId());

        pedidoBO.setPessoa(pessoaBO);

       
        List<PedidoProdutoBO> itens = new ArrayList<>();

        for (PedidoEstoqueDto itemDto : dto.getOrderItems()) {

            PedidoProdutoBO item = new PedidoProdutoBO();

            item.setQuantidade(itemDto.getAmount());

           
            ProdutoBO produtoBO = new ProdutoBO();
            produtoBO.setId(itemDto.getSku());

            item.setProduto(produtoBO);

            itens.add(item);
        }

        pedidoBO.setItens(itens);

        return pedidoBO;
    }
}