package Exercicio1;

public class MassaFinaPizza implements Pizza {
    @Override
    public String getDescricao() {
        return "Massa Fina";
    }

    @Override
    public double getCusto() {
        return 15.00;
    }
}
