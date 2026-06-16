package Exercicio3;

public class CinematecaFachada {
    private Amplificador amplificador;
    private Luzes luzes;
    private MaquinaDePipoca pipoca;
    private Projetor projetor;
    private StreamPlayer player;
    private Telao telao;

    public CinematecaFachada(Amplificador amplificador,
                             Luzes luzes,
                             MaquinaDePipoca pipoca,
                             Projetor projetor,
                             StreamPlayer player,
                             Telao telao) {
        this.amplificador = amplificador;
        this.luzes = luzes;
        this.pipoca = pipoca;
        this.projetor = projetor;
        this.player = player;
        this.telao = telao;
    }

    public void assistirFilme(String filme) {
        System.out.println("\n=== Preparando para assistir o filme... ===");
        pipoca.liga();
        pipoca.arrebentaPipoca();
        luzes.desliga();
        telao.abaixa();
        projetor.liga();
        amplificador.liga();
        amplificador.ajustaVolume(10);
        player.liga();
        player.play(filme);
        System.out.println("==========================================\n");
    }

    public void fimDoFilme() {
        System.out.println("\n=== Encerrando sessão de cinema... ===");
        player.para();
        player.desliga();
        projetor.desliga();
        amplificador.desliga();
        telao.sobe();
        luzes.liga();
        pipoca.desliga();
        System.out.println("=====================================\n");
    }
}
