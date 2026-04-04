package system.pcmania;

import system.pcmania.cliente.Cliente;
import system.pcmania.computador.Computador;
import system.pcmania.utils.SiteRodando;
import system.pcmania.utils.defpromos.DefPromo1;
import system.pcmania.utils.defpromos.DefPromo2;
import system.pcmania.utils.defpromos.DefPromo3;

public class Main {

    public static void main(String[] args) {

        Computador promocao1 = DefPromo1.defPromo1();
        Computador promocao2 = DefPromo2.defPromo2();
        Computador promocao3 = DefPromo3.defPromo3();

        Cliente cliente = new Cliente("Chris", "111.222.333-44");

        SiteRodando.rodando(promocao1, promocao2, promocao3, cliente);
    }
}