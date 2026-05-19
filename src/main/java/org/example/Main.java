package org.example;

import org.example.domain.Location;
import org.example.utils.OutputUtils;

public class Main {

    public static void main(String[] args) {

        OutputUtils.printTitle();

        Location.village();

        OutputUtils.print();
        OutputUtils.print("Thanks for playing!");
    }
}
