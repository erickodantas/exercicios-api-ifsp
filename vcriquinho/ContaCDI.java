package vcriquinho;

public class ContaCDI extends Conta {
    private static final double TAXA_CDI_MENSAL = 0.01; 

    public ContaCDI(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public double simularRendimento(int dias, Cliente cliente) {
        double rendimentoDiario = TAXA_CDI_MENSAL / 30.0;
        double lucroBruto = this.saldo * rendimentoDiario * dias;
        double taxaServico = lucroBruto * 0.0007;
        return lucroBruto - taxaServico;
    }
}