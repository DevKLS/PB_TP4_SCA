package br.com.sca.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Turma {
    private final int idTurma;
    private final String nome;
    private final List<Aluno> alunos;
    private boolean aberta;

    public Turma(int idTurma, String nome) {
        this.idTurma = idTurma;
        this.nome = nome;
        this.alunos = new ArrayList<>();
        this.aberta = false;
    }
    public int getIdTurma() { return idTurma; }
    public String getNome() { return nome; }
    public List<Aluno> getAlunos() { return Collections.unmodifiableList(alunos); }
    public boolean isAberta() { return aberta; }

    public void matricular(Aluno aluno) {
        if (aluno == null) throw new IllegalArgumentException("O aluno não pode ser nulo.");
        if (aberta) throw new IllegalStateException("Não é possível matricular em turma já aberta.");
        if (alunos.stream().anyMatch(a -> a.getIdAluno() == aluno.getIdAluno()))
            throw new IllegalArgumentException("Este aluno já está matriculado nesta turma.");
        if (alunos.size() >= 5) throw new IllegalStateException("A turma não pode ter mais de 5 alunos.");
        alunos.add(aluno);
    }
    public void abrir() {
        if (alunos.size() < 2) throw new IllegalStateException("A turma precisa ter no mínimo 2 alunos para ser aberta.");
        aberta = true;
    }
    @Override public String toString() {
        return "Turma{idTurma=" + idTurma + ", nome='" + nome + "', quantidadeAlunos=" + alunos.size() + ", aberta=" + aberta + "}";
    }
}
