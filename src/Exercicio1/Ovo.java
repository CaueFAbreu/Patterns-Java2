package Exercicio1;

public class Ovo extends ToppingDecorator {
    public Ovo(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescricao() {
        return pizza.getDescricao() + ", Exercicio1.Ovo";
    }

    @Override
    public double getCusto() {
        return pizza.getCusto() + 4.00;
    }
}
