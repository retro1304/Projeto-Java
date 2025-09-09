package persistencia;

import modelo.Cliente;
import java.io.*;
import java.util.*;

public class ClienteDAO {
    private static final String ARQUIVO = "clientes.dat";

    public static void salvarTodos(List<Cliente> clientes) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
            oos.writeObject(clientes);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Cliente> carregarTodos() {
        File arquivo = new File(ARQUIVO);
        if (!arquivo.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO))) {
            return (List<Cliente>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static void adicionar(Cliente c) {
        List<Cliente> lista = carregarTodos();
        lista.add(c);
        salvarTodos(lista);
    }

    public static void editar(Cliente atualizado) {
        List<Cliente> lista = carregarTodos();
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getCpf().equals(atualizado.getCpf())) {
                lista.set(i, atualizado); // substitui o antigo pelo novo
                break;
            }
        }
        salvarTodos(lista);
    }
    public static Cliente buscarPorCpf(String cpf) { 
        for (Cliente c : carregarTodos()) {
            if (c.getCpf().equals(cpf)) return c;
        }
        return null;
    }
    public static void excluir(String cpf) {
        List<Cliente> lista = carregarTodos();
        lista.removeIf(c -> c.getCpf().equals(cpf));
        salvarTodos(lista);
    }

}
