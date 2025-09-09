package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import modelo.Cliente;
import modelo.Produto;
import modelo.ItemVenda;
import modelo.Venda;
import persistencia.ClienteDAO;
import persistencia.ProdutoDAO;
import persistencia.VendaDAO;

import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TelaVenda extends JFrame {
	private static final long serialVersionUID = 1L;


    private JComboBox<Cliente> cbClientes;
    private JComboBox<Produto> cbProdutos;
    private JTextField txtQuantidade;
    private DefaultTableModel tabelaModelo;
    private JTable tabela;
    private List<ItemVenda> itensVenda = new ArrayList<>();

    public TelaVenda() {
        setTitle("Registrar Venda");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        JPanel painelTopo = new JPanel(new GridLayout(4, 2, 5, 5));

        cbClientes = new JComboBox<>();
        for (Cliente c : ClienteDAO.carregarTodos()) {
            cbClientes.addItem(c);
        }

        cbProdutos = new JComboBox<>();
        for (Produto p : ProdutoDAO.carregarTodos()) {
            cbProdutos.addItem(p);
        }

        txtQuantidade = new JTextField();

        painelTopo.add(new JLabel("Cliente:"));
        painelTopo.add(cbClientes);
        painelTopo.add(new JLabel("Produto:"));
        painelTopo.add(cbProdutos);
        painelTopo.add(new JLabel("Quantidade:"));
        painelTopo.add(txtQuantidade);

        JButton btnAdicionar = new JButton("Adicionar Item");
        painelTopo.add(btnAdicionar);

        JButton btnFinalizar = new JButton("Finalizar Venda");
        painelTopo.add(btnFinalizar);

        add(painelTopo, BorderLayout.NORTH);

        String[] colunas = {"Produto", "Quantidade", "Preço Unit.", "Subtotal"};
        tabelaModelo = new DefaultTableModel(colunas, 0);
        tabela = new JTable(tabelaModelo);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        btnAdicionar.addActionListener(e -> adicionarItem());
        btnFinalizar.addActionListener(e -> finalizarVenda());
    }

    private void adicionarItem() {
        Produto produto = (Produto) cbProdutos.getSelectedItem();
        int quantidade;

        try {
            quantidade = Integer.parseInt(txtQuantidade.getText());
            if (quantidade <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Quantidade inválida.");
            return;
        }

        if (quantidade > produto.getQuantidade()) {
            JOptionPane.showMessageDialog(this, "Estoque insuficiente.");
            return;
        }

        ItemVenda item = new ItemVenda(produto, quantidade);
        itensVenda.add(item);

        tabelaModelo.addRow(new Object[]{
            produto.getNome(),
            quantidade,
            produto.getPreco(),
            item.getSubtotal()
        });

        txtQuantidade.setText("");
    }

    private void finalizarVenda() {
        if (cbClientes.getSelectedItem() == null || itensVenda.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cliente e itens obrigatórios.");
            return;
        }

        Cliente cliente = (Cliente) cbClientes.getSelectedItem();
        Venda venda = new Venda(cliente, itensVenda, LocalDate.now());

        VendaDAO.adicionar(venda);

        List<Produto> todosProdutos = ProdutoDAO.carregarTodos();
        for (ItemVenda item : itensVenda) {
            for (Produto p : todosProdutos) {
                if (p.getCodigo().equals(item.getProduto().getCodigo())) {
                    p.setQuantidade(p.getQuantidade() - item.getQuantidade());

                    if (p.getQuantidade() < p.getEstoqueMinimo()) {
                        JOptionPane.showMessageDialog(this,
                            "Alerta: Produto '" + p.getNome() + "' abaixo do estoque mínimo!");
                    }
                }
            }
        }
        ProdutoDAO.salvarTodos(todosProdutos);

        JOptionPane.showMessageDialog(this, "Venda realizada com sucesso!");
        new TelaFatura(venda).setVisible(true);
        dispose();
    }
}