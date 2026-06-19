package com.AprendendoApiRest.AprendendoApiRest.controller;


import com.AprendendoApiRest.AprendendoApiRest.model.Produto;
import com.AprendendoApiRest.AprendendoApiRest.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("produtos")
public class ProdutoController {

    private ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    public Produto save(@RequestBody Produto produto) {
        var id = UUID.randomUUID().toString();
        produto.setId(id);
        produtoRepository.save(produto);
        System.out.println("Produto recebido: " + produto);
        return produto;
    }

    @GetMapping("/{id}")
    public Produto obterId(@PathVariable("id") String id) { //@pathvariable serve para requisição
        // Optional<Produto> produto = produtoRepository.findById(id);
        // return produto.isPresent() ? produto.get() : null;
        return produtoRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteProduto(@PathVariable("id") String id) {
        produtoRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public void atualiza(@PathVariable("id") String id, @RequestBody Produto produto) {

        produto.setId(id);
        produtoRepository.save(produto);
    }

    @GetMapping
    public List<Produto> buscar(@RequestParam("nome") String nome) { //@RequestParam serve para extrair dados de uma requisição HTTP
        return produtoRepository.findByNome(nome);
    }
}
