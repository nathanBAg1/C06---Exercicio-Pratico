package system.pcmania.utils;

import system.pcmania.cliente.Cliente;
import system.pcmania.computador.Computador;

import java.util.Scanner;

public class SiteRodando {

    public static void rodando(Computador promocao1, Computador promocao2, Computador promocao3, Cliente cliente) {

        Scanner scanner = new Scanner(System.in);
        int opcao = 0;
        boolean funcinando = true;
        Computador [] computadores = new Computador[2];
        int aux = 0;

        System.out.println("Bem-vindo à PC Mania!");
        System.out.println("------------------------------");
        System.out.println("OBS: É Necessário Comprar No Mínimo 2 PCs Para Estar Apto a Participar da Promoção!");
        System.out.println("------------------------------");

        while(funcinando) {
            System.out.println("Selecione uma Opção:\n" +
                    "1 - Aproveitar Promoção 1! (PC da Apple)     |     2 - Aproveitar Promoção 2! (PC da Samsung)\n" +
                    "3 - Aproveitar Promoção 3! (PC da Dell)      |     4 - Mostrar Configurações dos PCs");
            if(aux >= 2) {
                System.out.println("0 - Finalizar Compra!");
            }
            System.out.println("------------------------------");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 0:
                    if(aux >= 2) {
                        funcinando = false;
                    }
                break;

                case 1:
                    computadores = CompraPC.compraPC(promocao1, computadores, aux);
                    aux++;
                break;

                case 2:
                    computadores = CompraPC.compraPC(promocao2, computadores, aux);
                    aux++;
                break;

                case 3:
                    computadores = CompraPC.compraPC(promocao3, computadores, aux);
                    aux++;
                break;

                case 4:
                    promocao1.mostraPCConfigs();
                    promocao2.mostraPCConfigs();
                    promocao3.mostraPCConfigs();
                break;

                default:
                    System.out.println("------- Opção Inválida -------\n");
                break;
            }
        }

        ProcessarPedido.helper(computadores, cliente);

        scanner.close();
    }
}
