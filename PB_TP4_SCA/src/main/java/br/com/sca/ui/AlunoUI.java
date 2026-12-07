package br.com.sca.ui;

import br.com.sca.models.Aluno;
import br.com.sca.models.Turma;
import br.com.sca.service.AlunoService;
import br.com.sca.service.TurmaService;

public class AlunoUI {
    private final AlunoService alunoService;
    private final TurmaService turmaService;
    public AlunoUI(AlunoService alunoService, TurmaService turmaService) {
        this.alunoService = alunoService;
        this.turmaService = turmaService;
    }
    public Aluno cadastrarAluno(int id, String nome) {
        try {
            Aluno aluno = alunoService.cadastrar(id, nome);
            System.out.println("Aluno cadastrado: " + aluno);
            return aluno;
        } catch (RuntimeException e) {
            System.out.println("ERRO ao cadastrar aluno: " + e.getMessage());
            return null;
        }
    }
    public void exibirAlunos() {
        System.out.println("\n--- ALUNOS CADASTRADOS ---");
        alunoService.listarTodos().forEach(System.out::println);
    }
    public void exibirTurmasDoAluno(int idAluno) {
        try {
            System.out.println("\n--- TURMAS DO ALUNO " + idAluno + " ---");
            for (Turma turma : turmaService.listarTurmasDoAluno(idAluno)) System.out.println(turma);
        } catch (RuntimeException e) {
            System.out.println("ERRO ao consultar turmas do aluno: " + e.getMessage());
        }
    }
}
