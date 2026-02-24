package lanchonete;

public class Main {
    public static void main(String[] args) {
        Pizza pizza = new Pizza(45.90, "15/11/2026", 0.8, "Tomate", "Calabresa", "Recheada com Catupiry");
        Lanche lanche = new Lanche(25.50, "10/11/2026", 0.4, "Brioche", "Hambúrguer de Costela 200g", "Maionese Verde");
        Salgadinho coxinha = new Salgadinho(7.00, "12/11/2026", 0.15, "Frito", "Mandioca", "Frango com Catupiry");
        Pedido pedido = new Pedido("Erickson", 5.00);
        
        pedido.adicionarPrato(pizza);
        pedido.adicionarPrato(lanche);
        pedido.adicionarPrato(coxinha);
        pedido.mostrarFatura();
        pedido.calcularTroco(100.00);
    }
}