package ex8;

import ex9.Veiculo;

public class Moto extends Veiculo {
    private int cilindradas;

    public Moto(String marca, String modelo, int cilindradas) {
        super(marca, modelo);
        this.cilindradas = cilindradas;
    }

    @Override
    public String toString() {
        return "Moto [Marca=" + marca + ", Modelo=" + modelo + ", Cilindradas=" + cilindradas + "cc]";
    }
}
