package ui;

import javax.swing.*;       
import java.awt.*;
import modelo.Produto;
import persistencia.ProdutoDAO;

public class TelaProduto extends JFrame {
	private static final long serialVersionUID = 1L;


    private JTextField txtCodigo, txtNome, txtTipo, txtTamanho, txtCor, txtGenero;
    private JTextField txtPreco, txtQuantidade, txtEstoqueMinimo;

    public TelaProduto() {
        setTitle("Cadastro de Produtos");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel(new GridLayout(10, 2, 5, 5));

        txtCodigo = new JTextField(); txtNome = new JTextField(); txtTipo = new JTextField();
        txtTamanho = new JTextField(); txtCor = new JTextField(); txtGenero = new JTextField();
        txtPreco = new JTextField(); txtQuantidade = new JTextField(); txtEstoqueMinimo = new JTextField();

        painel.add(new JLabel("Código:")); painel.add(txtCodigo);
        painel.add(new JLabel("Nome:")); painel.add(txtNome);
        painel.add(new JLabel("Tipo:")); painel.add(txtTipo);
        painel.add(new JLabel("Tamanho:")); painel.add(txtTamanho);
        painel.add(new JLabel("Cor:")); painel.add(txtCor);
        painel.add(new JLabel("Gênero:")); painel.add(txtGenero);
        painel.add(new JLabel("Preço:")); painel.add(txtPreco);
        painel.add(new JLabel("Quantidade:")); painel.add(txtQuantidade);
        painel.add(new JLabel("Estoque Mínimo:")); painel.add(txtEstoqueMinimo);

        JButton btnSalvar = new JButton("Salvar Produto");
        painel.add(btnSalvar);

        JButton btnFechar = new JButton("Fechar");
        painel.add(btnFechar);

        add(painel);

        btnSalvar.addActionListener(e -> salvarProduto());
        btnFechar.addActionListener(e -> dispose());
    }

    private void salvarProduto() {
        Produto p = new Produto(
            txtCodigo.getText(),
            txtNome.getText(),
            txtTipo.getText(),
            txtTamanho.getText(),
            txtCor.getText(),
            txtGenero.getText(),
            Double.parseDouble(txtPreco.getText()),
            Integer.parseInt(txtQuantidade.getText()),
            Integer.parseInt(txtEstoqueMinimo.getText())
        );

        ProdutoDAO.adicionar(p);
        JOptionPane.showMessageDialog(this, "Produto salvo com sucesso!");
        dispose();
    }
}