package Exercicio2;

public class Canela extends ToppingDecorator{
    public Canela(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + ", Canela";
    }

    @Override
    public double calculaCusto() {
        return bebida.calculaCusto() + 0.75;
    }
}
