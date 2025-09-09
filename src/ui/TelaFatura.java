package ui;

import modelo.Venda;
import modelo.ItemVenda;

import javax.swing.*;
import java.awt.*;

public class TelaFatura extends JFrame {
	private static final long serialVersionUID = 1L;


    public TelaFatura(Venda venda) {
        setTitle("Fatura da Venda");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JTextArea area = new JTextArea();
        area.setEditable(false);

        StringBuilder sb = new StringBuilder();
        sb.append("===== Fatura =====\n");
        sb.append("Cliente: ").append(venda.getCliente().getNome()).append("\n");
        sb.append("CPF: ").append(venda.getCliente().getCpf()).append("\n");
        sb.append("Data: ").append(venda.getData()).append("\n\n");

        sb.append(String.format("%-25s %-10s %-10s %-10s\n", "Produto", "Qtd", "Unit.", "Subtotal"));
        sb.append("------------------------------------------------------------\n");

        for (ItemVenda item : venda.getItens()) {
            sb.append(String.format("%-25s %-10d %-10.2f %-10.2f\n",
                item.getProduto().getNome(),
                item.getQuantidade(),
                item.getProduto().getPreco(),
                item.getSubtotal()
            ));
        }

        sb.append("\nTOTAL: R$ ").append(String.format("%.2f", venda.getTotal()));

        area.setText(sb.toString());
        add(new JScrollPane(area), BorderLayout.CENTER);
    }
}