package br.edu.pucgoias.agenda;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class AgendaTeste {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final AgendaTelefonica AGENDA = new AgendaTelefonica();

    public static void main(String[] args) {
        System.out.println("Agenda Telefonica");
        System.out.println("=================");

        if (!AGENDA.testarConexao()) {
            System.out.println("Aviso: nao foi possivel conectar ao banco de dados.");
            System.out.println("Confira se o MySQL esta ativo e se o script database.sql foi executado.");
        }

        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            executarOpcao(opcao);
        } while (opcao != 6);

        System.out.println("Programa finalizado.");
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("1. Adicionar um novo contato");
        System.out.println("2. Remover um contato existente");
        System.out.println("3. Buscar um contato pelo nome");
        System.out.println("4. Atualizar um contato");
        System.out.println("5. Listar todos os contatos");
        System.out.println("6. Sair do programa");
        System.out.print("Escolha uma opcao: ");
    }

    private static int lerOpcao() {
        String entrada = SCANNER.nextLine();
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void executarOpcao(int opcao) {
        try {
            switch (opcao) {
                case 1:
                    adicionarContato();
                    break;
                case 2:
                    removerContato();
                    break;
                case 3:
                    buscarContato();
                    break;
                case 4:
                    atualizarContato();
                    break;
                case 5:
                    listarContatos();
                    break;
                case 6:
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
                    break;
            }
        } catch (AgendaException e) {
            System.out.println("Erro: " + e.getMessage());
            if (e.getCause() != null) {
                System.out.println("Detalhe tecnico: " + e.getCause().getMessage());
            }
        }
    }

    private static void adicionarContato() {
        Contato contato = lerContato();
        AGENDA.adicionarContato(contato);
        System.out.println("Contato adicionado com sucesso. ID gerado: " + contato.getId());
    }

    private static void removerContato() {
        String nome = lerCampo("Nome do contato que sera removido: ");
        boolean removido = AGENDA.removerContato(nome);
        if (removido) {
            System.out.println("Contato removido com sucesso.");
        } else {
            System.out.println("Contato nao encontrado.");
        }
    }

    private static void buscarContato() {
        String nome = lerCampo("Nome do contato que sera buscado: ");
        Optional<Contato> contato = AGENDA.buscarContato(nome);
        if (contato.isPresent()) {
            exibirContato(contato.get());
        } else {
            System.out.println("Contato nao encontrado.");
        }
    }

    private static void atualizarContato() {
        String nomeAtual = lerCampo("Nome atual do contato: ");
        System.out.println("Informe os novos dados do contato.");
        Contato contatoAtualizado = lerContato();
        boolean atualizado = AGENDA.atualizarContato(nomeAtual, contatoAtualizado);
        if (atualizado) {
            System.out.println("Contato atualizado com sucesso.");
        } else {
            System.out.println("Contato nao encontrado.");
        }
    }

    private static void listarContatos() {
        List<Contato> contatos = AGENDA.listarContatos();
        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato cadastrado.");
            return;
        }

        System.out.println("Contatos cadastrados:");
        contatos.forEach(AgendaTeste::exibirContato);
    }

    private static Contato lerContato() {
        String nome = lerCampo("Nome: ");
        String telefone = lerCampo("Telefone: ");
        String email = lerCampo("Email: ");
        return new Contato(nome, telefone, email);
    }

    private static String lerCampo(String mensagem) {
        System.out.print(mensagem);
        return SCANNER.nextLine();
    }

    private static void exibirContato(Contato contato) {
        System.out.println("----------------------------------------");
        System.out.println("ID: " + contato.getId());
        System.out.println("Nome: " + contato.getNome());
        System.out.println("Telefone: " + contato.getTelefone());
        System.out.println("Email: " + contato.getEmail());
    }
}
