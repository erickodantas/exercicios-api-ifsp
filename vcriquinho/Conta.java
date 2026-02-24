package vcriquinho;

public abstract class Conta implements Rentavel{
    protected double saldo;
    public Conta(double saldoInicial) {
        this.saldo = saldoInicial;
    }
    public double getSaldo() { return saldo; }
    
    public void depositar(double valor) {
        if (valor > 0) this.saldo += valor;
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= this.saldo) this.saldo -= valor;
    }
    @Override
    public abstract double simularRendimento(int dias, Cliente cliente);
}
