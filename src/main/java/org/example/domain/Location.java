package org.example;

import java.util.Scanner;

public class Location {

    static Scanner scanner = new Scanner(System.in);

    static boolean swordFound = false;

    static boolean keyFound = false;

    public static void village() {

        while (true) {

            Utils.showPlayerStats();
            Utils.print("""
                    ================== Cozy Home Village =================
                    You ae in you peaceful village surrounded by lush forests and rolling hills.
                    The villagers are friendly and welcoming, always ready to share stories and offer help to travelers.
                    """);
            Utils.print("1 - Go to forest");
            Utils.print("2 - Go to tavern");
            Utils.print("2 - View inventory");
            Utils.print("3 - Quit");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    forest();
                    break;
                case 2:
                    Inventory.showInventory();
                    break;
                case 3:
                    getDrunk();
                case 4:
                    System.exit(0);

                default:
                    Utils.print("Invalid choice.");
            }
        }
    }



    public static void forest() {

        Utils.print();
        Utils.print("You enter the forest.");

        if (!swordFound) {

            Utils.print("You found an Iron Sword!");
            Utils.print("Damage +5");

            Inventory.addItem("Iron Sword");

            Player.damage += 5;

            swordFound = true;
        }

        while (true) {

            Utils.print();
            Utils.print("1 - Enter cave");
            Utils.print("2 - Return to village");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    cave();
                    return;

                case 2:
                    return;

                default:
                    Utils.print("Invalid choice.");
            }
        }
    }

    public static void cave() {

        Utils.print();
        Utils.print("You enter a dark cave.");

        boolean victory = Combat.fightGoblin();

        if (!victory) {

            gameOver();
            return;
        }

        if (!keyFound) {

            Utils.print();
            Utils.print("The goblin dropped a Silver Key!");

            Inventory.addItem("Silver Key");

            keyFound = true;
        }

        castle();
    }

    public static void castle() {

        Utils.print();
        Utils.print("You arrive at the castle.");

        if (keyFound) {

            Utils.print("You use the Silver Key.");
            Utils.print("The gate opens.");
            Utils.print();
            Utils.print("YOU FOUND THE GOLDEN CROWN!");
            Utils.print("YOU WIN!");

        }
        else {

            Utils.print("The gate is locked.");
        }
    }


    private static void getDrunk() {
        Utils.print("""
        You decide to get drunk at the local tavern. You spend the night drinking and partying with the villagers.
        The next morning, you wake up with a terrible hangover and realize that you missed out on an adventure.
        """);
        gameOver();
    }


    public static void gameOver() {

        Utils.print();
        Utils.print("===== GAME OVER =====");

        System.exit(0);
    }
}
