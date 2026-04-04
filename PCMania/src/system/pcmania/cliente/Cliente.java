package system.pcmania.cliente;

import system.pcmania.computador.Computador;

public class Cliente {

    private String nome;
    private String cpf;

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public float calculaTotalCompra(Computador [] computadores) {
        float total = 0;

        for(Computador computador: computadores) {
            total += computador.getPreco();
        }

        return total;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }
}
