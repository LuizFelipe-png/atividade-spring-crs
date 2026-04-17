/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.avaliacao.avaliacaoSpring.repository;

import com.avaliacao.avaliacaoSpring.model.ProdutoBean;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Aluno
 */
public class ProdutoDAO {
    public List<ProdutoBean> lerTodos() {
        List<ProdutoBean> dados = new ArrayList();
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;
            ResultSet rs = null;
            
            stmt = conn.prepareStatement("SELECT * FROM produto");
            rs = stmt.executeQuery();
            
            
            while(rs.next()) {
                ProdutoBean funcionario = new ProdutoBean();
                funcionario.setId(rs.getInt("id"));
                funcionario.setNome(rs.getString("nome"));
                funcionario.setCategoria(rs.getString("categoria"));
                funcionario.setPreco(rs.getString("preco"));
                funcionario.setEstoque(rs.getString("estoque"));
                dados.add(funcionario);
            }
        } catch(SQLException e ) {
            e.printStackTrace();
        }
        return dados;
    }
    
    public ProdutoBean lerPorId(int id) {
        ProdutoBean funcionario = new ProdutoBean();
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;
            ResultSet rs = null;
            
            stmt = conn.prepareStatement("SELECT * FROM produto WHERE id = ?");
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            
            if(rs.next()) { //nome, categoria, preco e estoque
                funcionario.setId(rs.getInt("id"));
                funcionario.setNome(rs.getString("nome"));
                funcionario.setCategoria(rs.getString("categoria"));
                funcionario.setPreco(rs.getString("preco"));
                funcionario.setEstoque(rs.getString("estoque"));
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return funcionario;
    }
    
    public void editar(ProdutoBean funcionario) {
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(
                "UPDATE funcionario SET nome=?, categoria=?, preco=?, estoque=?, WHERE id=?"
            );
            stmt.setString(1, funcionario.getNome());
            stmt.setString(2, funcionario.getCategoria());
            stmt.setString(3, funcionario.getPreco());
            stmt.setString(4, funcionario.getEstoque());
            stmt.setInt(6, funcionario.getId());
            
            stmt.executeUpdate();
            stmt.close();
            conn.close();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void adicionar(ProdutoBean funcionario) {
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;
            stmt = conn.prepareStatement("INSERT INTO funcionario (nome, categoria, preco, estoque,)"
                    + "VALUES (?,?,?,?)");
            stmt.setString(1, funcionario.getNome());
            stmt.setString(2, funcionario.getCategoria());
            stmt.setString(3, funcionario.getPreco());
            stmt.setString(4, funcionario.getEstoque());
            
            stmt.executeUpdate();
            
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}

