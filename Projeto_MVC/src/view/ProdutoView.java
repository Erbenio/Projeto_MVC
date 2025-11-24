package view;


import javax.swing.*;
import java.awt.*;

public class ProdutoView extends JFrame {

    public JTextField txtNome = new JTextField(20);
    
    public JComboBox<String> cbCategoria = new JComboBox<>(new String[]{"Reciclável", "Biodegradável", "Orgânico", "Reutilizável"});
    
    public JTextField txtPreco = new JTextField(10);
    
    public JButton btnCadastrar = new JButton("Cadastrar");
    
    public JButton btnPesquisar = new JButton("Pesquisar");
    
    public JTextArea areaLista = new JTextArea(15, 40);

    public ProdutoView() {
        super("Cadastro de Produtos Sustentáveis");

        JPanel painelCampos = new JPanel();
        painelCampos.setLayout(new GridLayout(4, 2));
        painelCampos.add(new JLabel("Nome:"));
        painelCampos.add(txtNome);
        painelCampos.add(new JLabel("Categoria:"));
        painelCampos.add(cbCategoria);
        painelCampos.add(new JLabel("Preço:"));
        painelCampos.add(txtPreco);
        painelCampos.add(btnCadastrar);
        painelCampos.add(btnPesquisar);

        areaLista.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaLista);

        setLayout(new BorderLayout());
        add(painelCampos, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
