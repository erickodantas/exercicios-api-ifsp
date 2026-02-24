package vcriquinho;
import java.util.ArrayList;
import java.util.List;

public abstract class Cliente {
    private String nome;
    private String email;
    private List<Conta> contas;

    public Cliente(String nome, String email) {
        this.nome = nome;
        this.email = email;
        this.contas = new ArrayList<>();
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public List<Conta> getContas() { return contas; }

    public void adicionarConta(Conta conta) {
        if (conta != null) {
            this.contas.add(conta);
        }
    }

    public boolean removerConta(Conta conta) {
        if (this.contas.size() > 1) {
            return this.contas.remove(conta);
        }
        System.out.println("Erro: O cliente deve ter pelo menos uma conta cadastrada.");
        return false;
    }
    
    public boolean possuiContaCadastrada() {
        return !this.contas.isEmpty();
    }
}

