package br.com.projeto1.crudclientes;

import java.util.Optional;
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        ClienteService service = new ClienteService();
        String[] opcoes = {
            "Cadastrar",
            "Listar",
            "Buscar",
            "Alterar",
            "Remover",
            "Sair"
        };

        int opcao;

        do {
            opcao = JOptionPane.showOptionDialog(
                null,
                "Escolha uma opcao",
                "CRUD Clientes",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                opcoes,
                opcoes[0]
            );

            switch (opcao) {
                case 0:
                    cadastrarCliente(service);
                    break;
                case 1:
                    mostrarMensagem("Clientes", service.listarComoTexto());
                    break;
                case 2:
                    buscarCliente(service);
                    break;
                case 3:
                    alterarCliente(service);
                    break;
                case 4:
                    removerCliente(service);
                    break;
                case 5:
                case JOptionPane.CLOSED_OPTION:
                    mostrarMensagem("CRUD Clientes", "Encerrando...");
                    break;
                default:
                    mostrarMensagem("CRUD Clientes", "Opcao invalida");
            }
        } while (opcao != 5 && opcao != JOptionPane.CLOSED_OPTION);
    }

    private static void cadastrarCliente(ClienteService service) {
        Long id = lerId("Digite o ID do cliente:");

        if (id == null) {
            return;
        }

        Cliente cliente = lerCliente(id, null);

        if (cliente == null) {
            return;
        }

        if (service.salvar(cliente)) {
            mostrarMensagem("Cadastro", "Cliente cadastrado com sucesso");
        } else {
            mostrarMensagem("Cadastro", "Ja existe cliente com esse ID");
        }
    }

    private static void buscarCliente(ClienteService service) {
        Long id = lerId("Digite o ID para buscar:");

        if (id == null) {
            return;
        }

        Optional<Cliente> cliente = service.buscarPorId(id);

        if (cliente.isPresent()) {
            mostrarMensagem("Cliente encontrado", cliente.get().formatarDados());
        } else {
            mostrarMensagem("Busca", "Cliente nao encontrado");
        }
    }

    private static void alterarCliente(ClienteService service) {
        Long id = lerId("Digite o ID para alterar:");

        if (id == null) {
            return;
        }

        Optional<Cliente> clienteEncontrado = service.buscarPorId(id);

        if (clienteEncontrado.isEmpty()) {
            mostrarMensagem("Alteracao", "Cliente nao encontrado");
            return;
        }

        Cliente clienteAtualizado = lerCliente(id, clienteEncontrado.get());

        if (clienteAtualizado == null) {
            return;
        }

        service.atualizar(
            id,
            clienteAtualizado.getNome(),
            clienteAtualizado.getCpf(),
            clienteAtualizado.getEmail(),
            clienteAtualizado.getTelefone()
        );

        mostrarMensagem("Alteracao", "Cliente alterado com sucesso");
    }

    private static void removerCliente(ClienteService service) {
        Long id = lerId("Digite o ID para remover:");

        if (id == null) {
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
            null,
            "Deseja remover o cliente ID " + id + "?",
            "Confirmar remocao",
            JOptionPane.YES_NO_OPTION
        );

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        if (service.remover(id)) {
            mostrarMensagem("Remocao", "Cliente removido com sucesso");
        } else {
            mostrarMensagem("Remocao", "Cliente nao encontrado");
        }
    }

    private static Cliente lerCliente(Long id, Cliente clienteAtual) {
        String nome = lerTexto("Nome:", clienteAtual == null ? "" : clienteAtual.getNome());
        if (nome == null) {
            return null;
        }

        String cpf = lerTexto("CPF:", clienteAtual == null ? "" : clienteAtual.getCpf());
        if (cpf == null) {
            return null;
        }

        String email = lerTexto("Email:", clienteAtual == null ? "" : clienteAtual.getEmail());
        if (email == null) {
            return null;
        }

        String telefone = lerTexto("Telefone:", clienteAtual == null ? "" : clienteAtual.getTelefone());
        if (telefone == null) {
            return null;
        }

        return new Cliente(id, nome, cpf, email, telefone);
    }

    private static Long lerId(String mensagem) {
        while (true) {
            String valor = JOptionPane.showInputDialog(null, mensagem, "ID", JOptionPane.QUESTION_MESSAGE);

            if (valor == null) {
                return null;
            }

            try {
                return Long.parseLong(valor.trim());
            } catch (NumberFormatException e) {
                mostrarMensagem("Erro", "Digite um numero valido para o ID");
            }
        }
    }

    private static String lerTexto(String mensagem, String valorInicial) {
        while (true) {
            String valor = (String) JOptionPane.showInputDialog(
                null,
                mensagem,
                "Dados do cliente",
                JOptionPane.QUESTION_MESSAGE,
                null,
                null,
                valorInicial
            );

            if (valor == null) {
                return null;
            }

            if (!valor.trim().isEmpty()) {
                return valor.trim();
            }

            mostrarMensagem("Erro", "Campo obrigatorio");
        }
    }

    private static void mostrarMensagem(String titulo, String mensagem) {
        JOptionPane.showMessageDialog(null, mensagem, titulo, JOptionPane.INFORMATION_MESSAGE);
    }
}
