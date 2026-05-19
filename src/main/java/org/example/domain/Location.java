package org.example.domain;

import org.example.utils.OutputUtils;

import java.util.Scanner;

public class Location {

    static Scanner scanner = new Scanner(System.in);

    static boolean swordFound = false;

    static boolean keyFound = false;

    public static void village() {

        boolean firstVisit=true;

        while (true) {

            OutputUtils.showPlayerStats();
            if(firstVisit) {
                OutputUtils.print("""
                    ================== Cozy Home Village =================
                             You are in you peaceful village surrounded by lush forests and rolling hills.
                    The villagers are friendly and welcoming, always ready to share stories and offer help to travelers.
                    """);
                firstVisit = false;
            } else {
                OutputUtils.print("You're back to the old village");
            }

            OutputUtils.print("1 - Go to forest");
            OutputUtils.print("2 - Go to tavern");
            OutputUtils.print("3 - Go to castle");
            OutputUtils.print("4 - View inventory");
            OutputUtils.print("5 - Quit");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    forest();
                    break;
                case 2:
                    getDrunk();
                    break;
                case 3:
                    castle();
                    break;
                case 4:
                    Inventory.showInventory();
                    break;
                case 5:
                    System.exit(0);
                default:
                    OutputUtils.print("Invalid choice.");
            }
        }
    }



    public static void forest() {

        OutputUtils.print();
        OutputUtils.print("You enter the forest.");

        if (!swordFound) {

            OutputUtils.print("You found an Iron Sword!");
            OutputUtils.print("Damage +5");

            Inventory.addItem("Iron Sword");

            Player.damage += 5;

            swordFound = true;
        }

        while (true) {

            OutputUtils.print();
            OutputUtils.print("1 - Enter cave");
            OutputUtils.print("2 - Return to village");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    cave();
                    return;

                case 2:
                    return;

                default:
                    OutputUtils.print("Invalid choice.");
            }
        }
    }

    public static void cave() {

        OutputUtils.print();
        OutputUtils.print("You enter a dark cave.");

        boolean victory = Combat.fightGoblin();

        if (!victory) {

            gameOver();
            return;
        }

        if (!keyFound) {

            OutputUtils.print();
            OutputUtils.print("The goblin dropped a Silver Key!");

            Inventory.addItem("Silver Key");

            keyFound = true;
        }

        castle();
    }

    public static void castle() {

        OutputUtils.print();
        OutputUtils.print("You arrive at the castle.");

        if (keyFound) {

            OutputUtils.print("You use the Silver Key.");
            OutputUtils.print("The gate opens.");
            OutputUtils.print();
            OutputUtils.print("YOU FOUND THE GOLDEN CROWN!");
            OutputUtils.print("YOU WIN!");

        }
        else {

            OutputUtils.print("The gate is locked.");
        }
    }


    private static void getDrunk() {
        OutputUtils.print("""
        You decide to get drunk at the local tavern. You spend the night drinking and partying with the villagers.
        The next morning, you wake up with a terrible hangover and realize that you missed out on an adventure.
        """);
        gameOver();
    }


    public static void gameOver() {

        OutputUtils.print();
        OutputUtils.print("===== GAME OVER =====");

        System.exit(0);
    }
}
