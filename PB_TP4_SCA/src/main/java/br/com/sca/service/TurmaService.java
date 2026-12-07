package br.com.sca.service;

import br.com.sca.models.Aluno;
import br.com.sca.models.Turma;
import br.com.sca.repository.AlunoRepository;
import br.com.sca.repository.TurmaRepository;
import java.util.List;

public class TurmaService {
    private final TurmaRepository turmaRepository;
    private final AlunoRepository alunoRepository;
    public TurmaService(TurmaRepository turmaRepository, AlunoRepository alunoRepository) {
        this.turmaRepository = turmaRepository;
        this.alunoRepository = alunoRepository;
    }
    public Turma cadastrar(int id, String nome) {
        if (id <= 0) throw new IllegalArgumentException("O ID da turma deve ser maior que zero.");
        if (nome == null || nome.trim().length() <= 2)
            throw new IllegalArgumentException("O nome da turma deve possuir mais de dois caracteres.");
        if (turmaRepository.buscarPorId(id).isPresent())
            throw new IllegalArgumentException("Já existe turma cadastrada com o ID " + id + ".");
        Turma turma = new Turma(id, nome.trim());
        turmaRepository.salvar(turma);
        return turma;
    }
    public List<Turma> listarTodas() { return turmaRepository.listarTodas(); }
    public Turma buscarPorId(int id) {
        return turmaRepository.buscarPorId(id).orElseThrow(() -> new IllegalArgumentException("Turma não encontrada: " + id));
    }
    public void matricularAluno(int idTurma, int idAluno) {
        Turma turma = buscarPorId(idTurma);
        Aluno aluno = alunoRepository.buscarPorId(idAluno)
                .orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado: " + idAluno));
        turma.matricular(aluno);
    }
    public void abrirTurma(int idTurma) { buscarPorId(idTurma).abrir(); }
    public List<Aluno> listarAlunosDaTurma(int idTurma) { return buscarPorId(idTurma).getAlunos(); }
    public List<Turma> listarTurmasDoAluno(int idAluno) {
        if (alunoRepository.buscarPorId(idAluno).isEmpty())
            throw new IllegalArgumentException("Aluno não encontrado: " + idAluno);
        return turmaRepository.listarTodas().stream()
                .filter(t -> t.getAlunos().stream().anyMatch(a -> a.getIdAluno() == idAluno)).toList();
    }
    public void excluirTurma(int idTurma) {
        Turma turma = buscarPorId(idTurma);
        if (turma.isAberta()) throw new IllegalStateException("Não é permitido excluir uma turma que já foi aberta.");
        turmaRepository.excluir(idTurma);
    }
}
