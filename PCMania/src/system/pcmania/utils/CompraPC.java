package system.pcmania.utils;

import system.pcmania.computador.Computador;

public class CompraPC {

    public static Computador [] compraPC(Computador promo, Computador [] computadores, int aux) {

        if(aux >= 2) {
            Computador [] computadores_aux = computadores;
            computadores = new Computador[aux+1];
            for(int i = 0; i < computadores_aux.length; i++) {
                computadores[i] = computadores_aux[i];
            }
            computadores[aux] = promo;
        } else {
            computadores[aux] = promo;
        }

        return computadores;
    }
}
