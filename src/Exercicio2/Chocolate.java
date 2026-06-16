package Exercicio2;

public class Chocolate extends ToppingDecorator{
    public Chocolate(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + ", Chocolate";
    }

    @Override
    public double calculaCusto() {
        return bebida.calculaCusto() + 2.00;
    }
}
