package vcriquinho;

public class RendaFixa extends ProdutoInvestimento {
    private double rendimentoMensalFixo;
    private int periodoCarenciaDias;

    public RendaFixa(String nome, String descricao, double rendimentoMensalFixo, int periodoCarenciaDias) {
        super(nome, descricao);
        this.rendimentoMensalFixo = rendimentoMensalFixo;
        this.periodoCarenciaDias = periodoCarenciaDias;
    }

    public double getRendimentoMensalFixo() { return rendimentoMensalFixo; }
    public int getPeriodoCarenciaDias() { return periodoCarenciaDias; }
}
