package lanchonete;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("bem vindo ao sistema da QUASE TRÊS LANCHES");
        System.out.print("digite o nome do cliente: ");
        String nome = sc.nextLine();
        
        Pedido pedido = new Pedido(nome, 5.00);
        
        int opcao = 0;
        
        while (opcao != 4) {
            System.out.println("\n--- cardapio ---");
            System.out.println("1. adicionar pizza");
            System.out.println("2. adicionar lanche");
            System.out.println("3. adicionar salgadinho");
            System.out.println("4. fechar pedido e pagar");
            System.out.print("escolha uma opcao: ");
            opcao = sc.nextInt();
            sc.nextLine(); 
            
            if (opcao == 1) {
                System.out.print("qual o recheio da pizza? ");
                String recheio = sc.nextLine();
                System.out.print("qual a borda? ");
                String borda = sc.nextLine();
                System.out.print("qual o molho? ");
                String molho = sc.nextLine();
                System.out.print("qual o preço? ");
                double preco = sc.nextDouble();
                System.out.print("qual o peso em kg? ");
                double peso = sc.nextDouble();
                sc.nextLine();
                
                Pizza p = new Pizza(preco, "31/12/2026", peso, molho, recheio, borda);
                pedido.adicionarPrato(p);
                System.out.println("pizza adicionada na conta!");
                
            } else if (opcao == 2) {
                System.out.print("qual o tipo de pão? ");
                String pao = sc.nextLine();
                System.out.print("qual o recheio? ");
                String recheio = sc.nextLine();
                System.out.print("qual o molho? ");
                String molho = sc.nextLine();
                System.out.print("qual o preco? ");
                double preco = sc.nextDouble();
                System.out.print("qual o peso em kg? ");
                double peso = sc.nextDouble();
                sc.nextLine();
                
                Lanche l = new Lanche(preco, "31/12/2026", peso, pao, recheio, molho);
                pedido.adicionarPrato(l);
                System.out.println("lanche adicionado na conta!");
                
            } else if (opcao == 3) {
                System.out.print("frito ou assado? ");
                String tipo = sc.nextLine();
                System.out.print("qual a massa? ");
                String massa = sc.nextLine();
                System.out.print("qual o recheio? ");
                String recheio = sc.nextLine();
                System.out.print("qual o preco? ");
                double preco = sc.nextDouble();
                System.out.print("qual o peso em kg? ");
                double peso = sc.nextDouble();
                sc.nextLine();
                
                Salgadinho s = new Salgadinho(preco, "31/12/2026", peso, tipo, massa, recheio);
                pedido.adicionarPrato(s);
                System.out.println("salgadinho adicionado na conta!");
                
            } else if (opcao == 4) {
                pedido.mostrarFatura();
                System.out.print("digite o valor pago pelo cliente: ");
                double valorPago = sc.nextDouble();
                
                double troco = pedido.calcularTroco(valorPago);
                
                if (troco == -1.0) {
                    System.out.println("voltando pro menu principal...");
                    opcao = 0; 
                } else {
                    System.out.println("pedido encerrado");
                }
                
            } else {
                System.out.println("opcao invalida, tente de novo");
            }
        }
        
        sc.close();
    }
}