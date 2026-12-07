package br.com.sca.service;

import br.com.sca.models.Aluno;
import br.com.sca.repository.AlunoRepository;
import java.util.List;

public class AlunoService {
    private final AlunoRepository repository;
    public AlunoService(AlunoRepository repository) { this.repository = repository; }

    public Aluno cadastrar(int id, String nome) {
        if (id <= 0) throw new IllegalArgumentException("O ID do aluno deve ser maior que zero.");
        if (nome == null || nome.trim().length() <= 2)
            throw new IllegalArgumentException("O nome do aluno deve possuir mais de dois caracteres.");
        if (repository.buscarPorId(id).isPresent())
            throw new IllegalArgumentException("Já existe aluno cadastrado com o ID " + id + ".");
        Aluno aluno = new Aluno(id, nome.trim());
        repository.salvar(aluno);
        return aluno;
    }
    public List<Aluno> listarTodos() { return repository.listarTodos(); }
    public Aluno buscarPorId(int id) {
        return repository.buscarPorId(id).orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado: " + id));
    }
    public void excluir(int id) {
        if (!repository.excluir(id)) throw new IllegalArgumentException("Aluno não encontrado para exclusão: " + id);
    }
}
