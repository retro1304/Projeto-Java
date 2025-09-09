package ui;

import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {
	private static final long serialVersionUID = 1L;

    public TelaPrincipal() {
        setTitle("Loja de Roupas");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new GridLayout(3, 1, 10, 10));

        JButton btnClientes = new JButton("Gerenciar Clientes");
        JButton btnProdutos = new JButton("Gerenciar Produtos");
        JButton btnVendas = new JButton("Gerenciar Vendas");

        add(btnClientes);
        add(btnProdutos);
        add(btnVendas);

        btnClientes.addActionListener(e -> new TelaCliente().setVisible(true));
        btnProdutos.addActionListener(e -> new TelaProduto().setVisible(true));
        btnVendas.addActionListener(e -> new TelaVenda().setVisible(true));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }
}