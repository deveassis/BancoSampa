/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gerenciabanco;

/**
 *
 * @author oassisg - Gabriel Assis
 */
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

class Pessoa {
    private String nome;
    private String sobrenome;
    private String cpf;

    public Pessoa(String nome, String sobrenome, String cpf) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.cpf = cpf;
    }

    public String getNome() { return nome; }
    public String getSobrenome() { return sobrenome; }
    public String getCpf() { return cpf; }
}

class ContaBancaria {
    private Pessoa titular;
    private String numeroConta;
    private double saldo;
    private final String senha;

    public ContaBancaria(Pessoa titular, String senha) {
        int numero = ThreadLocalRandom.current().nextInt(100000, 999999);
        this.numeroConta = String.valueOf(numero);
        this.titular = titular;
        this.saldo = 0.0;
        this.senha = senha;
        System.out.println(" Conta criada com sucesso: " + numeroConta);
    }

    public Pessoa getTitular() { return titular; }
    public String getNumeroConta() { return numeroConta; }
    public double getSaldo() { return saldo; }
    public String getSenha() { return senha; }

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            return true;
        }
        return false;
    }
}

public class GerenciaBanco {
    
    private static void exibirMenu() {
        System.out.println("\nEscolha uma opção:");
        System.out.println("1. Depositar");
        System.out.println("2. Sacar");
        System.out.println("3. Ver Saldo");
        System.out.println("4. Sair");
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US); // Para garantir ponto como separador decimal
        Map<String, ContaBancaria> contas = new HashMap<>();

        ContaBancaria logado = null;

        while (true) {
            System.out.println("\n=== Banco SAMPA ===");

            if (logado == null) {
                // Usuário precisa se autenticar ou criar conta
                System.out.println("Informe seu CPF: ");
                String cpf = sc.nextLine();

                if (contas.containsKey(cpf)) {
                    // Usuário existe, solicitar senha
                    System.out.println("Informe sua Senha: ");
                    String senha = sc.nextLine();
                    ContaBancaria conta = contas.get(cpf);

                    if (conta.getSenha().equals(senha)) {
                        logado = conta;
                        System.out.println(" Login realizado com sucesso! Bem-vindo, " + logado.getTitular().getNome());
                    } else {
                        System.out.println(" Senha incorreta.");
                    }
                } else {
                    // Usuário não existe, criar conta
                    System.out.println("️ Nenhuma conta encontrada. Deseja criar uma conta? (S/N)");
                    String opcao = sc.nextLine().toUpperCase();

                    if (opcao.equals("S")) {
                        System.out.println("Informe seu nome: ");
                        String nome = sc.nextLine();
                        System.out.println("Informe seu sobrenome: ");
                        String sobrenome = sc.nextLine();
                        System.out.println("Informe uma senha de 6 dígitos (números): ");
                        String senha = sc.nextLine();

                        if (!nome.trim().isEmpty() && !sobrenome.trim().isEmpty() &&
                            !cpf.trim().isEmpty() && senha.matches("\\d{6}")) {

                            Pessoa titular = new Pessoa(nome, sobrenome, cpf);
                            ContaBancaria conta = new ContaBancaria(titular, senha);
                            contas.put(cpf, conta);
                            logado = conta;
                        } else {
                            System.out.println("️ Dados inválidos. Certifique-se que todos os campos foram preenchidos e a senha tem 6 dígitos.");
                        }
                    } else {
                        System.out.println("Por favor, tente novamente.");
                    }
                }
            }

            if (logado != null) {
                exibirMenu();

                int opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {
                    case 1:
                        System.out.println("Digite o valor a ser depositado: ");
                        try {
                            double valor = sc.nextDouble();
                            sc.nextLine();
                            logado.depositar(valor);
                            System.out.println(String.format(" Depósito realizado! Saldo atual: R$ %.2f", logado.getSaldo()));
                        } catch (InputMismatchException e) {
                            System.out.println("️ Valor inválido. Use números, ex: 22.40");
                            sc.nextLine();
                        }
                        break;

                    case 2:
                        System.out.println("Digite o valor a ser sacado: ");
                        try {
                            double valor = sc.nextDouble();
                            sc.nextLine();
                            if (logado.sacar(valor)) {
                                System.out.println(String.format(" Saque realizado! Saldo atual: R$ %.2f", logado.getSaldo()));
                            } else {
                                System.out.println("️ Saldo insuficiente.");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("️ Valor inválido. Use números, ex: 22.40");
                            sc.nextLine();
                        }
                        break;

                    case 3:
                        System.out.println("Titular: " + logado.getTitular().getNome() + " " + logado.getTitular().getSobrenome());
                        System.out.println("Número da conta: " + logado.getNumeroConta());
                        System.out.println(String.format("Saldo atual: R$ %.2f", logado.getSaldo()));
                        break;

                    case 4:
                        System.out.println("Saindo da conta, obrigado por usar o Banco SAMPA. Até logo!...");
                        logado = null;
                        break;

                    default:
                        System.out.println("️ Opção inválida!");
                }
            }
        }
    }
}