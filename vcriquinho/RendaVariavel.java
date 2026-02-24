package vcriquinho;

public class RendaVariavel extends ProdutoInvestimento {
    private double rendimentoMensalEsperado;

    public RendaVariavel(String nome, String descricao, double rendimentoMensalEsperado) {
        super(nome, descricao);
        this.rendimentoMensalEsperado = rendimentoMensalEsperado;
    }

    public double getRendimentoMensalEsperado() { return rendimentoMensalEsperado; }
}