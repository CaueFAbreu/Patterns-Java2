package Exercicio1;

public class Tomate extends ToppingDecorator {
    public Tomate(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescricao() {
        return pizza.getDescricao() + ", Exercicio1.Tomate";
    }

    @Override
    public double getCusto() {
        return pizza.getCusto() + 2.00;
    }
}
