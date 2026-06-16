package Exercicio1;

public class Queijo extends ToppingDecorator {
    public Queijo(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescricao() {
        return pizza.getDescricao() + ", Exercicio1.Queijo";
    }

    @Override
    public double getCusto() {
        return pizza.getCusto() + 3.00;
    }
}
