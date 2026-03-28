package br.edu.ifgoiano.bo;

import br.edu.ifgoiano.dao.EmprestimoDAO;
import br.edu.ifgoiano.dao.LivroDAO;
import br.edu.ifgoiano.model.Emprestimo;
import br.edu.ifgoiano.model.Livro;
import java.util.List;

public class EmprestimoBO {

    private final LivroDAO livroDAO;
    private final EmprestimoDAO emprestimoDAO;

    public EmprestimoBO(LivroDAO livroDAO, EmprestimoDAO emprestimoDAO) {
        this.livroDAO = livroDAO;
        this.emprestimoDAO = emprestimoDAO;
    }

    public void realizarEmprestimo(int idLivro, String nomeLeitor) throws Exception {
        if (nomeLeitor == null || nomeLeitor.trim().isEmpty()) {
            throw new Exception("O nome do leitor nao pode ser vazio!");
        }

        Livro livro = livroDAO.buscarPorId(idLivro);

        if (livro == null) {
            throw new Exception("Livro nao encontrado!");
        }
        if (!livro.isDisponivel()) {
            throw new Exception("Este livro ja esta emprestado!");
        }

        livro.setDisponivel(false);
        livroDAO.atualizar(livro);

        Emprestimo emprestimo = new Emprestimo(idLivro, nomeLeitor.trim());
        emprestimoDAO.salvar(emprestimo);
    }

    public void devolverLivro(int idLivro) throws Exception {
        Livro livro = livroDAO.buscarPorId(idLivro);

        if (livro == null) {
            throw new Exception("Livro nao encontrado!");
        }
        if (livro.isDisponivel()) {
            throw new Exception("Este livro nao esta emprestado!");
        }

        Emprestimo emprestimo = emprestimoDAO.buscarAtivoporIdLivro(idLivro);
        if (emprestimo != null) {
            emprestimoDAO.deletar(emprestimo.getId());
        }

        livro.setDisponivel(true);
        livroDAO.atualizar(livro);
    }

    public List<Emprestimo> listarEmprestimos() {
        return emprestimoDAO.listarTodos();
    }
}
