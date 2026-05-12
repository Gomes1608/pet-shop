package animal;

public abstract class Animal {
    private String nome;
    private double peso;

    public Animal(double peso, String nome) {
        this.peso = peso;
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public abstract double calcularPrecoBase();

}
