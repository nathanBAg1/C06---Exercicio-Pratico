package system.pcmania.computador;

import system.pcmania.computador.hardware.HardwareBasico;
import system.pcmania.computador.memoria.MemoriaUSB;
import system.pcmania.computador.sistema.SistemaOperacional;

public class Computador {
    private String marca;
    private float preco;

    HardwareBasico [] hardwares;
    SistemaOperacional so;
    MemoriaUSB musb = null;

    public Computador(String marca, float preco, HardwareBasico[] hardware, SistemaOperacional so) {
        this.marca = marca;
        this.preco = preco;
        this.hardwares = hardware;
        this.so = so;
    }

    public void mostraPCConfigs() {
        System.out.println("As configurações do PC da " +
                this.marca + " são:");

        System.out.println("Hardware: ");
        for(HardwareBasico hardwareBasico: hardwares) {
            System.out.println("-> " + hardwareBasico.getNome());
        }

        System.out.println("Sistema Operacional: " + so.getNome() +
                " - Tipo: " + so.getTipo() + " bits");

        if(musb != null) {
            System.out.println("Memória USB: " + musb.getNome() +
                    " - Capacidade: " + musb.getCapacidade() + " Gb");
        }
        System.out.println("------------------------------");
    }

    public void addMemoriaUSB(MemoriaUSB musb) {
        this.musb = musb;
    }

    public float getPreco() {
        return preco;
    }
}
