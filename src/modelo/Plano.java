package modelo;

public class Plano {
    private int id;
    private String nome;
    private double valor;
    private int duracaoMeses;

    public Plano(int id, String nome, double valor, int duracaoMeses) {
        if (valor <= 0 || duracaoMeses <= 0) {
            throw new IllegalArgumentException("Valor e duracao devem ser positivos.");
        }

        this.id = id;
        this.nome = nome;
        this.valor = valor;
        this.duracaoMeses = duracaoMeses;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getValor() {
        return valor;
    }

    public int getDuracaoMeses() {
        return duracaoMeses;
    }

    public void exibirDados() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Plano: " + nome +
                " | Valor: R$ " + String.format("%.2f", valor) +
                " | Duracao: " + duracaoMeses + " meses";
    }
}