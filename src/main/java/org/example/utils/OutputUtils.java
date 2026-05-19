package org.example;

public class Utils {

    public static void print(String message) {
        System.out.println(message);
    }

    public static void print() {
        System.out.println();
    }

    public static void printTitle() {

        Utils.print("=================================");
        Utils.print("      THE LOST KINGDOM");
        Utils.print("=================================");
        Utils.print();
    }

    public static void showPlayerStats() {

        Utils.print();
        Utils.print("===== PLAYER =====");
        Utils.print("HP: " + Player.hp);
        Utils.print("Damage: " + Player.damage);
        Utils.print("Dodge: " + Player.dodge);
    }
}
