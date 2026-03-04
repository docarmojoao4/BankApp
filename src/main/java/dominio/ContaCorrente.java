package dominio;

public class ContaCorrente extends Conta {
    private double limite;
    public ContaCorrente(int numero, String agencia, double saldo, Cliente cliente) {
        super(numero, agencia, saldo, cliente);
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public void dadosConta() {
        System.out.println("Número Conta Corrente: "+this.getNumero());
        System.out.println("Agência: "+this.getAgencia());
        System.out.println("Saldo: "+this.getSaldo());
        System.out.println("Limite: "+this.getLimite());
        System.out.println("Titular: "+this.cliente.getNome());
    }

    @Override
    public void depositar(double valor) {
        this.saldo += valor;
        System.out.println("Depósito realizado!");
        System.out.println("Saldo disponível em sua conta: R$ "+this.getSaldo());
        System.out.println("Limite: R$ "+this.getLimite());
    }

    @Override
    public void sacar(double valor) {
        this.saldo -= valor + valor*0.05;
        System.out.println("Saque realizado!");
        System.out.println("Saldo disponível em sua conta: R$ "+this.getSaldo());
        if(saldo >= 0) System.out.println("Limite: R$ "+this.getLimite());
    }

    @Override
    public void transferir(double valor, Conta conta) {
        if(valor <= limite){
            conta.saldo += valor;
            this.saldo -= valor;
            System.out.println("Transferência realizada para conta "+conta.getNumero());
            System.out.println("Saldo disponível em sua conta: R$ "+this.getSaldo());
            if(saldo >= 0) System.out.println("Limite: R$ "+this.getLimite());
        }else {
            System.out.println("Limite excedido!");
            System.out.println("Saldo: R$ "+this.getSaldo());
        }

    }


    public double getLimite() {
        return limite = saldo*1.75;
    }

}
