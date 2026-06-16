package Exercicio4;

public class CarroFachada {
    private Motor motor;
    private CintoDeSeguranca cinto;
    private Porta porta;
    private Farol farol;
    private Radio radio;

    public CarroFachada(Motor motor, CintoDeSeguranca cinto,
                        Porta porta, Farol farol, Radio radio) {
        this.motor = motor;
        this.cinto = cinto;
        this.porta = porta;
        this.farol = farol;
        this.radio = radio;
    }

    public void iniciarCorrida(String estacao) {
        System.out.println("\n=== Iniciando corrida... ===");
        motor.ligar();
        porta.trancar();
        cinto.travar();
        farol.acender();
        radio.ligar();
        radio.sintonizar(estacao);
        System.out.println("===========================\n");
    }

    public void finalizarCorrida() {
        System.out.println("\n=== Finalizando corrida... ===");
        motor.desligar();
        porta.destrancar();
        cinto.destravar();
        farol.apagar();
        radio.desligar();
        System.out.println("==============================\n");
    }
}
