package modelo;

public class Instrutor extends Pessoa {
    private String especialidade;

    public Instrutor(String nome, String cpf, int idade, String telefone,
                     String especialidade) {
        super(nome, cpf, idade, telefone);
        this.especialidade = especialidade;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    @Override
    public void exibirDados() {
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Idade: " + getIdade());
        System.out.println("Telefone: " + getTelefone());
        System.out.println("Especialidade: " + especialidade);
    }
}