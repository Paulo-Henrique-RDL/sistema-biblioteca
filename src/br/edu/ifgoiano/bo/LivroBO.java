package br.edu.ifgoiano.bo;

import br.edu.ifgoiano.dao.LivroDAO;
import br.edu.ifgoiano.model.Livro;
import java.util.List;
import java.util.stream.Collectors;

public class LivroBO {

    private final LivroDAO livroDAO;

    public LivroBO(LivroDAO livroDAO) {
        this.livroDAO = livroDAO;
    }

    public void cadastrar(String titulo, String autor) throws Exception {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new Exception("O titulo do livro nao pode ser vazio!");
        }
        if (autor == null || autor.trim().isEmpty()) {
            throw new Exception("O autor do livro nao pode ser vazio!");
        }
        Livro livro = new Livro(titulo.trim(), autor.trim());
        livroDAO.salvar(livro);
    }

    public List<Livro> listarDisponiveis() {
        return livroDAO.listarTodos().stream()
                .filter(Livro::isDisponivel)
                .collect(Collectors.toList());
    }

    public List<Livro> listarTodos() {
        return livroDAO.listarTodos();
    }

    public void excluir(int id) throws Exception {
        Livro livro = livroDAO.buscarPorId(id);
        if (livro == null) {
            throw new Exception("Livro nao encontrado!");
        }
        if (!livro.isDisponivel()) {
            throw new Exception("Nao e possivel excluir o livro \"" + livro.getTitulo()
                    + "\" pois ele esta atualmente emprestado!");
        }
        livroDAO.deletar(id);
    }
}
