package com.mycompany.excecutarvendas;

import java.util.InputMismatchException;
import java.util.Scanner;

class VendaException extends Exception {
    public VendaException(String mensagem) {
        super(mensagem);
    }
}

class Venda {
    String produto;
    String categoria;
    double valor;
    int quantidade;

    public Venda(String produto, String categoria, double valor, int quantidade)
            throws VendaException {
        if (valor <= 0 || quantidade <= 0) {
            throw new VendaException("Dados inválidos!");
        }
        this.produto = produto;
        this.categoria = categoria;
        this.valor = valor;
        this.quantidade = quantidade;
    }

    public void realizarVenda() {
        double total = valor * quantidade;

        System.out.println("\n===== VENDA =====");
        System.out.println("Produto: " + produto);
        System.out.println("Categoria: " + categoria);
        System.out.println("Quantidade: " + quantidade);
        System.out.printf("Valor final: R$ %.2f%n", total);
    }
}

public class ExcecutarVendas {

    static void venderBebida(Scanner sc, String produto, double valor, int quantidade)
            throws VendaException {

        System.out.print("Idade do comprador: ");
        int idade = sc.nextInt();
        sc.nextLine();

        if (idade < 18) {
            throw new VendaException("Venda proibida!");
        }

        System.out.print("Bebida espirituosa? (S/N): ");
        String resposta = sc.nextLine();

        if (resposta.equalsIgnoreCase("S")) {
            System.out.print("Nome do cliente: ");
            String cliente = sc.nextLine();
            System.out.println("Cliente: " + cliente);
        }

        Venda bebida = new Venda(produto, "Bebida", valor, quantidade);
        bebida.realizarVenda();
    }

    static void venderMedicamento(Scanner sc, String produto, double valor, int quantidade)
            throws VendaException {

        System.out.print("Idade do comprador: ");
        int idade = sc.nextInt();
        sc.nextLine();

        if (idade < 18) {
            throw new VendaException("Venda proibida!");
        }

        System.out.print("Necessita de receita? (S/N): ");
        String receita = sc.nextLine();

        if (receita.equalsIgnoreCase("S")) {
            throw new VendaException(
                "Venda não permitida!\nA receita deve ser retida pela farmácia.");
        }

        Venda medicamento = new Venda(produto, "Medicamento", valor, quantidade);
        medicamento.realizarVenda();
    }

    static void venderComum(String produto, double valor, int quantidade)
            throws VendaException {

        Venda comum = new Venda(produto, "Produto comum", valor, quantidade);
        comum.realizarVenda();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("===== SISTEMA DE VENDAS =====");
            System.out.println("1 - Bebidas");
            System.out.println("2 - Medicamentos");
            System.out.println("3 - Produtos comuns");

            System.out.print("Escolha: ");
            int opcao = sc.nextInt();
            sc.nextLine();

            System.out.print("Nome do produto: ");
            String produto = sc.nextLine();

            System.out.print("Valor unitário: ");
            double valor = sc.nextDouble();

            System.out.print("Quantidade: ");
            int quantidade = sc.nextInt();

            if (valor <= 0 || quantidade <= 0) {
                throw new VendaException("Dados inválidos!");
            }

            if (opcao == 1) {
                venderBebida(sc, produto, valor, quantidade);
            } else if (opcao == 2) {
                venderMedicamento(sc, produto, valor, quantidade);
            } else if (opcao == 3) {
                venderComum(produto, valor, quantidade);
            } else {
                throw new VendaException("Opção inválida!");
            }

        } catch (VendaException e) {
            System.out.println(e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Erro! Digite os dados corretamente.");
        } finally {
            sc.close();
        }
    }
}