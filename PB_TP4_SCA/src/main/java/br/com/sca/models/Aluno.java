package br.com.sca.models;

public class Aluno {
    private final int idAluno;
    private final String nome;

    public Aluno(int idAluno, String nome) {
        this.idAluno = idAluno;
        this.nome = nome;
    }
    public int getIdAluno() { return idAluno; }
    public String getNome() { return nome; }
    @Override public String toString() {
        return "Aluno{idAluno=" + idAluno + ", nome='" + nome + "'}";
    }
}
