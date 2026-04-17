/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.avaliacao.avaliacaoSpring.controller;

import com.avaliacao.avaliacaoSpring.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

/**
 *
 * @author Aluno
 */
@Controller
public class ProdutoController {
    
    @Autowired
     private ProdutoService service;
    
}
