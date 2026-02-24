package vcriquinho;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Locale;

public class Main {
    private static List<ProdutoInvestimento> produtosCadastrados = new ArrayList<>();
    private static List<Cliente> clientesCadastrados = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n-Sistema VcRiquinho-");
            System.out.println("1. Gerenciar produtos de investimento");
            System.out.println("2. Gerenciar clientes e contas");
            System.out.println("3. Simular rendimentos");
            System.out.println("0. Sair");
            System.out.print("Sua escolha: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    menuProdutos();
                    break;
                case 2:
                    menuClientes();
                    break;
                case 3:
                    menuSimulacao();
                    break;
                case 0:
                    System.out.println("Fechando o sistema...");
                    break;
                default:
                    System.out.println("Opção errada, tente de novo.");
            }
        }
    }

    private static void menuProdutos() {
        System.out.println("\n-Produtos de investimento-");
        System.out.println("1. Cadastrar produto");
        System.out.println("2. Listar produtos");
        System.out.println("3. Atualizar produto");
        System.out.println("4. Excluir produto");
        System.out.print("Sua escolha: ");
        int op = scanner.nextInt();
        scanner.nextLine();

        switch (op) {
            case 1:
                System.out.println("Tipo de produto: 1 - Renda fixa | 2 - Renda variável");
                int tipo = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("Descrição: ");
                String descricao = scanner.nextLine();

                if (tipo == 1) {
                    System.out.print("Rendimento mensal fixo (ex: 0.01 pra 1%): ");
                    double rendimento = scanner.nextDouble();
                    System.out.print("Período de carência (em dias): ");
                    int carencia = scanner.nextInt();
                    produtosCadastrados.add(new RendaFixa(nome, descricao, rendimento, carencia));
                    System.out.println("Produto de renda fixa cadastrado");
                } else if (tipo == 2) {
                    System.out.print("Rendimento mensal esperado (ex: 0.02 pra 2%): ");
                    double rendimento = scanner.nextDouble();
                    produtosCadastrados.add(new RendaVariavel(nome, descricao, rendimento));
                    System.out.println("Produto de renda variável cadastrado");
                }
                break;

            case 2:
                System.out.println("\n-Lista de produtos-");
                if (produtosCadastrados.isEmpty()) System.out.println("Nenhum produto cadastrado ainda");
                for (int i = 0; i < produtosCadastrados.size(); i++) {
                    System.out.println(i + " - " + produtosCadastrados.get(i).getNome());
                }
                break;

            case 3:
                System.out.print("Qual o indice do produto que quer atualizar? ");
                int indexAtualizar = scanner.nextInt();
                scanner.nextLine();
                if (indexAtualizar >= 0 && indexAtualizar < produtosCadastrados.size()) {
                    System.out.print("Novo nome: ");
                    produtosCadastrados.get(indexAtualizar).setNome(scanner.nextLine());
                    System.out.print("Nova descrição: ");
                    produtosCadastrados.get(indexAtualizar).setDescricao(scanner.nextLine());
                    System.out.println("Produto atualizado.");
                } else {
                    System.out.println("Indice errado.");
                }
                break;

            case 4:
                System.out.print("Qual o índice do produto pra excluir? ");
                int indexExcluir = scanner.nextInt();
                if (indexExcluir >= 0 && indexExcluir < produtosCadastrados.size()) {
                    produtosCadastrados.remove(indexExcluir);
                    System.out.println("Produto apagado");
                } else {
                    System.out.println("Índice errado");
                }
                break;

            default:
                System.out.println("Opção errada");
        }
    }

    private static void menuClientes() {
        System.out.println("\n-Clientes e contas-");
        System.out.println("1. Cadastrar cliente");
        System.out.println("2. Listar clientes");
        System.out.println("3. Atualizar cliente (nome e e-mail)");
        System.out.println("4. Excluir cliente");
        System.out.println("5. Adicionar conta pra um cliente que ja existe");
        System.out.print("Sua escolha: ");
        int op = scanner.nextInt();
        scanner.nextLine();

        switch (op) {
	        case 1:
	            System.out.println("Tipo de cliente: 1 - PF | 2 - PJ");
	            int tipoCliente = scanner.nextInt();
	            scanner.nextLine();
	
	            System.out.print("Nome: ");
	            String nomeCli = scanner.nextLine();
	            System.out.print("E-mail: ");
	            String emailCli = scanner.nextLine();
	            
	            Cliente novoCliente = null;
	            if (tipoCliente == 1) {
	                System.out.print("CPF: ");
	                String cpf = scanner.nextLine();
	                novoCliente = new PessoaFisica(nomeCli, emailCli, cpf);
	            } else if (tipoCliente == 2) {
	                System.out.print("CNPJ: ");
	                String cnpj = scanner.nextLine();
	                novoCliente = new PessoaJuridica(nomeCli, emailCli, cnpj);
	            } else {
	                System.out.println("Tipo errado, cancelando");
	                break;
	            }
	
	            System.out.println("\nVamos criar a conta inicial de " + novoCliente.getNome());
	            System.out.println("Tipo de conta: 1 - Corrente | 2 - CDI | 3 - Investimento automatico");
	            int tipoConta = scanner.nextInt();
	            
	            System.out.print("Saldo inicial: R$ ");
	            double saldoInicial = scanner.nextDouble();
	            scanner.nextLine();
	
	            Conta contaInicial = null;
	            if (tipoConta == 1) contaInicial = new ContaCorrente(saldoInicial);
	            else if (tipoConta == 2) contaInicial = new ContaCDI(saldoInicial);
	            else if (tipoConta == 3) contaInicial = new ContaInvestimentoAutomatico(saldoInicial, produtosCadastrados);
	
	            if (contaInicial != null) {
	                novoCliente.adicionarConta(contaInicial);
	                
	                if (novoCliente.possuiContaCadastrada()) {
	                    clientesCadastrados.add(novoCliente);
	                    System.out.println("Cliente e conta criados");
	                }
	            } else {
	                System.out.println("Erro na hora de criar a conta inicial. O cliente não foi salvo");
	            }
	            break;

            case 2:
                System.out.println("\n-Lista de clientes-");
                if (clientesCadastrados.isEmpty()) System.out.println("Sem clientes cadastrados");
                for (int i = 0; i < clientesCadastrados.size(); i++) {
                    System.out.println(i + " - " + clientesCadastrados.get(i).getNome() + 
                                       " (Contas: " + clientesCadastrados.get(i).getContas().size() + ")");
                }
                break;

            case 3:
                System.out.print("Qual o índice do cliente pra atualizar? ");
                int indexAtualizar = scanner.nextInt();
                scanner.nextLine();
                if (indexAtualizar >= 0 && indexAtualizar < clientesCadastrados.size()) {
                    System.out.print("Novo nome: ");
                    clientesCadastrados.get(indexAtualizar).setNome(scanner.nextLine());
                    System.out.print("Novo e-mail: ");
                    clientesCadastrados.get(indexAtualizar).setEmail(scanner.nextLine());
                    System.out.println("Cliente atualizado");
                } else {
                    System.out.println("Indice errado.");
                }
                break;

            case 4:
                System.out.print("Qual o indice do cliente pra excluir? ");
                int indexExcluir = scanner.nextInt();
                if (indexExcluir >= 0 && indexExcluir < clientesCadastrados.size()) {
                    clientesCadastrados.remove(indexExcluir);
                    System.out.println("Cliente apagado");
                } else {
                    System.out.println("Indice errado");
                }
                break;

            case 5:
                if (clientesCadastrados.isEmpty()) {
                    System.out.println("Não tem cliente cadastrado no sistema");
                    break;
                }
                System.out.print("Indice do cliente pra receber a conta nova: ");
                int idCli = scanner.nextInt();
                if (idCli < 0 || idCli >= clientesCadastrados.size()) {
                    System.out.println("Cliente errado");
                    break;
                }
                
                System.out.println("Tipo de conta: 1 - Corrente | 2 - CDI | 3 - Investimento automatico");
                int tipoNovaConta = scanner.nextInt();
                System.out.print("Saldo inicial: ");
                double saldoNovaConta = scanner.nextDouble();
                scanner.nextLine();

                Conta novaConta = null;
                if (tipoNovaConta == 1) novaConta = new ContaCorrente(saldoNovaConta);
                else if (tipoNovaConta == 2) novaConta = new ContaCDI(saldoNovaConta);
                else if (tipoNovaConta == 3) novaConta = new ContaInvestimentoAutomatico(saldoNovaConta, produtosCadastrados);

                if (novaConta != null) {
                    clientesCadastrados.get(idCli).adicionarConta(novaConta);
                    System.out.println("Conta nova vinculada ao cliente");
                } else {
                    System.out.println("Tipo de conta errado");
                }
                break;

            default:
                System.out.println("Opção errada");
        }
    }

    private static void menuSimulacao() {
        System.out.println("\n-Simulação de rendimentos-");
        if (clientesCadastrados.isEmpty()) {
            System.out.println("Precisa cadastrar um cliente antes");
            return;
        }

        System.out.println("Escolha o cliente:");
        for (int i = 0; i < clientesCadastrados.size(); i++) {
            System.out.println(i + " - " + clientesCadastrados.get(i).getNome());
        }
        System.out.print("Índice do cliente: ");
        int indexCli = scanner.nextInt();
        
        if (indexCli < 0 || indexCli >= clientesCadastrados.size()) {
            System.out.println("Cliente errado.");
            return;
        }
        Cliente clienteSelecionado = clientesCadastrados.get(indexCli);

        System.out.println("Escolha a conta de " + clienteSelecionado.getNome() + ":");
        List<Conta> contasCliente = clienteSelecionado.getContas();
        for (int i = 0; i < contasCliente.size(); i++) {
            String tipoDaConta = contasCliente.get(i).getClass().getSimpleName();
            System.out.println(i + " - Tipo: " + tipoDaConta + " | Saldo: R$ " + contasCliente.get(i).getSaldo());
        }
        System.out.print("Índice da conta: ");
        int indexConta = scanner.nextInt();

        if (indexConta < 0 || indexConta >= contasCliente.size()) {
            System.out.println("Conta errada");
            return;
        }
        Conta contaSelecionada = contasCliente.get(indexConta);

        System.out.println("Qual o periodo da simulacao?");
        System.out.println("1. 30 dias\n2. 60 dias\n3. 90 dias\n4. 180 dias");
        System.out.print("Sua escolha: ");
        int opDias = scanner.nextInt();

        int dias = 0;
        if (opDias == 1) dias = 30;
        else if (opDias == 2) dias = 60;
        else if (opDias == 3) dias = 90;
        else if (opDias == 4) dias = 180;
        else {
            System.out.println("Periodo errado");
            return;
        }

        System.out.println("\nSimulando pra " + dias + " dias...");
        double rendimentoLiquido = contaSelecionada.simularRendimento(dias, clienteSelecionado);
        
        System.out.printf("Rendimento liquido (ja tirando as taxas): R$ %.2f\n", rendimentoLiquido);
        System.out.printf("Saldo final previsto: R$ %.2f\n", (contaSelecionada.getSaldo() + rendimentoLiquido));
    }
}