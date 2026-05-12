package servico;

import animal.Animal;

public class Banho extends Servico {

    public Banho(String descricao, double duracao) {
        super(descricao, duracao);}

    public double calcularCusto(Animal a){
        double custo;
        custo = a.calcularPrecoBase() + getDuracao() * 0.5;
        return custo;
    }

}
