package br.edu.ifgoiano.view;

import br.edu.ifgoiano.bo.EmprestimoBO;
import br.edu.ifgoiano.bo.LivroBO;
import br.edu.ifgoiano.controller.BibliotecaController;
import br.edu.ifgoiano.dao.EmprestimoDAO;
import br.edu.ifgoiano.dao.EmprestimoMemoryDAO;
import br.edu.ifgoiano.dao.LivroDAO;
import br.edu.ifgoiano.dao.LivroMemoryDAO;
import br.edu.ifgoiano.model.Emprestimo;
import br.edu.ifgoiano.model.Livro;

import java.util.List;
import java.util.Scanner;

public class MenuConsole {

    public static void main(String[] args) {
        LivroDAO livroDAO = new LivroMemoryDAO();
        EmprestimoDAO emprestimoDAO = new EmprestimoMemoryDAO();

        LivroBO livroBO = new LivroBO(livroDAO);
        EmprestimoBO emprestimoBO = new EmprestimoBO(livroDAO, emprestimoDAO);

        BibliotecaController controller = new BibliotecaController(livroBO, emprestimoBO);

        System.out.println("==========================================");
        System.out.println("  Sistema de Gestao de Biblioteca (SGB)  ");
        System.out.println("==========================================");

        try (Scanner scanner = new Scanner(System.in)) {
            int opcao;
            do {
                exibirMenu();
                System.out.print("Escolha uma opcao: ");
                opcao = lerInteiro(scanner);

                switch (opcao) {
                    case 1 -> cadastrarLivro(scanner, controller);
                    case 2 -> listarLivrosDisponiveis(controller);
                    case 3 -> listarTodosLivros(controller);
                    case 4 -> realizarEmprestimo(scanner, controller);
                    case 5 -> devolverLivro(scanner, controller);
                    case 6 -> listarEmprestimos(controller);
                    case 7 -> excluirLivro(scanner, controller);
                    case 0 -> System.out.println("\nEncerrando o sistema. Ate logo!");
                    default -> System.out.println("\nOpcao invalida! Tente novamente.");
                }
            } while (opcao != 0);
        }
    }

    private static void exibirMenu() {
        System.out.println("\n------------------------------------------");
        System.out.println("  MENU PRINCIPAL");
        System.out.println("------------------------------------------");
        System.out.println("  1. Cadastrar Livro");
        System.out.println("  2. Listar Livros Disponiveis");
        System.out.println("  3. Listar Todos os Livros");
        System.out.println("  4. Realizar Emprestimo");
        System.out.println("  5. Devolver Livro");
        System.out.println("  6. Listar Emprestimos Ativos");
        System.out.println("  7. Excluir Livro");
        System.out.println("  0. Sair");
        System.out.println("------------------------------------------");
    }

    private static void cadastrarLivro(Scanner scanner, BibliotecaController controller) {
        System.out.println("\n--- Cadastrar Livro ---");
        System.out.print("Titulo: ");
        String titulo = scanner.nextLine();
        System.out.print("Autor: ");
        String autor = scanner.nextLine();
        String resultado = controller.cadastrarLivro(titulo, autor);
        System.out.println("\n" + resultado);
    }

    private static void listarLivrosDisponiveis(BibliotecaController controller) {
        System.out.println("\n--- Livros Disponiveis ---");
        List<Livro> livros = controller.listarLivrosDisponiveis();
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro disponivel no momento.");
        } else {
            livros.forEach(System.out::println);
        }
    }

    private static void listarTodosLivros(BibliotecaController controller) {
        System.out.println("\n--- Todos os Livros ---");
        List<Livro> livros = controller.listarTodosLivros();
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
        } else {
            livros.forEach(System.out::println);
        }
    }

    private static void realizarEmprestimo(Scanner scanner, BibliotecaController controller) {
        System.out.println("\n--- Realizar Emprestimo ---");
        System.out.print("ID do Livro: ");
        int idLivro = lerInteiro(scanner);
        System.out.print("Nome do Leitor: ");
        String nomeLeitor = scanner.nextLine();
        String resultado = controller.realizarEmprestimo(idLivro, nomeLeitor);
        System.out.println("\n" + resultado);
    }

    private static void devolverLivro(Scanner scanner, BibliotecaController controller) {
        System.out.println("\n--- Devolver Livro ---");
        System.out.print("ID do Livro a devolver: ");
        int idLivro = lerInteiro(scanner);
        String resultado = controller.devolverLivro(idLivro);
        System.out.println("\n" + resultado);
    }

    private static void listarEmprestimos(BibliotecaController controller) {
        System.out.println("\n--- Emprestimos Ativos ---");
        List<Emprestimo> emprestimos = controller.listarEmprestimos();
        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum emprestimo ativo.");
        } else {
            emprestimos.forEach(System.out::println);
        }
    }

    private static void excluirLivro(Scanner scanner, BibliotecaController controller) {
        System.out.println("\n--- Excluir Livro ---");
        System.out.print("ID do Livro a excluir: ");
        int id = lerInteiro(scanner);
        String resultado = controller.excluirLivro(id);
        System.out.println("\n" + resultado);
    }

    private static int lerInteiro(Scanner scanner) {
        while (true) {
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.print("Entrada invalida. Digite um numero: ");
            }
        }
    }
}
