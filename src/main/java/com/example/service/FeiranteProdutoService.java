package com.example.service;

import com.example.dao.FeiranteProdutoDAO;
import com.example.model.FeiranteProduto;

import java.util.List;

public class FeiranteProdutoService {

    private FeiranteProdutoDAO feiranteProdutoDAO;

    public FeiranteProdutoService() {
        this.feiranteProdutoDAO = new FeiranteProdutoDAO();
    }

    public void addFeiranteProduto(FeiranteProduto feiranteProduto) {
        // Adicionar validações de negócio aqui, se necessário
        feiranteProdutoDAO.insertFeiranteProduto(feiranteProduto);
    }

    public void updateFeiranteProduto(FeiranteProduto feiranteProduto) {
        // Adicionar validações de negócio aqui, se necessário
        feiranteProdutoDAO.updateFeiranteProduto(feiranteProduto);
    }

    public void deleteFeiranteProduto(int id) {
        feiranteProdutoDAO.deleteFeiranteProduto(id);
    }

    public FeiranteProduto getFeiranteProdutoById(int id) {
        return feiranteProdutoDAO.getFeiranteProdutoById(id);
    }

    public List<FeiranteProduto> getAllFeiranteProdutos() {
        return feiranteProdutoDAO.getAllFeiranteProdutos();
    }
}
