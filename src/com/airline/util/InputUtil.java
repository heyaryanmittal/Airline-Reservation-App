package com.airline.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputUtil {
    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    public static java.sql.Date readDate(String prompt) {
        while (true) {
            try {
                System.out.print(prompt + " (yyyy-mm-dd): ");
                String input = scanner.nextLine().trim();
                LocalDate localDate = LocalDate.parse(input, DATE_FORMATTER);
                return java.sql.Date.valueOf(localDate);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use yyyy-mm-dd.");
            }
        }
    }

    public static java.sql.Timestamp readDateTime(String prompt) {
        while (true) {
            try {
                System.out.print(prompt + " (yyyy-mm-dd HH:mm:ss): ");
                String input = scanner.nextLine().trim();
                return java.sql.Timestamp.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid timestamp format. Please use yyyy-mm-dd HH:mm:ss.");
            }
        }
    }
}
