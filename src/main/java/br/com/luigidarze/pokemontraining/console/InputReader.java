package br.com.luigidarze.pokemontraining.console;

import java.util.Scanner;

public class InputReader {
    private final Scanner scanner;

    public InputReader() {
        this.scanner = new Scanner(System.in);
    }

    public String readString(String message) {
        while (true) {
            System.out.print(message + ": ");
            String input = scanner.nextLine();
            if (!input.isBlank()) {
                return input;
            }
            System.out.println("Valor não pode ser vazio");
        }

    }

    public String readOptionalString(String message) {
        System.out.print(message + ": ");
        String input = scanner.nextLine();
        if (input.isBlank()) {
            return null;
        }
        return input;
    }

    public int readInt(String message) {
        while (true) {
            System.out.print(message + ": ");
            try {
                int input = Integer.parseInt(scanner.nextLine());
                return input;
            } catch (NumberFormatException e) {
                System.out.println("Erro - Valor digitado não é válido");
            }
        }
    }

    public int readPositiveInt(String message) {
        while (true) {
            int input = readInt(message);
            if (input > 0) {
                return input;
            } else {
                System.out.println("Erro - O número precisa ser maior do que 0.");
            }
        }
    }

    public int readIntInRange(String message, int min, int max) {
        while (true) {
            int input = readInt(message);
            if (input >= min && input <= max) {
                return input;
            } else {
                System.out.println("Erro - O número deve estar no intervalo " + min + " ~ " + max + ".");
            }
        }
    }

    public long readLong(String message) {
        while (true) {
            System.out.print(message + ": ");
            try {
                long input = Long.parseLong(scanner.nextLine());
                return input;
            } catch (NumberFormatException e) {
                System.out.println("Erro - Valor digitado não é válido");
            }
        }
    }
}
