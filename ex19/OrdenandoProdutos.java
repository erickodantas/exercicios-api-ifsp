package ex19;

import java.util.TreeSet;

public class OrdenandoProdutos {
    public static void main(String[] args) {
        TreeSet<Produto> produtos = new TreeSet<>();
        produtos.add(new Produto("Mouse", 50.0));
        produtos.add(new Produto("Teclado", 150.0));
        produtos.add(new Produto("Monitor", 800.0));
        
        System.out.println("produtos ordenados do mais barato pro mais caro: " + produtos);
    }
}

class Produto implements Comparable<Produto> {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public int compareTo(Produto outro) {
        return Double.compare(this.preco, outro.preco);
    }

    @Override
    public String toString() {
        return nome + " (R$ " + preco + ")";
    }
}
