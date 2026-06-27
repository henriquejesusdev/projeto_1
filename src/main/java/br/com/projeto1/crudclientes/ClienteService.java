package br.com.projeto1.crudclientes;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public class ClienteService {

    private Map<Long, Cliente> clientes = new LinkedHashMap<>();

    public boolean salvar(Cliente cliente) {
        if (clientes.containsKey(cliente.getId())) {
            return false;
        }

        clientes.put(cliente.getId(), cliente);
        return true;
    }

    public void listar() {
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado");
            return;
        }

        clientes.values().forEach(Cliente::exibir);
    }

    public Optional<Cliente> buscarPorId(Long id) {
        return Optional.ofNullable(clientes.get(id));
    }

    public String listarComoTexto() {
        if (clientes.isEmpty()) {
            return "Nenhum cliente cadastrado";
        }

        StringBuilder texto = new StringBuilder();

        for (Cliente cliente : clientes.values()) {
            texto.append(cliente.formatarDados())
                .append("\n-------------------------\n");
        }

        return texto.toString();
    }

    public void buscar(Long id) {
        buscarPorId(id).ifPresentOrElse(
            Cliente::exibir,
            () -> System.out.println("Cliente nao encontrado")
        );
    }

    public boolean atualizar(Long id, String nome, String cpf, String email, String telefone) {
        Optional<Cliente> clienteEncontrado = buscarPorId(id);

        if (clienteEncontrado.isEmpty()) {
            return false;
        }

        Cliente cliente = clienteEncontrado.get();
        cliente.setNome(nome);
        cliente.setCpf(cpf);
        cliente.setEmail(email);
        cliente.setTelefone(telefone);
        return true;
    }

    public boolean remover(Long id) {
        return clientes.remove(id) != null;
    }
}
