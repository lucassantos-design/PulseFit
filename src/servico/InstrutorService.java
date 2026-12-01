
package servico;

import modelo.Instrutor;

import java.util.ArrayList;
import java.util.List;

public class InstrutorService {
    private List<Instrutor> instrutores = new ArrayList<>();

    public void cadastrarInstrutor(Instrutor instrutor) {
        if (instrutor == null) {
            System.out.println("Instrutor invalido.");
            return;
        }

        if (buscarInstrutor(instrutor.getCpf()) != null) {
            System.out.println("Ja existe um instrutor com esse CPF.");
            return;
        }

        instrutores.add(instrutor);
        System.out.println("Instrutor cadastrado com sucesso!");
    }

    public void listarInstrutores() {
        if (instrutores.isEmpty()) {
            System.out.println("Nenhum instrutor cadastrado.");
            return;
        }

        for (Instrutor instrutor : instrutores) {
            instrutor.exibirDados();
            System.out.println("----------------------");
        }
    }

    public Instrutor buscarInstrutor(String cpf) {
        for (Instrutor instrutor : instrutores) {
            if (instrutor.getCpf().equals(cpf)) {
                return instrutor;
            }
        }

        return null;
    }

    public Instrutor buscarPorEspecialidade(String especialidade) {
        for (Instrutor instrutor : instrutores) {
            if (instrutor.getEspecialidade().equalsIgnoreCase(especialidade)) {
                return instrutor;
            }
        }

        return null;
    }

    public void removerInstrutor(String cpf) {
        Instrutor instrutor = buscarInstrutor(cpf);

        if (instrutor == null) {
            System.out.println("Instrutor nao encontrado.");
            return;
        }

        instrutores.remove(instrutor);
        System.out.println("Instrutor removido com sucesso.");
    }

    public List<Instrutor> getInstrutores() {
        return instrutores;
    }
}
