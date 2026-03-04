package dominio;

import java.util.Random;

public abstract class Conta {
    protected int numero;
    protected String agencia;
    protected double saldo;
    protected Cliente cliente;

    public Conta(int numero, String agencia, double saldo, Cliente cliente) {
        this.numero = numero;
        this.agencia = agencia;
        this.saldo = saldo;
        this.cliente = cliente;
    }


    @Override
    public boolean equals(Object obj) {
        if(obj == null) return false;
        if(this == obj) return true;
        if(this.getClass() != obj.getClass()) return false;
        Conta conta = (Conta) obj;
        return conta.numero != 0 && this.numero == conta.numero;
    }

    @Override
    public int hashCode() {
        if(numero == 0) return 0;
        return numero;
    }

    public abstract void dadosConta();
    public abstract void depositar(double valor);
    public abstract void sacar(double valor);
    public abstract void transferir(double valor, Conta conta);


    public int getNumero() {
        return numero;
    }

    public String getAgencia() {
        return agencia;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }
}
