package modelo;

import java.io.Serializable;

public class Produto implements Serializable {
    private static final long serialVersionUID = 1L;

    private String codigo, nome, tipo, tamanho, cor, genero;
    private double preco;
    private int quantidade, estoqueMinimo;

    public Produto(String codigo, String nome, String tipo, String tamanho, String cor, String genero,
                   double preco, int quantidade, int estoqueMinimo) {
        this.codigo = codigo;
        this.nome = nome;
        this.tipo = tipo;
        this.tamanho = tamanho;
        this.cor = cor;
        this.genero = genero;
        this.preco = preco;
        this.quantidade = quantidade;
        this.estoqueMinimo = estoqueMinimo;
    }

    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public String getTipo() { return tipo; }
    public String getTamanho() { return tamanho; }
    public String getCor() { return cor; }
    public String getGenero() { return genero; }
    public double getPreco() { return preco; }
    public int getQuantidade() { return quantidade; }
    public int getEstoqueMinimo() { return estoqueMinimo; }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String toString() {
        return nome + " (" + codigo + ")";
    }
}