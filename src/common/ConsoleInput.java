package common;

import java.util.Scanner;

public final class ConsoleInput {
    private ConsoleInput() {
    }

    public static int readInt(Scanner scanner, String label) {
        while (true) {
            System.out.print(label);
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Giá trị không hợp lệ, vui lòng nhập lại.");
            }
        }
    }

    public static double readDouble(Scanner scanner, String label) {
        while (true) {
            System.out.print(label);
            String line = scanner.nextLine();
            try {
                return Double.parseDouble(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Giá trị không hợp lệ, vui lòng nhập lại.");
            }
        }
    }

    public static String readRequired(Scanner scanner, String label) {
        while (true) {
            System.out.print(label);
            String line = scanner.nextLine();
            if (line.trim().isEmpty()) {
                System.out.println("Giá trị không được để trống, vui lòng nhập lại.");
            } else {
                return line.trim();
            }
        }
    }
}
