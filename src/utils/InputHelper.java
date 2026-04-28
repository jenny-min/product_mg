package utils;

import java.util.Scanner;

public class InputHelper {
    public static String inputString(Scanner scanner, String message) {
        while (true) {
            System.out.println(message);
            String input = scanner.nextLine();

            if (input.trim().isEmpty()) {
                System.err.println("Không được để trống1");
            } else {
                return input;
            }
        }
    }

    public static double inputDouble(Scanner scanner, String message) {
        while (true) {
            System.out.println(message);
            String input = scanner.nextLine();

            if (input.trim().isEmpty()) {
                System.err.println("Không được để trống");
                continue;
            }
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.err.println("Vui lòng nhập số");
            }
        }
    }

    public static int inputInt(Scanner scanner, String message) {
        while (true) {
            System.out.println(message);
            String input = scanner.nextLine();

            if (input.trim().isEmpty()) {
                System.err.println("Không được để trống");
                continue;
            }

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.err.println("Phải nhập số nguyên");
            }
        }
    }
}
