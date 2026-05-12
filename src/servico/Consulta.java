package servico;

import animal.Animal;

public class Consulta extends Servico {
    public Consulta(String descricao, double duracao) {
        super(descricao, duracao);
    }

    public  double calcularCusto(Animal a){
        double custo;
        custo = a.calcularPrecoBase() + 35;
        return custo;
    }


}
