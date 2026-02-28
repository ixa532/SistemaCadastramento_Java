package com.cadastro.sistema.service;

import java.util.List;
import com.cadastro.sistema.model.Cliente;
import com.cadastro.sistema.repository.ClienteRepository;

public class ClienteService {

    private ClienteRepository repo = new ClienteRepository();

    public void cadastrar(int id, String nome, String email) {
        repo.salvar(new Cliente(id, nome, email));
    }

    public List<Cliente> listar() {
        return repo.listar();
    }

    public boolean excluir(int id) {
        return repo.remover(id);
    }
}