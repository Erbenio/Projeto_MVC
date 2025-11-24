package app;

import model.ProdutoModel;
import view.ProdutoView;
import controller.ProdutoController;

public class Main {
    public static void main(String[] args) {
        ProdutoModel model = new ProdutoModel();
        ProdutoView view = new ProdutoView();
        ProdutoController controller = new ProdutoController(model, view);
    }
}
