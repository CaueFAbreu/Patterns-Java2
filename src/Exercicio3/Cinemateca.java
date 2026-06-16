package Exercicio3;

public class Cinemateca {
    public static void main(String[] args) {

        Amplificador amplificador = new Amplificador();
        Luzes luzes = new Luzes();
        MaquinaDePipoca pipoca = new MaquinaDePipoca();
        Projetor projetor = new Projetor();
        StreamPlayer player = new StreamPlayer();
        Telao telao = new Telao();

        CinematecaFachada cinemateca = new CinematecaFachada(
                amplificador, luzes, pipoca, projetor, player, telao
        );

        cinemateca.assistirFilme("The Godfather");
        cinemateca.fimDoFilme();
    }
}
