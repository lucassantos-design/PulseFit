package modelo;

public class Exercicio {
    private int id;
    private String nome;
    private int series;
    private int repeticoes;
    private double carga;

    public Exercicio(int id, String nome, int series, int repeticoes, double carga) {
        this.id = id;
        this.nome = nome;
        this.series = series;
        this.repeticoes = repeticoes;
        this.carga = carga;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getSeries() {
        return series;
    }

    public int getRepeticoes() {
        return repeticoes;
    }

    public double getCarga() {
        return carga;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSeries(int series) {
        this.series = series;
    }

    public void setRepeticoes(int repeticoes) {
        this.repeticoes = repeticoes;
    }

    public void setCarga(double carga) {
        this.carga = carga;
    }

    public void exibirDados() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Exercicio: " + nome +
                " | Series: " + series +
                " | Repeticoes: " + repeticoes +
                " | Carga: " + carga + " kg";
    }
}