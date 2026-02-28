package com.cadastro.sistema.repository;

import java.util.ArrayList;
import java.util.List;
import com.cadastro.sistema.model.Cliente;

public class ClienteRepository {

    private List<Cliente> lista = new ArrayList<>();

    public void salvar(Cliente cliente) {
        lista.add(cliente);
    }

    public List<Cliente> listar() {
        return lista;
    }

    public Cliente buscarPorId(int id) {
        for (Cliente c : lista) {
            if (c.getId() == id)
                return c;
        }
        return null;
    }

    public boolean remover(int id) {
        Cliente c = buscarPorId(id);
        if (c != null) {
            lista.remove(c);
            return true;
        }
        return false;
    }
}