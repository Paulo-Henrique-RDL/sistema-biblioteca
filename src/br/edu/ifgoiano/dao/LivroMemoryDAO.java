package br.edu.ifgoiano.dao;

import br.edu.ifgoiano.model.Livro;
import java.util.ArrayList;
import java.util.List;

public class LivroMemoryDAO implements LivroDAO {

    private static final List<Livro> dados = new ArrayList<>();
    private static int proximoId = 1;

    @Override
    public void salvar(Livro livro) {
        livro.setId(proximoId++);
        dados.add(livro);
    }

    @Override
    public Livro buscarPorId(int id) {
        return dados.stream()
                .filter(l -> l.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Livro> listarTodos() {
        return new ArrayList<>(dados);
    }

    @Override
    public void atualizar(Livro livro) {
        for (int i = 0; i < dados.size(); i++) {
            if (dados.get(i).getId() == livro.getId()) {
                dados.set(i, livro);
                return;
            }
        }
    }

    @Override
    public void deletar(int id) {
        dados.removeIf(l -> l.getId() == id);
    }
}
