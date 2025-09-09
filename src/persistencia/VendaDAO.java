package persistencia;

import modelo.Venda;
import java.io.*;
import java.util.*;

public class VendaDAO {
    private static final String ARQUIVO = "vendas.dat";

    public static void salvarTodos(List<Venda> lista) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
            oos.writeObject(lista);
        } catch (IOException e) { e.printStackTrace(); }
    }

    @SuppressWarnings("unchecked")
    public static List<Venda> carregarTodos() {
        File arquivo = new File(ARQUIVO);
        if (!arquivo.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO))) {
            return (List<Venda>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace(); return new ArrayList<>();
        }
    }

    public static void adicionar(Venda v) {
        List<Venda> vendas = carregarTodos();
        vendas.add(v);
        salvarTodos(vendas);
    }
}