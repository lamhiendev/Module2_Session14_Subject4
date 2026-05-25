package presentation;

import model.InvalidPhoneNumberLengthException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class main_sdt {
    static void main() {
        List<String> validPhones = new ArrayList<>();
        List<String> invalidPhonesWithReason = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào chuỗi các số điện thoại (phân tách bằng dấu phẩy):");
        String input = sc.nextLine();


        String[] rawPhones = input.split(",");


        for (String rawPhone : rawPhones) {

            String phone = rawPhone.trim();


            if (phone.isEmpty())
                continue;

            try {
                InvalidPhoneNumberLengthException.validatePhoneNumber(phone);
                validPhones.add(phone);
            } catch (InvalidPhoneNumberLengthException e) {
                invalidPhonesWithReason.add(phone + " : " + e.getMessage());
            }
        }


        System.out.println("\n========================================");

        System.out.println("Số điện thoại hợp lệ:");
        if (validPhones.isEmpty()) {
            System.out.println("  (Không có)");
        } else {
            for (String validPhone : validPhones) {
                System.out.println(" - " + validPhone);
            }
        }

        System.out.println("\nSố điện thoại không hợp lệ:");
        if (invalidPhonesWithReason.isEmpty()) {
            System.out.println("  (Không có)");
        } else {
            for (String invalidPhone : invalidPhonesWithReason) {
                System.out.println(" - " + invalidPhone);
            }
        }

        System.out.println("========================================");
        sc.close();

    }
}
