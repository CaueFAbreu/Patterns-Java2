package Exercicio1;

public class Pizzaria {
    public static void main(String[] args) {

        Pizza marguerita = new MassaFinaPizza();
        marguerita = new Queijo(marguerita);
        marguerita = new Tomate(marguerita);

        System.out.println("=== Exercicio1.Pizza Marguerita ===");
        System.out.println("Ingredientes: " + marguerita.getDescricao());
        System.out.println("Custo: R$ " + marguerita.getCusto());

        System.out.println();

        Pizza portuguesa = new MassaEspessaPizza();
        portuguesa = new Queijo(portuguesa);
        portuguesa = new Ovo(portuguesa);
        portuguesa = new Tomate(portuguesa);

        System.out.println("=== Exercicio1.Pizza Portuguesa ===");
        System.out.println("Ingredientes: " + portuguesa.getDescricao());
        System.out.println("Custo: R$ " + portuguesa.getCusto());
    }
}