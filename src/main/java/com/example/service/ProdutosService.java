package com.example.service;

import com.example.dao.ProdutosDAO;
import com.example.model.Produtos;

import java.util.List;

public class ProdutosService {

    private ProdutosDAO produtosDAO;

    public ProdutosService() {
        this.produtosDAO = new ProdutosDAO();
    }

    public void addProdutos(Produtos produto) {
        // Adicionar validações de negócio aqui, se necessário
        produtosDAO.insertProdutos(produto);
    }

    public void updateProdutos(Produtos produto) {
        // Adicionar validações de negócio aqui, se necessário
        produtosDAO.updateProdutos(produto);
    }

    public void deleteProdutos(int id) {
        produtosDAO.deleteProdutos(id);
    }

    public Produtos getProdutosById(int id) {
        return produtosDAO.getProdutosById(id);
    }

    public List<Produtos> getAllProdutos() {
        return produtosDAO.getAllProdutos();
    }
}
