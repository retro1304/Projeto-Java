package persistencia;

import modelo.Produto;
import java.io.*;
import java.util.*;

public class ProdutoDAO {
    private static final String ARQUIVO = "produtos.dat";

    public static void salvarTodos(List<Produto> lista) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
            oos.writeObject(lista);
        } catch (IOException e) { e.printStackTrace(); }
    }

    @SuppressWarnings("unchecked")
    public static List<Produto> carregarTodos() {
        File arquivo = new File(ARQUIVO);
        if (!arquivo.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO))) {
            return (List<Produto>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace(); return new ArrayList<>();
        }
    }

    public static void adicionar(Produto p) {
        List<Produto> lista = carregarTodos();
        lista.add(p);
        salvarTodos(lista);
    }
    public static void excluir(String codigo) {
        List<Produto> lista = carregarTodos();
        lista.removeIf(p -> p.getCodigo().equals(codigo));
        salvarTodos(lista);
    }
    public static void editar(String codigoAntigo, Produto novoProduto) {
        List<Produto> produtos = carregarTodos();
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getCodigo().equals(codigoAntigo)) {
                produtos.set(i, novoProduto);
                break;
            }
        }
        salvarTodos(produtos);
    }

}