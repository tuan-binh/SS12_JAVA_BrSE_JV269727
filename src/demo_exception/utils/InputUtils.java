package demo_exception.utils;

import java.util.Scanner;

public class InputUtils {
    public static int getInteger(Scanner sc) {
        do {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.err.println("Vui lòng nhập số nguyên: ");
            }
        } while (true);
    }

    public static double getDouble(Scanner sc) {
        do {
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e){
                System.err.println("Vui lòng nhập số thực: ");
            }
        } while (true);
    }
}
