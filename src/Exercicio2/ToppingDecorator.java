package Exercicio2;

public class ToppingDecorator implements Bebida{
    protected Bebida bebida;

    public ToppingDecorator(Bebida bebida) {
        this.bebida = bebida;
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao();
    }

    @Override
    public double calculaCusto() {
        return bebida.calculaCusto();
    }
}
