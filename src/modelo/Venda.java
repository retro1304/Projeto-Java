package modelo;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

public class Venda implements Serializable {
    private static final long serialVersionUID = 1L;

    private Cliente cliente;
    private List<ItemVenda> itens;
    private LocalDate data;

    public Venda(Cliente cliente, List<ItemVenda> itens, LocalDate data) {
        this.cliente = cliente; 
        this.itens = itens;
        this.data = data;
    }

    public Cliente getCliente() { return cliente; }
    public List<ItemVenda> getItens() { return itens; }
    public LocalDate getData() { return data; }

    public double getTotal() {
        return itens.stream().mapToDouble(ItemVenda::getSubtotal).sum();
    }
}