package Exercicio1;

public class MassaEspessaPizza implements Pizza {
    @Override
    public String getDescricao() {
        return "Massa Espessa";
    }

    @Override
    public double getCusto() {
        return 18.00;
    }
}
