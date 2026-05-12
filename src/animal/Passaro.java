package animal;

public class Passaro extends Animal {
    public Passaro(double peso, String nome) {
        super(peso, nome);
    }

    public  double calcularPrecoBase(){
        double preoBase = 30;
        return preoBase;
    }
}
