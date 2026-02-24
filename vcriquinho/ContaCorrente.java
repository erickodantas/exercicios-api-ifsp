package vcriquinho;

public class ContaCorrente extends Conta {

    public ContaCorrente(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public double simularRendimento(int dias, Cliente cliente) {
        return 0.0;
    }
}
