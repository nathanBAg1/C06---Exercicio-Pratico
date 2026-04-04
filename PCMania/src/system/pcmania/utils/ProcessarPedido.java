package system.pcmania.utils;

import system.pcmania.cliente.Cliente;
import system.pcmania.computador.Computador;

public class ProcessarPedido {

    public static void helper(Computador [] computadores, Cliente cliente) {
        System.out.println("------------------------------");
        System.out.println("      FINALIZANDO COMPRA      ");

        System.out.println("--- Informações do Cliente ---");
        System.out.println("Cliente: " + cliente.getNome() +
                "\nCPF: " + cliente.getCpf());
        System.out.println("------------------------------");

        System.out.println("Essas São As Especificações Dos " + computadores.length + " PCs Adiquiridos:\n");
        for(Computador computador: computadores) {
            computador.mostraPCConfigs();
        }

        System.out.println("O Valor Total da Sua Compra Foi: R$ " +
                cliente.calculaTotalCompra(computadores));

        System.out.println("Pedido enviado...");
    }
}
