package lanchonete;

import java.util.ArrayList;

public class Pedido {
    private String nomeCliente;
    private double taxaServico;
    private ArrayList<Prato> itensConsumidos;

    public Pedido(String nomeCliente, double taxaServico) {
        this.nomeCliente = nomeCliente;
        this.taxaServico = taxaServico;
        this.itensConsumidos = new ArrayList<>();
    }

    public void adicionarPrato(Prato prato) {
        itensConsumidos.add(prato);
    }

    public double calcularTotal() {
        double subtotal = 0;
        for (Prato prato : itensConsumidos) {
            subtotal += prato.calcularPreco();
        }
        return subtotal + taxaServico;
    }

    public void mostrarFatura() {
        System.out.println("=================================");
        System.out.println("NOTA FISCAL - QUASE TRES LANCHES");
        System.out.println("Cliente: " + nomeCliente);
        System.out.println("---------------------------------");
        
        for (Prato prato : itensConsumidos) {
            System.out.printf("- %s (%.2f kg) -> R$ %.2f\n", prato.getDetalhes(), prato.getPeso(), prato.calcularPreco());
        }
        
        System.out.println("---------------------------------");
        System.out.printf("Taxa de servico: R$ %.2f\n", taxaServico);
        System.out.printf("TOTAL A PAGAR: R$ %.2f\n", calcularTotal());
        System.out.println("=================================");
    }

    public double calcularTroco(double valorRecebido) {
        double total = calcularTotal();
        if (valorRecebido >= total) {
            double troco = valorRecebido - total;
            System.out.printf("\nValor Recebido: R$ %.2f\n", valorRecebido);
            System.out.printf("Troco do Cliente: R$ %.2f\n", troco);
            return troco;
        } else {
            System.out.println("\nvalor recebido e insuficiente pra fechar a conta!");
            return -1.0; 
        }
    }
}