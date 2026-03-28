package br.edu.ifgoiano.dao;

import br.edu.ifgoiano.model.Emprestimo;
import java.util.ArrayList;
import java.util.List;

public class EmprestimoMemoryDAO implements EmprestimoDAO {

    private static final List<Emprestimo> dados = new ArrayList<>();
    private static int proximoId = 1;

    @Override
    public void salvar(Emprestimo emprestimo) {
        emprestimo.setId(proximoId++);
        dados.add(emprestimo);
    }

    @Override
    public Emprestimo buscarPorId(int id) {
        return dados.stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Emprestimo buscarAtivoporIdLivro(int idLivro) {
        return dados.stream()
                .filter(e -> e.getIdLivro() == idLivro)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Emprestimo> listarTodos() {
        return new ArrayList<>(dados);
    }

    @Override
    public void deletar(int id) {
        dados.removeIf(e -> e.getId() == id);
    }
}
