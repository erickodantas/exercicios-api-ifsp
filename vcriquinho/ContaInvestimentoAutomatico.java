package vcriquinho;
import java.util.List;

public class ContaInvestimentoAutomatico extends Conta {
    private List<ProdutoInvestimento> produtosDoSistema;

    public ContaInvestimentoAutomatico(double saldoInicial, List<ProdutoInvestimento> produtosDoSistema) {
        super(saldoInicial);
        this.produtosDoSistema = produtosDoSistema;
    }

    @Override
    public double simularRendimento(int dias, Cliente cliente) {
        if (produtosDoSistema.isEmpty()) return 0.0;

        double valorInvestidoPorProduto = this.saldo / produtosDoSistema.size();
        double rendimentoTotal = 0.0;
        double rendimentoSujeitoATaxa = 0.0;

        for (ProdutoInvestimento produto : produtosDoSistema) {
            double rendimentoDesteProduto = 0.0;
            boolean cobrarTaxa = true;

            if (produto instanceof RendaFixa) {
                RendaFixa rf = (RendaFixa) produto;
                double taxaDiaria = rf.getRendimentoMensalFixo() / 30.0;
                rendimentoDesteProduto = valorInvestidoPorProduto * taxaDiaria * dias;

                if (dias < rf.getPeriodoCarenciaDias()) {
                    cobrarTaxa = false; 
                    System.out.println("Aviso: O investimento '" + rf.getNome() + "' está no período de carência. Sem taxa de serviço.");
                }
            } else if (produto instanceof RendaVariavel) {
                RendaVariavel rv = (RendaVariavel) produto;
                double taxaDiaria = rv.getRendimentoMensalEsperado() / 30.0;
                rendimentoDesteProduto = valorInvestidoPorProduto * taxaDiaria * dias;
            }

            rendimentoTotal += rendimentoDesteProduto;
            if (cobrarTaxa) rendimentoSujeitoATaxa += rendimentoDesteProduto;
        }

        double taxaServico = 0.0;
        if (cliente instanceof PessoaFisica) taxaServico = rendimentoSujeitoATaxa * 0.0010;
        else if (cliente instanceof PessoaJuridica) taxaServico = rendimentoSujeitoATaxa * 0.0015;

        return rendimentoTotal - taxaServico;
    }
}