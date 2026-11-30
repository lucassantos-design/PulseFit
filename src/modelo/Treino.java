package modelo;

import java.util.ArrayList;

public class Treino {
    private int id;
    private int alunoId;
    private String nome;
    private String objetivo;
    private ArrayList<Exercicio> exercicios;

    public Treino(int id, int alunoId, String nome, String objetivo) {
        this.id = id;
        this.alunoId = alunoId;
        this.nome = nome;
        this.objetivo = objetivo;
        this.exercicios = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public int getAlunoId() {
        return alunoId;
    }

    public String getNome() {
        return nome;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public ArrayList<Exercicio> getExercicios() {
        return exercicios;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public void adicionarExercicio(Exercicio exercicio) {
        if (exercicio == null) {
            throw new IllegalArgumentException("Exercicio nao pode ser nulo.");
        }

        exercicios.add(exercicio);
    }

    public void removerExercicio(int idExercicio) {
        exercicios.removeIf(exercicio -> exercicio.getId() == idExercicio);
    }

    public void listarExercicios() {
        System.out.println("Treino: " + nome);
        System.out.println("Objetivo: " + objetivo);

        if (exercicios.isEmpty()) {
            System.out.println("Nenhum exercicio cadastrado.");
            return;
        }

        for (Exercicio exercicio : exercicios) {
            System.out.println(exercicio);
        }
    }

    @Override
    public String toString() {
        return "Treino: " + nome +
                " | Objetivo: " + objetivo +
                " | Quantidade de exercicios: " + exercicios.size();
    }
}