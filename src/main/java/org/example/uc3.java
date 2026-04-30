package org.example;

import java.util.Scanner;

public class uc3 {

    public static int getUserSlot() {
        Scanner sc = new Scanner(System.in);
        int slot;

        System.out.print("Enter a slot number (1-9): ");
        slot = sc.nextInt();

        return slot;
    }

    public static void main(String[] args) {
        System.out.println("UC3: Accept User Slot Input (1-9)\n");

        int slot = getUserSlot();

        System.out.println("You selected slot: " + slot);
    }
}
