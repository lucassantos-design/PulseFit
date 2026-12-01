
package ui;

import modelo.Aluno;
import modelo.Exercicio;
import modelo.Instrutor;
import modelo.Matricula;
import modelo.Pagamento;
import modelo.Plano;
import modelo.Treino;
import servico.AlunoService;
import servico.InstrutorService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AlunoService alunoService = new AlunoService();
        InstrutorService instrutorService = new InstrutorService();

        List<Plano> planos = new ArrayList<>();
        List<Matricula> matriculas = new ArrayList<>();
        List<Pagamento> pagamentos = new ArrayList<>();

        int idPlano = 1;
        int idMatricula = 1;
        int idTreino = 1;
        int idExercicio = 1;
        int idPagamento = 1;

        instrutorService.cadastrarInstrutor(
                new Instrutor("Carlos", "111", 35, "99999-1111", "Musculacao"));

        instrutorService.cadastrarInstrutor(
                new Instrutor("Mariana", "222", 29, "99999-2222", "Funcional"));

        instrutorService.cadastrarInstrutor(
                new Instrutor("Roberto", "333", 40, "99999-3333", "Cardio"));

        instrutorService.cadastrarInstrutor(
                new Instrutor("Fernanda", "444", 32, "99999-4444", "Qualidade de vida"));

        int opcao;

        do {

            System.out.println("\n===== PULSEFIT =====");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Consultar aluno");
            System.out.println("4 - Atualizar cadastro");
            System.out.println("5 - Listar instrutores");
            System.out.println("6 - Listar alunos por instrutor");
            System.out.println("7 - Gerar treino");
            System.out.println("8 - Exibir dados do aluno");
            System.out.println("9 - Cadastrar plano");
            System.out.println("10 - Listar planos");
            System.out.println("11 - Realizar matricula");
            System.out.println("12 - Listar matriculas");
            System.out.println("13 - Cancelar matricula");
            System.out.println("14 - Relatorio por situacao");
            System.out.println("15 - Registrar pagamento");
            System.out.println("16 - Listar pagamentos");
            System.out.println("17 - Confirmar pagamento");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();

                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();

                    System.out.println("\nQual o Objetivo do Aluno? :");
                    System.out.println("1 - Hipertrofia");
                    System.out.println("2 - Emagrecimento");
                    System.out.println("3 - Condicionamento fisico");
                    System.out.println("4 - Saude e qualidade de vida");
                    System.out.print("Opcao: ");

                    int opcaoObjetivo = sc.nextInt();
                    sc.nextLine();

                    String objetivoAluno = null;
                    String especialidade = null;

                    switch (opcaoObjetivo) {
                        case 1:
                            objetivoAluno = "Hipertrofia";
                            especialidade = "Musculacao";
                            break;

                        case 2:
                            objetivoAluno = "Emagrecimento";
                            especialidade = "Funcional";
                            break;

                        case 3:
                            objetivoAluno = "Condicionamento fisico";
                            especialidade = "Cardio";
                            break;

                        case 4:
                            objetivoAluno = "Saude e qualidade de vida";
                            especialidade = "Qualidade de vida";
                            break;

                        default:
                            System.out.println("Objetivo invalido.");
                            break;
                    }

                    if (objetivoAluno != null) {

                        Aluno aluno = new Aluno(nome, cpf, idade, telefone);
                        aluno.setObjetivo(objetivoAluno);

                        alunoService.cadastrarAluno(aluno);

                        Aluno alunoCadastrado = alunoService.buscarAluno(cpf);

                        if (alunoCadastrado != null) {

                            Instrutor instrutorEncontrado =
                                    instrutorService.buscarPorEspecialidade(especialidade);

                            if (instrutorEncontrado != null) {
                                alunoService.associarInstrutor(cpf, instrutorEncontrado);
                                System.out.println("Instrutor associado automaticamente!");
                                System.out.println("Instrutor: " + instrutorEncontrado.getNome());
                            }
                        }
                    }

                    break;

                case 2:
                    alunoService.listarAlunos();
                    break;

                case 3:
                    System.out.print("Digite o CPF do aluno: ");
                    cpf = sc.nextLine();

                    Aluno alunoConsulta = alunoService.buscarAluno(cpf);

                    if (alunoConsulta != null) {
                        alunoConsulta.exibirDados();
                    } else {
                        System.out.println("Aluno nao encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("CPF do aluno: ");
                    cpf = sc.nextLine();

                    System.out.print("Novo telefone: ");
                    telefone = sc.nextLine();

                    alunoService.atualizarAluno(cpf, telefone);
                    break;

                case 5:
                    System.out.print("CPF do aluno: ");
                    cpf = sc.nextLine();

                    alunoService.desativarAluno(cpf);
                    break;

                case 6:
                    instrutorService.listarInstrutores();
                    break;

                case 7:
                    System.out.print("CPF do instrutor: ");
                    String cpfInstrutor = sc.nextLine();

                    alunoService.listarAlunosPorInstrutor(cpfInstrutor);
                    break;

                case 8:
                    System.out.print("CPF do aluno: ");
                    cpf = sc.nextLine();

                    Aluno alunoTreino = alunoService.buscarAluno(cpf);

                    if (alunoTreino == null) {
                        System.out.println("Aluno nao encontrado.");
                        break;
                    }

                    System.out.print("Nome do treino: ");
                    String nomeTreino = sc.nextLine();

                    System.out.print("Objetivo do treino: ");
                    String objetivoTreino = sc.nextLine();

                    Treino treino = new Treino(
                            idTreino++, 0, nomeTreino, objetivoTreino);

                    System.out.print("Quantidade de exercicios: ");
                    int quantidade = sc.nextInt();
                    sc.nextLine();

                    for (int i = 0; i < quantidade; i++) {

                        System.out.println("Exercicio " + (i + 1));

                        System.out.print("Nome: ");
                        String nomeExercicio = sc.nextLine();

                        System.out.print("Series: ");
                        int series = sc.nextInt();

                        System.out.print("Repeticoes: ");
                        int repeticoes = sc.nextInt();

                        System.out.print("Carga em kg: ");
                        double carga = sc.nextDouble();
                        sc.nextLine();

                        Exercicio exercicio = new Exercicio(
                                idExercicio++,
                                nomeExercicio,
                                series,
                                repeticoes,
                                carga);

                        treino.adicionarExercicio(exercicio);
                    }

                    alunoService.gerarTreino(cpf, treino);
                    break;

                case 9:
                    System.out.print("CPF do aluno: ");
                    cpf = sc.nextLine();

                    Aluno alunoDados = alunoService.buscarAluno(cpf);

                    if (alunoDados != null) {
                        alunoDados.exibirDados();
                    } else {
                        System.out.println("Aluno nao encontrado.");
                    }
                    break;

                case 10:
                    System.out.print("Nome do plano: ");
                    String nomePlano = sc.nextLine();

                    System.out.print("Valor do plano: ");
                    double valor = sc.nextDouble();

                    System.out.print("Duracao em meses: ");
                    int duracao = sc.nextInt();
                    sc.nextLine();

                    try {
                        Plano plano = new Plano(
                                idPlano++, nomePlano, valor, duracao);

                        planos.add(plano);
                        System.out.println("Plano cadastrado com sucesso!");

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 11:
                    if (planos.isEmpty()) {
                        System.out.println("Nenhum plano cadastrado.");
                    } else {
                        for (Plano plano : planos) {
                            System.out.println(plano);
                        }
                    }
                    break;

                case 12:
                    System.out.print("CPF do aluno: ");
                    cpf = sc.nextLine();

                    Aluno alunoMatricula = alunoService.buscarAluno(cpf);

                    if (alunoMatricula == null || !alunoMatricula.isAtivo()) {
                        System.out.println("Aluno nao encontrado ou inativo.");
                        break;
                    }

                    if (planos.isEmpty()) {
                        System.out.println("Cadastre um plano primeiro.");
                        break;
                    }

                    for (Plano plano : planos) {
                        System.out.println(plano);
                    }

                    System.out.print("ID do plano: ");
                    int idEscolhido = sc.nextInt();
                    sc.nextLine();

                    Plano planoEscolhido = null;

                    for (Plano plano : planos) {
                        if (plano.getId() == idEscolhido) {
                            planoEscolhido = plano;
                            break;
                        }
                    }

                    if (planoEscolhido == null) {
                        System.out.println("Plano nao encontrado.");
                        break;
                    }

                    try {
                        Matricula matricula = new Matricula(
                                idMatricula++, alunoMatricula, planoEscolhido);

                        matriculas.add(matricula);
                        System.out.println("Matricula realizada com sucesso!");

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 13:
                    if (matriculas.isEmpty()) {
                        System.out.println("Nenhuma matricula cadastrada.");
                    } else {
                        for (Matricula matricula : matriculas) {
                            System.out.println(matricula);
                        }
                    }
                    break;

                case 14:
                    System.out.print("ID da matricula: ");
                    int idCancelar = sc.nextInt();
                    sc.nextLine();

                    boolean cancelada = false;

                    for (Matricula matricula : matriculas) {
                        if (matricula.getId() == idCancelar) {
                            matricula.cancelar();
                            cancelada = true;
                            System.out.println("Operacao de cancelamento realizada.");
                            break;
                        }
                    }

                    if (!cancelada) {
                        System.out.println("Matricula nao encontrada.");
                    }
                    break;

                case 15:
                    int ativas = 0;
                    int canceladas = 0;
                    int vencidas = 0;

                    for (Matricula matricula : matriculas) {
                        String status = matricula.getStatus();

                        if (status.equals("Ativa")) {
                            ativas++;
                        } else if (status.equals("Cancelada")) {
                            canceladas++;
                        } else if (status.equals("Vencida")) {
                            vencidas++;
                        }
                    }

                    System.out.println("Matriculas ativas: " + ativas);
                    System.out.println("Matriculas canceladas: " + canceladas);
                    System.out.println("Matriculas vencidas: " + vencidas);
                    break;

                case 16:
                    System.out.print("ID da matricula: ");
                    int idMatriculaPagamento = sc.nextInt();
                    sc.nextLine();

                    Matricula matriculaPagamento = null;

                    for (Matricula matricula : matriculas) {
                        if (matricula.getId() == idMatriculaPagamento) {
                            matriculaPagamento = matricula;
                            break;
                        }
                    }

                    if (matriculaPagamento == null ||
                            !matriculaPagamento.getStatus().equals("Ativa")) {
                        System.out.println("Matricula nao encontrada ou inativa.");
                        break;
                    }

                    System.out.print("Desconto em porcentagem: ");
                    double desconto = sc.nextDouble();
                    sc.nextLine();

                    try {
                        Pagamento pagamento = new Pagamento(
                                idPagamento++,
                                matriculaPagamento.getId(),
                                matriculaPagamento.getPlano().getValor(),
                                desconto,
                                LocalDate.now());

                        pagamentos.add(pagamento);

                        System.out.println("Pagamento registrado com sucesso!");
                        pagamento.exibirDados();

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 17:
                    if (pagamentos.isEmpty()) {
                        System.out.println("Nenhum pagamento registrado.");
                    } else {
                        for (Pagamento pagamento : pagamentos) {
                            pagamento.exibirDados();
                        }
                    }
                    break;

                case 18:
                    System.out.print("ID do pagamento: ");
                    int idConfirmar = sc.nextInt();
                    sc.nextLine();

                    boolean encontrado = false;

                    for (Pagamento pagamento : pagamentos) {
                        if (pagamento.getId() == idConfirmar) {
                            pagamento.confirmarPagamento();
                            encontrado = true;
                            System.out.println("Pagamento confirmado.");
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Pagamento nao encontrado.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o PulseFit...");
                    break;

                default:
                    System.out.println("Opcao invalida.");
            }

        } while (opcao != 0);

        sc.close();
    }
}
