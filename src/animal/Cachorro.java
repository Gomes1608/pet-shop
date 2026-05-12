package animal;

public class Cachorro extends Animal {
    public Cachorro(double peso, String nome) {
        super(peso, nome);
    }

    public double calcularPrecoBase(){
        double precoBase;
        if (getPeso()<=10){
            precoBase = 40;
        } else if (getPeso()<=25) {
            precoBase = 60;
        } else {
            precoBase = 85;
        }
        return precoBase;
    }


}
