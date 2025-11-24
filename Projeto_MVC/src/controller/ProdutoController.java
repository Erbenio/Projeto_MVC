package controller;

import model.Produto;
import model.ProdutoModel;
import view.ProdutoView;

import javax.swing.*;
import java.util.List;

public class ProdutoController {

    private ProdutoModel model;
    private ProdutoView view;

    public ProdutoController(ProdutoModel model, ProdutoView view) {
        this.model = model;
        this.view = view;

        configurarEventos();
        atualizarLista(model.listarProdutos());
    }

    private void configurarEventos() {
        view.btnCadastrar.addActionListener(e -> cadastrar());
        view.btnPesquisar.addActionListener(e -> pesquisar());
    }

    private void cadastrar() {
        try {
            String nome = view.txtNome.getText();
            String categoria = (String) view.cbCategoria.getSelectedItem();
            double preco = Double.parseDouble(view.txtPreco.getText());

            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(view, "O nome não pode estar vazio.");
                return;
            }

            model.adicionarProduto(nome, categoria, preco);

            atualizarLista(model.listarProdutos());
            limparCampos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Preço inválido!");
        }
    }

    private void pesquisar() {
        String nomeBusca = view.txtNome.getText();
        List<Produto> resultados = model.buscarPorNome(nomeBusca);
        atualizarLista(resultados);
    }

    private void atualizarLista(List<Produto> produtos) {
        view.areaLista.setText("");

        for (Produto p : produtos) {
            view.areaLista.append(p.toString() + "\n");
        }
    }

    private void limparCampos() {
        view.txtNome.setText("");
        view.txtPreco.setText("");
    }
}
