package com.sgp.testes;

import java.util.Scanner;

import com.sgp.modelos.Carro;
import com.sgp.util.CarroValidacoes;

public class TesteAcessoMenu {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Carro carro = new Carro("Teste", 2020);
        int opcao;

        do {

            imprimirMenu();
            
            opcao = recebeOp(scanner);

            switch (opcao) {
                case 1:
                    System.out.println(carro.toString());
                    break;
                case 2:
                    alterarModelo(carro, scanner);
                    break;
                case 3:
                    alterarAno(carro, scanner);
                    break;
                case 4:
                    carro.exibirInfo();
                    break;
                case 5:
                    alterarQuilometragem(carro, scanner);
                    break;
                case 0:
                    System.out.println("Programa finalizado!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }

    public static void imprimirMenu() {
        System.out.println("\n=== Menu de Acesso ===");
        System.out.println("1. Mostrar dados do carro");
        System.out.println("2. Alterar modelo");
        System.out.println("3. Alterar ano");
        System.out.println("4. Mostrar informações");
        System.out.println("5. Alterar quilometragem");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static int recebeOp(Scanner scanner){
        int opcao;
        try {
            opcao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite um número válido!");
            opcao = -1;
        }
        return opcao;
    }

    public static void alterarModelo(Carro carro, Scanner scanner) {
        System.out.print("Digite o novo modelo: ");
        String novoModelo = scanner.nextLine();
        if (CarroValidacoes.validarString(scanner, "") != null) {
            carro.setModelo(novoModelo);
            System.out.println("Modelo alterado com sucesso!");
        } else {
            System.out.println("Erro: modelo inválido.");
        }
    }

    public static void alterarAno(Carro carro, Scanner scanner) {
        System.out.print("Digite o novo ano: ");
        try {
            int novoAno = Integer.parseInt(scanner.nextLine());
            if (CarroValidacoes.validarAno(novoAno)) {
                carro.setAno(novoAno);
                System.out.println("Ano alterado com sucesso!");
            } else {
                System.out.println("Erro: ano inválido.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: digite um número inteiro válido!");
        }
    }

    public static void alterarQuilometragem(Carro carro, Scanner scanner) {
        System.out.print("Digite a nova quilometragem: ");
        try {
            int novaKm = Integer.parseInt(scanner.nextLine());
            if (CarroValidacoes.validarQuilometragem(novaKm)) {
                carro.setQuilometragem(novaKm);
                System.out.println("Quilometragem alterada com sucesso!");
            } else {
                System.out.println("Erro: quilometragem inválida.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: digite um número válido!");
        }
    }
}