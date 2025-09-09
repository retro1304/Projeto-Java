package ui;

import java.awt.*;
import javax.swing.*;
import modelo.Cliente;
import persistencia.ClienteDAO;

public class TelaCliente extends JFrame {
	private static final long serialVersionUID = 1L;


    private JTextField txtNome, txtCpf, txtTelefone, txtEmail;

    public TelaCliente() {
        setTitle("Cadastro de Clientes");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel(new GridLayout(5, 2, 5, 5));

        painel.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        painel.add(txtNome);

        painel.add(new JLabel("CPF:"));
        txtCpf = new JTextField();
        painel.add(txtCpf);

        painel.add(new JLabel("Telefone:"));
        txtTelefone = new JTextField();
        painel.add(txtTelefone);

        painel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        painel.add(txtEmail);

        JButton btnSalvar = new JButton("Salvar Cliente");
        painel.add(btnSalvar);

        JButton btnFechar = new JButton("Fechar");
        painel.add(btnFechar);

        add(painel);

        btnSalvar.addActionListener(e -> salvarCliente());
        btnFechar.addActionListener(e -> dispose());
    }

    private void salvarCliente() {
        Cliente c = new Cliente(
            txtNome.getText(),
            txtCpf.getText(),
            txtTelefone.getText(),
            txtEmail.getText()
        );

        ClienteDAO.adicionar(c);
        JOptionPane.showMessageDialog(this, "Cliente salvo com sucesso!");
        dispose();
    }
}