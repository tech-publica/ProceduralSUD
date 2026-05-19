package org.example;

public class Inventory {

    static String[] items = new String[10];

    static int size = 0;

    public static void addItem(String item) {

        if (size < items.length) {

            items[size] = item;
            size++;

            Utils.print(item + " added to inventory.");
        }
        else {

            Utils.print("Inventory full!");
        }
    }

    public static void showInventory() {

        Utils.print();
        Utils.print("===== INVENTORY =====");

        if (size == 0) {

            Utils.print("Inventory is empty.");
        }

        for (int i = 0; i < size; i++) {

            Utils.print("- " + items[i]);
        }

        Utils.print();
    }
}
