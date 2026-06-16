package Exercicio2;

public class Espresso implements Bebida{
    @Override
    public String getDescricao() {
        return "Espresso";
    }

    @Override
    public double calculaCusto() {
        return 5.00;
    }
}
