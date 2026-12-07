package br.com.sca.repository;

import br.com.sca.models.Turma;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class TurmaRepository {
    private final List<Turma> turmas = new ArrayList<>();
    public void salvar(Turma turma) { turmas.add(turma); }
    public List<Turma> listarTodas() { return Collections.unmodifiableList(turmas); }
    public Optional<Turma> buscarPorId(int id) {
        return turmas.stream().filter(t -> t.getIdTurma() == id).findFirst();
    }
    public boolean excluir(int id) { return turmas.removeIf(t -> t.getIdTurma() == id); }
}
