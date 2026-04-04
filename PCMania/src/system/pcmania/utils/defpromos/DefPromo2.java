package system.pcmania.utils.defpromos;

import system.pcmania.computador.Computador;
import system.pcmania.computador.hardware.HardwareBasico;
import system.pcmania.computador.memoria.MemoriaUSB;
import system.pcmania.computador.sistema.SistemaOperacional;

public class DefPromo2 {

    public static Computador defPromo2() {

        HardwareBasico [] hardware_samsung = new HardwareBasico[3];
        hardware_samsung[0] = new HardwareBasico("Pentium Core i5", 3370);
        hardware_samsung[1] = new HardwareBasico("Memória RAM", 16);
        hardware_samsung[2] = new HardwareBasico("HD", 1000);
        SistemaOperacional windows8 = new SistemaOperacional("Sistema Operacional Windows 8", 64);
        MemoriaUSB pendrive32 = new MemoriaUSB("Pen-drive", 32);

        Computador promocao2 = new Computador("Samsung", 650 + 1234, hardware_samsung, windows8);
        promocao2.addMemoriaUSB(pendrive32);

        return promocao2;
    }
}
