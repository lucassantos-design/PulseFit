
package servico;

import modelo.Aluno;
import modelo.Instrutor;
import modelo.Treino;

import java.util.ArrayList;
import java.util.List;

public class AlunoService {

    private List<Aluno> alunos = new ArrayList<>();

    public boolean cadastrarAluno(Aluno aluno) {

        if (aluno == null) {
            System.out.println("Aluno invalido.");
            return false;
        }

        if (aluno.getIdade() <= 0) {
            System.out.println("A idade deve ser maior que zero.");
            return false;
        }

        if (buscarAluno(aluno.getCpf()) != null) {
            System.out.println("Ja existe um aluno cadastrado com esse CPF.");
            return false;
        }

        alunos.add(aluno);
        System.out.println("Aluno cadastrado com sucesso!");
        return true;
    }

    public void listarAlunos() {

        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        for (Aluno aluno : alunos) {
            aluno.exibirDados();
            System.out.println("----------------------");
        }
    }

    public Aluno buscarAluno(String cpf) {

        for (Aluno aluno : alunos) {
            if (aluno.getCpf().equals(cpf)) {
                return aluno;
            }
        }

        return null;
    }

    public void desativarAluno(String cpf) {

        Aluno aluno = buscarAluno(cpf);

        if (aluno == null) {
            System.out.println("Aluno nao encontrado.");
            return;
        }

        aluno.setAtivo(false);
        System.out.println("Aluno desativado com sucesso.");
    }

    public void atualizarAluno(String cpf, String novoTelefone) {

        Aluno aluno = buscarAluno(cpf);

        if (aluno == null) {
            System.out.println("Aluno nao encontrado.");
            return;
        }

        aluno.setTelefone(novoTelefone);
        System.out.println("Telefone atualizado com sucesso.");
    }

    public void associarInstrutor(String cpfAluno, Instrutor instrutor) {

        Aluno aluno = buscarAluno(cpfAluno);

        if (aluno == null || instrutor == null) {
            System.out.println("Aluno ou instrutor invalido.");
            return;
        }

        aluno.setInstrutor(instrutor);
        System.out.println("Instrutor associado com sucesso.");
    }

    public void listarAlunosPorInstrutor(String cpfInstrutor) {

        boolean encontrou = false;

        for (Aluno aluno : alunos) {
            if (aluno.getInstrutor() != null &&
                    aluno.getInstrutor().getCpf().equals(cpfInstrutor)) {

                aluno.exibirDados();
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum aluno encontrado para esse instrutor.");
        }
    }

    public void gerarTreino(String cpf, Treino treino) {

        Aluno aluno = buscarAluno(cpf);

        if (aluno == null || treino == null) {
            System.out.println("Aluno ou treino invalido.");
            return;
        }

        aluno.setTreino(treino);
        System.out.println("Treino cadastrado com sucesso!");
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }
}
