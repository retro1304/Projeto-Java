package ui;

import modelo.Produto;
import persistencia.ProdutoDAO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class ProdutoUI extends JFrame {
    private JTextField txtCodigo, txtNome, txtTipo, txtTamanho, txtCor, txtGenero, txtPreco, txtQuantidade, txtEstoqueMinimo;
    private DefaultListModel<Produto> modeloLista;
    private JList<Produto> listaProdutos;

    public ProdutoUI() {
        setTitle("Cadastro de Produtos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 500);
        setLayout(new BorderLayout());

        JPanel painelCampos = new JPanel(new GridLayout(10, 2));
        painelCampos.add(new JLabel("Código:"));
        txtCodigo = new JTextField();
        painelCampos.add(txtCodigo);

        painelCampos.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        painelCampos.add(txtNome);

        painelCampos.add(new JLabel("Tipo:"));
        txtTipo = new JTextField();
        painelCampos.add(txtTipo);

        painelCampos.add(new JLabel("Tamanho:"));
        txtTamanho = new JTextField();
        painelCampos.add(txtTamanho);

        painelCampos.add(new JLabel("Cor:"));
        txtCor = new JTextField();
        painelCampos.add(txtCor);

        painelCampos.add(new JLabel("Gênero:"));
        txtGenero = new JTextField();
        painelCampos.add(txtGenero);

        painelCampos.add(new JLabel("Preço:"));
        txtPreco = new JTextField();
        painelCampos.add(txtPreco);

        painelCampos.add(new JLabel("Quantidade:"));
        txtQuantidade = new JTextField();
        painelCampos.add(txtQuantidade);

        painelCampos.add(new JLabel("Estoque Mínimo:"));
        txtEstoqueMinimo = new JTextField();
        painelCampos.add(txtEstoqueMinimo);

        JButton btnAdicionar = new JButton("Adicionar Produto");
        painelCampos.add(btnAdicionar);

        JButton btnExcluir = new JButton("Excluir Produto");
        painelCampos.add(btnExcluir);

        add(painelCampos, BorderLayout.NORTH);

        modeloLista = new DefaultListModel<>();
        listaProdutos = new JList<>(modeloLista);
        add(new JScrollPane(listaProdutos), BorderLayout.CENTER);

        carregarProdutos();

        btnAdicionar.addActionListener(e -> adicionarProduto());
        btnExcluir.addActionListener(e -> excluirProduto());

        setVisible(true);
    }

    private void adicionarProduto() {
        try {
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
            carregarProdutos();
            limparCampos();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Erro nos dados numéricos!", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void excluirProduto() {
        Produto selecionado = listaProdutos.getSelectedValue();
        if (selecionado != null) {
            ProdutoDAO.excluir(selecionado.getCodigo());
            carregarProdutos();
        }
    }

    private void carregarProdutos() {
        modeloLista.clear();
        List<Produto> produtos = ProdutoDAO.carregarTodos();
        for (Produto p : produtos) {
            modeloLista.addElement(p);
        }
    }

    private void limparCampos() {
        txtCodigo.setText("");
        txtNome.setText("");
        txtTipo.setText("");
        txtTamanho.setText("");
        txtCor.setText("");
        txtGenero.setText("");
        txtPreco.setText("");
        txtQuantidade.setText("");
        txtEstoqueMinimo.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ProdutoUI::new);
    }
}
