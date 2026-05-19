package org.example.utils;

import org.example.domain.Player;

public class OutputUtils {

    public static void print(String message) {
        System.out.println(message);
    }

    public static void print() {
        System.out.println();
    }

    public static void printTitle() {

        OutputUtils.print("=================================");
        OutputUtils.print("      THE LOST KINGDOM");
        OutputUtils.print("=================================");
        OutputUtils.print();
    }

    public static void showPlayerStats() {

        OutputUtils.print();
        OutputUtils.print("===== PLAYER =====");
        OutputUtils.print("HP: " + Player.hp);
        OutputUtils.print("Damage: " + Player.damage);
        OutputUtils.print("Dodge: " + Player.dodge);
    }
}
