package com.cafepos.ui;

import java.util.Scanner;

/**
 * Utilitas pembacaan input CLI yang aman (anti crash saat salah ketik angka/simbol).
 * Ownership: Anggota 6 (UI Layer, QA & UML).
 */
public class InputHelper {

    private final Scanner scanner;

    public InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public int readInt(String prompt) {
        while (true) {
            String raw = readString(prompt);
            try {
                return Integer.parseInt(raw);
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid. Masukkan bilangan bulat.");
            }
        }
    }

    public long readLong(String prompt) {
        while (true) {
            String raw = readString(prompt);
            try {
                return Long.parseLong(raw);
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid. Masukkan angka yang benar.");
            }
        }
    }

    public boolean readYesNo(String prompt) {
        while (true) {
            String raw = readString(prompt + " (y/n): ").toLowerCase();
            if (raw.equals("y") || raw.equals("yes")) {
                return true;
            }
            if (raw.equals("n") || raw.equals("no")) {
                return false;
            }
            System.out.println("Input tidak valid. Ketik y atau n.");
        }
    }
}
