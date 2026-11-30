package school.sptech.main;

import java.util.Scanner;

public class Console {

    private static final Scanner scanner = new Scanner(System.in);

    private Console() {
    }

    public static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    public static String lerTexto(String mensagem, String atual) {
        String entrada = lerTexto(mensagem + " [" + atual + "]: ");
        return entrada.isEmpty() ? atual : entrada;
    }

    public static int lerInt(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    public static int lerInt(String mensagem, int atual) {
        while (true) {
            String entrada = lerTexto(mensagem + " [" + atual + "]: ");
            if (entrada.isEmpty()) {
                return atual;
            }
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    public static double lerDouble(String mensagem) {
        while (true) {
            try {
                return Double.parseDouble(lerTexto(mensagem).replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido (ex: 1.5).");
            }
        }
    }

    public static double lerDouble(String mensagem, double atual) {
        while (true) {
            String entrada = lerTexto(mensagem + " [" + atual + "]: ");
            if (entrada.isEmpty()) {
                return atual;
            }
            try {
                return Double.parseDouble(entrada.replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido (ex: 1.5).");
            }
        }
    }
}
