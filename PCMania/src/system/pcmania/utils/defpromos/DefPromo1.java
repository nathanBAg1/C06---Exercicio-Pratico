package system.pcmania.utils.defpromos;

import system.pcmania.computador.Computador;
import system.pcmania.computador.hardware.HardwareBasico;
import system.pcmania.computador.memoria.MemoriaUSB;
import system.pcmania.computador.sistema.SistemaOperacional;

public class DefPromo1 {

    public static Computador defPromo1() {

        HardwareBasico [] hardware_apple = new HardwareBasico[3];
        hardware_apple[0] = new HardwareBasico("Pentium Core i3", 2200);
        hardware_apple[1] = new HardwareBasico("Memória RAM", 8);
        hardware_apple[2] = new HardwareBasico("HD", 500);
        SistemaOperacional macOS = new SistemaOperacional("Sistema Operacional macOS Sequoia", 64);
        MemoriaUSB pendrive16 = new MemoriaUSB("Pen-drive", 16);

        Computador promocao1 = new Computador("Apple", 650, hardware_apple, macOS);
        promocao1.addMemoriaUSB(pendrive16);

        return promocao1;
    }
}
