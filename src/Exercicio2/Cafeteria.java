package Exercicio2;

public class Cafeteria {
    public static void main(String[] args) {

        Bebida b1 = new Espresso();
        System.out.println("=== " + b1.getDescricao() + " ===");
        System.out.println("Custo: R$ " + b1.calculaCusto());

        System.out.println();

        Bebida b2 = new Espresso();
        b2 = new Leite(b2);
        b2 = new Canela(b2);
        System.out.println("=== " + b2.getDescricao() + " ===");
        System.out.println("Custo: R$ " + b2.calculaCusto());

        System.out.println();

        Bebida b3 = new Decaf();
        b3 = new Chocolate(b3);
        b3 = new Leite(b3);
        System.out.println("=== " + b3.getDescricao() + " ===");
        System.out.println("Custo: R$ " + b3.calculaCusto());
    }
}
