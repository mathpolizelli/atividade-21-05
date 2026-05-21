package com.example.demo.dto;

import com.example.demo.models.ProdutoModel;
import java.util.List;

public class ClienteResponseDTO {
    private String cliente;
    private List<ProdutoModel> products;

    public ClienteResponseDTO(String cliente, List<ProdutoModel> products) {
        this.cliente = cliente;
        this.products = products;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public List<ProdutoModel> getProducts() {
        return products;
    }

    public void setProducts(List<ProdutoModel> products) {
        this.products = products;
    }
}