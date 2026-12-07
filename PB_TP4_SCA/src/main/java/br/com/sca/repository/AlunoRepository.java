package br.com.sca.repository;

import br.com.sca.models.Aluno;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class AlunoRepository {
    private final List<Aluno> alunos = new ArrayList<>();
    public void salvar(Aluno aluno) { alunos.add(aluno); }
    public List<Aluno> listarTodos() { return Collections.unmodifiableList(alunos); }
    public Optional<Aluno> buscarPorId(int id) {
        return alunos.stream().filter(a -> a.getIdAluno() == id).findFirst();
    }
    public boolean excluir(int id) { return alunos.removeIf(a -> a.getIdAluno() == id); }
}
