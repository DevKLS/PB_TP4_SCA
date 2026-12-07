package br.com.sca.ui;

import br.com.sca.models.Aluno;
import br.com.sca.models.Turma;
import br.com.sca.service.TurmaService;

public class TurmaUI {
    private final TurmaService turmaService;
    public TurmaUI(TurmaService turmaService) { this.turmaService = turmaService; }
    public Turma cadastrarTurma(int id, String nome) {
        try {
            Turma turma = turmaService.cadastrar(id, nome);
            System.out.println("Turma cadastrada: " + turma);
            return turma;
        } catch (RuntimeException e) {
            System.out.println("ERRO ao cadastrar turma: " + e.getMessage());
            return null;
        }
    }
    public void exibirTurmas() {
        System.out.println("\n--- TURMAS CADASTRADAS ---");
        turmaService.listarTodas().forEach(System.out::println);
    }
    public void matricularAluno(int idTurma, int idAluno) {
        try {
            turmaService.matricularAluno(idTurma, idAluno);
            System.out.println("Aluno " + idAluno + " matriculado na turma " + idTurma + ".");
        } catch (RuntimeException e) { System.out.println("ERRO ao matricular aluno: " + e.getMessage()); }
    }
    public void abrirTurma(int idTurma) {
        try {
            turmaService.abrirTurma(idTurma);
            System.out.println("Turma " + idTurma + " aberta com sucesso.");
        } catch (RuntimeException e) { System.out.println("ERRO ao abrir turma: " + e.getMessage()); }
    }
    public void exibirPauta(int idTurma) {
        try {
            System.out.println("\n--- PAUTA DA TURMA " + idTurma + " ---");
            for (Aluno aluno : turmaService.listarAlunosDaTurma(idTurma)) System.out.println(aluno);
        } catch (RuntimeException e) { System.out.println("ERRO ao exibir pauta: " + e.getMessage()); }
    }
    public void excluirTurma(int idTurma) {
        try {
            turmaService.excluirTurma(idTurma);
            System.out.println("Turma " + idTurma + " excluída com sucesso.");
        } catch (RuntimeException e) { System.out.println("ERRO ao excluir turma: " + e.getMessage()); }
    }
}
