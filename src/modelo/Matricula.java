package modelo;

import java.time.LocalDate;

public class Matricula {
    private int id;
    private Aluno aluno;
    private Plano plano;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private String status;

    public Matricula(int id, Aluno aluno, Plano plano) {
        if (aluno == null || plano == null) {
            throw new IllegalArgumentException("Aluno e plano sao obrigatorios.");
        }

        if (plano.getValor() <= 0 || plano.getDuracaoMeses() <= 0) {
            throw new IllegalArgumentException("Plano invalido.");
        }

        this.id = id;
        this.aluno = aluno;
        this.plano = plano;
        this.dataInicio = LocalDate.now();
        this.dataFim = dataInicio.plusMonths(plano.getDuracaoMeses());
        this.status = "Ativa";
    }

    public int getId() {
        return id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Plano getPlano() {
        return plano;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public String getStatus() {
        if (status.equals("Ativa") && LocalDate.now().isAfter(dataFim)) {
            status = "Vencida";
        }

        return status;
    }

    public void cancelar() {
        if (getStatus().equals("Ativa")) {
            status = "Cancelada";
        }
    }

    @Override
    public String toString() {
        return "Matricula: " + id +
                " | Aluno: " + aluno.getNome() +
                " | Plano: " + plano.getNome() +
                " | Inicio: " + dataInicio +
                " | Fim: " + dataFim +
                " | Status: " + getStatus();
    }
}