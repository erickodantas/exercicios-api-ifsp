package lanchonete;

public class Lanche extends Prato {
    private String pao;
    private String recheio;
    private String molho;

    public Lanche(double precoVenda, String dataValidade, double peso, String pao, String recheio, String molho) {
        super(precoVenda, dataValidade, peso);
        this.pao = pao;
        this.recheio = recheio;
        this.molho = molho;
    }

    @Override
    public String getDetalhes() {
        return "Lanche | Pão: " + pao + ", Recheio: " + recheio + ", Molho: " + molho;
    }
}
