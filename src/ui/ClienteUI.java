package ui;

import modelo.Cliente;
import persistencia.ClienteDAO;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ClienteUI extends JFrame {      
    private JTextField txtNome, txtTelefone, txtCPF, txtEmail;
    private DefaultListModel<Cliente> modeloLista;
    private JList<Cliente> listaClientes;

    public ClienteUI() {
        setTitle("Cadastro de Clientes");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 400);
        setLayout(new BorderLayout());

        JPanel painelCampos = new JPanel(new GridLayout(5, 2));
        painelCampos.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        painelCampos.add(txtNome);

        painelCampos.add(new JLabel("Telefone:"));
        txtTelefone = new JTextField();
        painelCampos.add(txtTelefone);

        painelCampos.add(new JLabel("CPF:"));
        txtCPF = new JTextField();
        painelCampos.add(txtCPF);

        painelCampos.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        painelCampos.add(txtEmail);

        JButton btnAdicionar = new JButton("Adicionar Cliente");
        painelCampos.add(btnAdicionar);

        JButton btnExcluir = new JButton("Excluir Cliente");
        painelCampos.add(btnExcluir);

        add(painelCampos, BorderLayout.NORTH);

        modeloLista = new DefaultListModel<>();
        listaClientes = new JList<>(modeloLista);
        add(new JScrollPane(listaClientes), BorderLayout.CENTER);

        carregarClientes();

        btnAdicionar.addActionListener(e -> adicionarCliente());
        btnExcluir.addActionListener(e -> excluirCliente());

        setVisible(true);
    }

    private void adicionarCliente() {
        Cliente c = new Cliente(
            txtNome.getText(),
            txtTelefone.getText(),
            txtCPF.getText(),
            txtEmail.getText()
        );

        ClienteDAO.adicionar(c);
        carregarClientes();
        limparCampos();
    }

    private void excluirCliente() {
        Cliente selecionado = listaClientes.getSelectedValue();
        if (selecionado != null) {
            ClienteDAO.excluir(selecionado.getCpf());
            carregarClientes();
        }
    }

    private void carregarClientes() {
        modeloLista.clear();
        List<Cliente> clientes = ClienteDAO.carregarTodos();
        for (Cliente c : clientes) {
            modeloLista.addElement(c);
        }
    }

    private void limparCampos() {
        txtNome.setText("");
        txtTelefone.setText("");
        txtCPF.setText("");
        txtEmail.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ClienteUI::new);
    }
}
