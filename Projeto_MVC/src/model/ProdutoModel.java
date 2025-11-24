package model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ProdutoModel {

    private List<Produto> produtos = new ArrayList<>();
    private int nextId = 1;

    public void adicionarProduto(String nome, String categoria, double preco) {
        Produto p = new Produto(nextId++, nome, categoria, preco);
        produtos.add(p);
    }

    public List<Produto> listarProdutos() {
        return produtos;
    }

    public List<Produto> buscarPorNome(String nome) {
        return produtos.stream()
                .filter(p -> p.getNome().toLowerCase().contains(nome.toLowerCase()))
                .collect(Collectors.toList());
    }
}
