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
            System.out.println("\nsistema vcriquinho");
            System.out.println("1. gerenciar produtos de investimento");
            System.out.println("2. gerenciar clientes e contas");
            System.out.println("3. simular rendimentos");
            System.out.println("0. sair");
            System.out.print("sua escolha: ");
            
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
                    System.out.println("fechando o sistema");
                    break;
                default:
                    System.out.println("opção errada tente novamente");
            }
        }
    }

    private static void menuProdutos() {
        System.out.println("\nprodutos de investimento");
        System.out.println("1. cadastrar produto");
        System.out.println("2. listar produtos");
        System.out.println("3. atualizar produto");
        System.out.println("4. excluir produto");
        System.out.print("sua escolha: ");
        int op = scanner.nextInt();
        scanner.nextLine();

        switch (op) {
            case 1:
                System.out.println("tipo de produto: 1 - renda fixa | 2 - renda variável");
                int tipo = scanner.nextInt();
                scanner.nextLine();

                System.out.print("nome: ");
                String nome = scanner.nextLine();
                System.out.print("descrição: ");
                String descricao = scanner.nextLine();

                if (tipo == 1) {
                    System.out.print("rendimento mensal fixo (ex: 0.01 para 1%): ");
                    double rendimento = scanner.nextDouble();
                    System.out.print("período de carência (em dias): ");
                    int carencia = scanner.nextInt();
                    produtosCadastrados.add(new RendaFixa(nome, descricao, rendimento, carencia));
                    System.out.println("produto de renda fixa cadastrado");
                } else if (tipo == 2) {
                    System.out.print("rendimento mensal esperado (ex: 0.02 para 2%): ");
                    double rendimento = scanner.nextDouble();
                    produtosCadastrados.add(new RendaVariavel(nome, descricao, rendimento));
                    System.out.println("produto de renda variável cadastrado");
                }
                break;

            case 2:
                System.out.println("\nlista de produtos");
                if (produtosCadastrados.isEmpty()) System.out.println("nenhum produto cadastrado ainda");
                for (int i = 0; i < produtosCadastrados.size(); i++) {
                    System.out.println(i + " - " + produtosCadastrados.get(i).getNome().toLowerCase());
                }
                break;

            case 3:
                System.out.print("qual o índice do produto que quer atualizar? ");
                int indexAtualizar = scanner.nextInt();
                scanner.nextLine();
                if (indexAtualizar >= 0 && indexAtualizar < produtosCadastrados.size()) {
                    System.out.print("novo nome: ");
                    produtosCadastrados.get(indexAtualizar).setNome(scanner.nextLine());
                    System.out.print("nova descrição: ");
                    produtosCadastrados.get(indexAtualizar).setDescricao(scanner.nextLine());
                    System.out.println("produto atualizado");
                } else {
                    System.out.println("índice errado");
                }
                break;

            case 4:
                System.out.print("qual o índice do produto para excluir? ");
                int indexExcluir = scanner.nextInt();
                if (indexExcluir >= 0 && indexExcluir < produtosCadastrados.size()) {
                    produtosCadastrados.remove(indexExcluir);
                    System.out.println("produto apagado");
                } else {
                    System.out.println("índice errado");
                }
                break;

            default:
                System.out.println("opção errada");
        }
    }

    private static void menuClientes() {
        System.out.println("\nclientes e contas");
        System.out.println("1. cadastrar cliente");
        System.out.println("2. listar clientes");
        System.out.println("3. atualizar cliente (nome e e-mail)");
        System.out.println("4. excluir cliente");
        System.out.println("5. adicionar conta para um cliente que já existe");
        System.out.print("sua escolha: ");
        int op = scanner.nextInt();
        scanner.nextLine();

        switch (op) {
	        case 1:
	            System.out.println("tipo de cliente: 1 - pf | 2 - pj");
	            int tipoCliente = scanner.nextInt();
	            scanner.nextLine();
	
	            System.out.print("nome: ");
	            String nomeCli = scanner.nextLine();
	            System.out.print("e-mail: ");
	            String emailCli = scanner.nextLine();
	            
	            Cliente novoCliente = null;
	            if (tipoCliente == 1) {
	                System.out.print("cpf: ");
	                String cpf = scanner.nextLine();
	                novoCliente = new PessoaFisica(nomeCli, emailCli, cpf);
	            } else if (tipoCliente == 2) {
	                System.out.print("cnpj: ");
	                String cnpj = scanner.nextLine();
	                novoCliente = new PessoaJuridica(nomeCli, emailCli, cnpj);
	            } else {
	                System.out.println("tipo errado cancelando");
	                break;
	            }
	
	            System.out.println("\nvamos criar a conta inicial de " + novoCliente.getNome().toLowerCase());
	            System.out.println("tipo de conta: 1 - corrente | 2 - cdi | 3 - investimento automático");
	            int tipoConta = scanner.nextInt();
	            
	            System.out.print("saldo inicial: r$ ");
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
	                    System.out.println("cliente e conta criados");
	                }
	            } else {
	                System.out.println("erro na hora de criar a conta inicial o cliente não foi salvo");
	            }
	            break;

            case 2:
                System.out.println("\nlista de clientes");
                if (clientesCadastrados.isEmpty()) System.out.println("sem clientes cadastrados");
                for (int i = 0; i < clientesCadastrados.size(); i++) {
                    System.out.println(i + " - " + clientesCadastrados.get(i).getNome().toLowerCase() + 
                                       " (contas: " + clientesCadastrados.get(i).getContas().size() + ")");
                }
                break;

            case 3:
                System.out.print("qual o índice do cliente para atualizar? ");
                int indexAtualizar = scanner.nextInt();
                scanner.nextLine();
                if (indexAtualizar >= 0 && indexAtualizar < clientesCadastrados.size()) {
                    System.out.print("novo nome: ");
                    clientesCadastrados.get(indexAtualizar).setNome(scanner.nextLine());
                    System.out.print("novo e-mail: ");
                    clientesCadastrados.get(indexAtualizar).setEmail(scanner.nextLine());
                    System.out.println("cliente atualizado");
                } else {
                    System.out.println("índice errado");
                }
                break;

            case 4:
                System.out.print("qual o índice do cliente para excluir? ");
                int indexExcluir = scanner.nextInt();
                if (indexExcluir >= 0 && indexExcluir < clientesCadastrados.size()) {
                    clientesCadastrados.remove(indexExcluir);
                    System.out.println("cliente apagado");
                } else {
                    System.out.println("índice errado");
                }
                break;

            case 5:
                if (clientesCadastrados.isEmpty()) {
                    System.out.println("não tem cliente cadastrado no sistema");
                    break;
                }
                System.out.print("índice do cliente para receber a conta nova: ");
                int idCli = scanner.nextInt();
                if (idCli < 0 || idCli >= clientesCadastrados.size()) {
                    System.out.println("cliente errado");
                    break;
                }
                
                System.out.println("tipo de conta: 1 - corrente | 2 - cdi | 3 - investimento automático");
                int tipoNovaConta = scanner.nextInt();
                System.out.print("saldo inicial: r$ ");
                double saldoNovaConta = scanner.nextDouble();
                scanner.nextLine();

                Conta novaConta = null;
                if (tipoNovaConta == 1) novaConta = new ContaCorrente(saldoNovaConta);
                else if (tipoNovaConta == 2) novaConta = new ContaCDI(saldoNovaConta);
                else if (tipoNovaConta == 3) novaConta = new ContaInvestimentoAutomatico(saldoNovaConta, produtosCadastrados);

                if (novaConta != null) {
                    clientesCadastrados.get(idCli).adicionarConta(novaConta);
                    System.out.println("conta nova vinculada ao cliente");
                } else {
                    System.out.println("tipo de conta errado");
                }
                break;

            default:
                System.out.println("opção errada");
        }
    }

    private static void menuSimulacao() {
        System.out.println("\nsimulação de rendimentos");
        if (clientesCadastrados.isEmpty()) {
            System.out.println("precisa cadastrar um cliente antes");
            return;
        }

        System.out.println("escolha o cliente:");
        for (int i = 0; i < clientesCadastrados.size(); i++) {
            System.out.println(i + " - " + clientesCadastrados.get(i).getNome().toLowerCase());
        }
        System.out.print("índice do cliente: ");
        int indexCli = scanner.nextInt();
        
        if (indexCli < 0 || indexCli >= clientesCadastrados.size()) {
            System.out.println("cliente errado");
            return;
        }
        Cliente clienteSelecionado = clientesCadastrados.get(indexCli);

        System.out.println("escolha a conta de " + clienteSelecionado.getNome().toLowerCase() + ":");
        List<Conta> contasCliente = clienteSelecionado.getContas();
        for (int i = 0; i < contasCliente.size(); i++) {
            String tipoDaConta = contasCliente.get(i).getClass().getSimpleName().toLowerCase();
            System.out.println(i + " - tipo: " + tipoDaConta + " | saldo: r$ " + contasCliente.get(i).getSaldo());
        }
        System.out.print("índice da conta: ");
        int indexConta = scanner.nextInt();

        if (indexConta < 0 || indexConta >= contasCliente.size()) {
            System.out.println("conta errada");
            return;
        }
        Conta contaSelecionada = contasCliente.get(indexConta);

        System.out.println("qual o período da simulação?");
        System.out.println("1. 30 dias\n2. 60 dias\n3. 90 dias\n4. 180 dias");
        System.out.print("sua escolha: ");
        int opDias = scanner.nextInt();

        int dias = 0;
        if (opDias == 1) dias = 30;
        else if (opDias == 2) dias = 60;
        else if (opDias == 3) dias = 90;
        else if (opDias == 4) dias = 180;
        else {
            System.out.println("período errado");
            return;
        }

        System.out.println("\nsimulando para " + dias + " dias");
        double rendimentoLiquido = contaSelecionada.simularRendimento(dias, clienteSelecionado);
        
        System.out.printf("rendimento líquido (já tirando as taxas): r$ %.2f\n", rendimentoLiquido);
        System.out.printf("saldo final previsto: r$ %.2f\n", (contaSelecionada.getSaldo() + rendimentoLiquido));
    }
}