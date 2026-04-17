/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.avaliacao.avaliacaoSpring.service;

import com.avaliacao.avaliacaoSpring.model.ProdutoBean;
import com.avaliacao.avaliacaoSpring.repository.ProdutoDAO;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Aluno
 */
    @Service
public class ProdutoService {
    
    @Autowired
    private ProdutoDAO repository;
    
    public List<ProdutoBean> lerTodos() {
        return repository.lerTodos();
    }
    
    public ProdutoBean lerPorId(int id) {
        return repository.lerPorId(id);
    }
    
    public void editarFuncionario(ProdutoBean produto) {
        repository.editar(produto);
    }
    
    public void adicionar(ProdutoBean produto) {
        repository.adicionar(produto);
    }
    
}
