package system.pcmania.utils.defpromos;

import system.pcmania.computador.Computador;
import system.pcmania.computador.hardware.HardwareBasico;
import system.pcmania.computador.memoria.MemoriaUSB;
import system.pcmania.computador.sistema.SistemaOperacional;

public class DefPromo3 {

    public static Computador defPromo3() {

        HardwareBasico [] hardware_dell = new HardwareBasico[3];
        hardware_dell[0] = new HardwareBasico("Pentium Core i7", 4500);
        hardware_dell[1] = new HardwareBasico("Memória RAM", 32);
        hardware_dell[2] = new HardwareBasico("HD", 2000);
        SistemaOperacional windows10 = new SistemaOperacional("Sistema Operacional Windows 10", 64);
        MemoriaUSB hd_externo = new MemoriaUSB("HD Externo", 1000);

        Computador promocao3 = new Computador("Dell", 650 + 5678, hardware_dell, windows10);
        promocao3.addMemoriaUSB(hd_externo);

        return promocao3;
    }
}
