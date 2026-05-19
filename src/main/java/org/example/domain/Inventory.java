package org.example.domain;

import org.example.utils.OutputUtils;

public class Inventory {

    static String[] items = new String[10];

    static int size = 0;

    public static void addItem(String item) {

        if (size < items.length) {

            items[size] = item;
            size++;

            OutputUtils.print(item + " added to inventory.");
        }
        else {

            OutputUtils.print("Inventory full!");
        }
    }

    public static void showInventory() {

        OutputUtils.print();
        OutputUtils.print("===== INVENTORY =====");

        if (size == 0) {

            OutputUtils.print("Inventory is empty.");
        }

        for (int i = 0; i < size; i++) {

            OutputUtils.print("- " + items[i]);
        }

        OutputUtils.print();
    }
}
