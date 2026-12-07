
package br.com.sca;

import br.com.sca.repository.AlunoRepository;
import br.com.sca.repository.TurmaRepository;
import br.com.sca.service.AlunoService;
import br.com.sca.service.TurmaService;
import br.com.sca.ui.AlunoUI;
import br.com.sca.ui.TurmaUI;

public class Main {

    public static void main(String[] args) {

        // Injeção de dependências por construtor.
        AlunoRepository alunoRepository = new AlunoRepository();
        TurmaRepository turmaRepository = new TurmaRepository();

        AlunoService alunoService = new AlunoService(alunoRepository);
        TurmaService turmaService = new TurmaService(
                turmaRepository, alunoRepository
        );

        AlunoUI alunoUI = new AlunoUI(alunoService, turmaService);
        TurmaUI turmaUI = new TurmaUI(turmaService);

        System.out.println("==========================================");
        System.out.println(" SISTEMA DE CONTROLE ACADEMICO - TP4");
        System.out.println("==========================================");


        System.out.println("\n### CADASTRO DE ALUNOS ###");

        alunoUI.cadastrarAluno(1, "Wagner França");
        alunoUI.cadastrarAluno(2, "Bruno Lima");
        alunoUI.cadastrarAluno(3, "Sineia Dos Santos");
        alunoUI.cadastrarAluno(4, "Diego Alves");
        alunoUI.cadastrarAluno(5, "Luan Silva");
        alunoUI.cadastrarAluno(6, "Danilo Oliveira");

        // Testes de validação de alunos
        alunoUI.cadastrarAluno(1, "Aluno Duplicado");
        alunoUI.cadastrarAluno(0, "ID Invalido");
        alunoUI.cadastrarAluno(7, "Jo");

        alunoUI.exibirAlunos();


        System.out.println("\n### CADASTRO DE TURMAS ###");

        turmaUI.cadastrarTurma(101, "Programacao Java");
        turmaUI.cadastrarTurma(102, "Banco de Dados");
        turmaUI.cadastrarTurma(103, "Turma Pequena");

        // Testes de validação de turmas
        turmaUI.cadastrarTurma(101, "Turma Duplicada");
        turmaUI.cadastrarTurma(0, "ID Invalido");
        turmaUI.cadastrarTurma(104, "TI"); // Nome inválido

        turmaUI.exibirTurmas();


        System.out.println("\n### MATRICULAS NA TURMA 101 ###");

        turmaUI.matricularAluno(101, 1);
        turmaUI.matricularAluno(101, 2);
        turmaUI.matricularAluno(101, 3);
        turmaUI.matricularAluno(101, 4);
        turmaUI.matricularAluno(101, 5);

        // Teste do limite máximo de alunos
        turmaUI.matricularAluno(101, 6);

        // Teste de matrícula duplicada
        turmaUI.matricularAluno(101, 1);


        alunoUI.exibirTurmasDoAluno(1);

        turmaUI.exibirPauta(101);
        turmaUI.exibirTurmas();


        System.out.println("\n### ABERTURA DE TURMAS ###");

        turmaUI.abrirTurma(101); // Sucesso: possui cinco alunos

        turmaUI.matricularAluno(103, 1);
        turmaUI.abrirTurma(103); // Falha: possui somente um aluno


        System.out.println("\n### EXCLUSAO DE TURMAS ###");

        turmaUI.excluirTurma(101); // Falha: turma já aberta

        turmaUI.excluirTurma(102); // Sucesso: turma não aberta


        System.out.println("\n### ESTADO FINAL DO SISTEMA ###");

        alunoUI.exibirAlunos();
        turmaUI.exibirTurmas();
        turmaUI.exibirPauta(101);

        System.out.println("\n==========================================");
        System.out.println(" FIM DOS TESTES DO TP4");
        System.out.println("==========================================");
    }
}
