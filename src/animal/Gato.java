package animal;

public class Gato extends Animal {
    private String tipoPelagem;

    public Gato(double peso, String nome, String tipoPelagem) {
        super(peso, nome);
        this.tipoPelagem = tipoPelagem;
    }

    public String getTipoPelagem() {
        return tipoPelagem;
    }

    public void setTipoPelagem(String tipoPelagem) {
        this.tipoPelagem = tipoPelagem;
    }

    public double calcularPrecoBase(){
        double precoBase;
        if (getTipoPelagem().equalsIgnoreCase("curto")){
            precoBase =  45;
        } else {
            precoBase = 65;
        }
        return precoBase;
    }
}
