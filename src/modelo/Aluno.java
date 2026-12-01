
package modelo;

public class Aluno extends Pessoa {
    private boolean ativo = true;
    private Instrutor instrutor;
    private Treino treino;
    private String objetivo;

    public Aluno(String nome, String cpf, int idade, String telefone) {
        super(nome, cpf, idade, telefone);
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public Instrutor getInstrutor() {
        return instrutor;
    }

    public void setInstrutor(Instrutor instrutor) {
        this.instrutor = instrutor;
    }

    public Treino getTreino() {
        return treino;
    }

    public void setTreino(Treino treino) {
        this.treino = treino;
    }

    @Override
    public void exibirDados() {
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Idade: " + getIdade());
        System.out.println("Telefone: " + getTelefone());
        System.out.println("Objetivo: " + objetivo);
        System.out.println("Status: " + (ativo ? "Ativo" : "Inativo"));

        if (instrutor != null) {
            System.out.println("Instrutor: " + instrutor.getNome());
            System.out.println("Especialidade: " + instrutor.getEspecialidade());
        } else {
            System.out.println("Instrutor: Nao definido");
        }

        if (treino != null) {
            treino.listarExercicios();
        } else {
            System.out.println("Treino: Ainda nao cadastrado");
        }
    }
}
