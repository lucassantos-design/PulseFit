package modelo;

import java.time.LocalDate;

public class Pagamento {
    private int id;
    private int matriculaId;
    private double valorMensalidade;
    private double desconto;
    private double valorFinal;
    private LocalDate data;
    private String status;

    public Pagamento(int id, int matriculaId, double valorMensalidade,
                     double desconto, LocalDate data) {
        this.id = id;
        this.matriculaId = matriculaId;
        this.valorMensalidade = valorMensalidade;
        this.desconto = desconto;
        this.data = data;
        this.status = "PENDENTE";
        calcularValorFinal();
    }

    public int getId() {
        return id;
    }

    public int getMatriculaId() {
        return matriculaId;
    }

    public double getValorMensalidade() {
        return valorMensalidade;
    }

    public double getDesconto() {
        return desconto;
    }

    public double getValorFinal() {
        return valorFinal;
    }

    public LocalDate getData() {
        return data;
    }

    public String getStatus() {
        return status;
    }

    public void setValorMensalidade(double valorMensalidade) {
        if (valorMensalidade < 0) {
            throw new IllegalArgumentException("Valor invalido.");
        }

        this.valorMensalidade = valorMensalidade;
        calcularValorFinal();
    }

    public void setDesconto(double desconto) {
        if (desconto < 0 || desconto > 100) {
            throw new IllegalArgumentException("Desconto deve estar entre 0 e 100.");
        }

        this.desconto = desconto;
        calcularValorFinal();
    }

    public void calcularValorFinal() {
        if (valorMensalidade < 0 || desconto < 0 || desconto > 100) {
            throw new IllegalArgumentException("Valores de pagamento invalidos.");
        }

        valorFinal = valorMensalidade - (valorMensalidade * desconto / 100);
    }

    public void confirmarPagamento() {
        if (status.equals("PENDENTE")) {
            status = "CONFIRMADO";
        }
    }

    public void marcarComoPendente() {
        status = "PENDENTE";
    }

    public boolean estaConfirmado() {
        return status.equals("CONFIRMADO");
    }

    public void exibirDados() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Pagamento: " + id +
                " | Matricula: " + matriculaId +
                " | Valor original: R$ " + String.format("%.2f", valorMensalidade) +
                " | Desconto: " + desconto + "%" +
                " | Valor final: R$ " + String.format("%.2f", valorFinal) +
                " | Data: " + data +
                " | Status: " + status;
    }
}