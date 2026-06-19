package com.AprendendoApiRest.AprendendoApiRest.repository;

import com.AprendendoApiRest.AprendendoApiRest.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface ProdutoRepository extends JpaRepository<Produto, String>{

    List<Produto> findByNome(String nome); //o nome da propriedade sempre começa com
    // letra maiúscula após o By e sempre em Maiúsculo

}
