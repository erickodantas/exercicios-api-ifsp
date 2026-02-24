package ex7;

import ex9.Veiculo;

public class Carro extends Veiculo {
    private int numeroDePortas;

    public Carro(String marca, String modelo, int numeroDePortas) {
        super(marca, modelo);
        this.numeroDePortas = numeroDePortas;
    }

    @Override
    public String toString() {
        return "CarroPasseio [Marca=" + marca + ", Modelo=" + modelo + ", Portas=" + numeroDePortas + "]";
    }
}
