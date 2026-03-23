package main.java.com.carrovalidacoes.validacoes;

import java.util.Scanner;

public class CarroValidacoes {

    public static boolean validarAno(int ano) {
        if (ano >= 1900 && ano <= 2026) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean validarQuilometragem(int km) {
        if (km >= 0) {
            return true;
        } else {
            return false;
        }
    }

    public static String validarString(Scanner scanner, String mensagem) {
        String texto = "";

        while (texto.equals("")) {
            System.out.print(mensagem);
            texto = scanner.nextLine();

            if (texto.equals("")) {
                System.out.println("Erro: não pode ficar vazio.");
            }
        }

        return texto;
    }

    public static int validarInteiro(Scanner scanner, String mensagem, int min, int max) {
        int numero = 0;
        boolean valido = false;

        while (!valido) {
            System.out.print(mensagem);

            try {
                numero = Integer.parseInt(scanner.nextLine());

                if (numero >= min && numero <= max) {
                    valido = true;
                } else {
                    System.out.println("Erro: número fora do limite.");
                }

            } catch (Exception e) {
                System.out.println("Erro: digite um número válido.");
            }
        }

        return numero;
    }
}