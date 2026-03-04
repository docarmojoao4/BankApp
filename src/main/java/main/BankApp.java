package main;

import dominio.Cliente;
import dominio.Conta;
import dominio.ContaCorrente;
import dominio.RegraDeNegocioException;

import java.util.HashSet;
import java.util.Scanner;

public class BankApp {
    private static Scanner scanner = new Scanner(System.in);
    private static HashSet<Cliente> clientes = new HashSet<>();
    private static HashSet<Conta> contas = new HashSet<>();
    private static int selection = 0;

    static void main() {
        while (selection != 8) {
            menuInicial();

            switch (selection) {
                case 1:
                    try {
                        cadastrarCliente();
                    } catch (RegraDeNegocioException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        abrirConta();
                    } catch (RegraDeNegocioException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        depositar();
                    } catch (RegraDeNegocioException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    try {
                        sacar();
                    } catch (RegraDeNegocioException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 5:
                    try {
                        transferir();
                    } catch (RegraDeNegocioException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 6:
                    try {
                        listarContas();
                    } catch (RegraDeNegocioException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 7:
                    try {
                        infoConta();
                    } catch (RegraDeNegocioException e) {
                        System.out.println(e.getMessage());
                    }

            }
        }
    }

    private static void menuInicial() {
        System.out.println("O que deseja fazer?");
        System.out.println("1 - Cadastrar Cliente");
        System.out.println("2 - Abrir Conta");
        System.out.println("3 - Depositar");
        System.out.println("4 - Sacar");
        System.out.println("5 - Transferir");
        System.out.println("6 - Listar Contas");
        System.out.println("7 - Ver Informações da Conta");
        System.out.println("8 - Sair");
        selection = scanner.nextInt();
        scanner.nextLine();
    }

    private static void cadastrarCliente() {
        System.out.println("Insira o nome do cliente a ser cadastrado:");
        String nome = scanner.nextLine();

        System.out.println("Informe o CPF do cliente:");
        String cpf = scanner.nextLine();

        Cliente cliente = new Cliente(nome, cpf);

        if (clientes.contains(cliente))
            throw new RegraDeNegocioException("Falha ao cadastrar!\nEste CPF já foi cadastrado!\n");

        clientes.add(cliente);
        System.out.println("Cliente cadastrado com sucesso!");
        System.out.println("Nome: " + cliente.getNome());
        System.out.println("CPF: " + cliente.getCpf());

    }

    private static void abrirConta() {
        System.out.println("Insira o número da conta:");
        int numero = scanner.nextInt();

        System.out.println("Insira a agência da conta:");
        String agencia = scanner.next();

        System.out.println("Defina o saldo da conta:");
        double saldo = scanner.nextDouble();

        System.out.println("CPF do titular da conta:");
        String cpfTitular = scanner.next();

        Cliente titular = null;

        for (Cliente cliente : clientes) {
            if (cliente.getCpf().equals(cpfTitular)) {
                titular = cliente;
                break;
            }
        }

        if (titular == null) throw new RegraDeNegocioException("Não existe nenhum cliente cadastrado com este CPF!");

        for (Conta conta : contas) {
            if (conta.getCliente().equals(titular)) {
                throw new RegraDeNegocioException("Este cliente já possui uma conta corrente!");
            }
        }


        ContaCorrente contaCorrente = new ContaCorrente(numero, agencia, saldo, titular);
        if (contas.contains(contaCorrente)) throw new RegraDeNegocioException("Já existe uma conta com esse número!");
        contas.add(contaCorrente);

        System.out.println("Conta Corrente aberta com sucesso!");
        contaCorrente.dadosConta();

    }

    private static void depositar() {
        System.out.println("Insira o número da conta em que deseja fazer o depósito:");
        int numero = scanner.nextInt();

        Conta contaDeposito = null;

        for (Conta conta : contas) {
            if (conta.getNumero() == numero) {
                contaDeposito = conta;
                break;
            }
        }

        if (contaDeposito == null) throw new RegraDeNegocioException("Esta conta não existe!");

        System.out.println("Insira o valor a ser depositado na conta:");
        double valor = scanner.nextInt();
        contaDeposito.depositar(valor);

    }

    private static void sacar() {
        System.out.println("Insira o número da conta da qual deseja sacar:");
        int numero = scanner.nextInt();

        Conta contaSaque = null;

        for (Conta conta : contas) {
            if (conta.getNumero() == numero) {
                contaSaque = conta;
                break;
            }
        }

        if (contaSaque == null) throw new RegraDeNegocioException("Esta conta não existe!");

        System.out.println("Informe o valor do saque:");
        double valor = scanner.nextDouble();
        contaSaque.sacar(valor);

    }


    private static void transferir() {
        System.out.println("Informe o número da conta que irá realizar a transferência: ");
        int numeroRemetente = scanner.nextInt();

        Conta contaRemetente = null;
        Conta contaDestinatario = null;

        for (Conta conta : contas) {
            if (conta.getNumero() == numeroRemetente) {
                contaRemetente = conta;
                break;
            }
        }

        if (contaRemetente == null) throw new RegraDeNegocioException("Conta Remetente não existe!");

        System.out.println("Informe o número da conta em que deseja depositar:");
        int numeroDestinatario = scanner.nextInt();


        for (Conta conta : contas) {
            if (conta.getNumero() == numeroDestinatario) {
                contaDestinatario = conta;
                break;
            }
        }

        if (contaDestinatario == null) throw new RegraDeNegocioException("Conta Destinatária não existe!");

        System.out.println("Informe o valor da transferência:");
        System.out.println("Saldo da conta remetente:" + contaRemetente.getSaldo());
        double valor = scanner.nextDouble();

        contaRemetente.transferir(valor, contaDestinatario);


    }

    private static void listarContas() {
        if (contas.isEmpty()) throw new RegraDeNegocioException("Não existem contas cadastradas!");

        for (Conta conta : contas) {
            conta.dadosConta();
            System.out.println("-----------------------");
        }

    }

    private static void infoConta() {
        System.out.println("Informe o número da conta que deseja consultar:");
        int numero = scanner.nextInt();
        Conta contaConsulta = null;

        for (Conta conta : contas) {
            if (conta.getNumero() == numero) {
                contaConsulta = conta;
                break;
            }
        }
        if (contaConsulta == null) throw new RegraDeNegocioException("Este número de conta não existe!");
        contaConsulta.dadosConta();
    }
}
