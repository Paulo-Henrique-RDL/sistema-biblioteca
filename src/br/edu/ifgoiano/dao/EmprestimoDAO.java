package br.edu.ifgoiano.dao;

import br.edu.ifgoiano.model.Emprestimo;
import java.util.List;

public interface EmprestimoDAO {
    void salvar(Emprestimo emprestimo);
    Emprestimo buscarPorId(int id);
    Emprestimo buscarAtivoporIdLivro(int idLivro);
    List<Emprestimo> listarTodos();
    void deletar(int id);
}
