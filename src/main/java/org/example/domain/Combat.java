package org.example;

import java.util.Random;

public class Combat {

    static Random random = new Random();

    public static boolean fightGoblin() {

        int goblinHp = 40;
        int goblinDamage = 8;
        int goblinDodge = 10;

        Utils.print();
        Utils.print("A goblin attacks!");
        Utils.print();

        for (int turn = 1;
             Player.hp > 0 && goblinHp > 0;
             turn++) {

            Utils.print("===== TURN " + turn + " =====");

            // PLAYER ATTACK

            int playerRoll = random.nextInt(100);

            if (playerRoll > goblinDodge) {

                Utils.print("You hit the goblin!");

                goblinHp -= Player.damage;

                Utils.print("Goblin HP: " + goblinHp);

            }
            else {

                Utils.print("The goblin dodges!");
            }

            // GOBLIN DEFEATED

            if (goblinHp <= 0) {

                Utils.print();
                Utils.print("You defeated the goblin!");

                return true;
            }

            // GOBLIN ATTACK

            int goblinRoll = random.nextInt(100);

            if (goblinRoll > Player.dodge) {

                Utils.print("The goblin hits you!");

                Player.hp -= goblinDamage;

                Utils.print("Player HP: " + Player.hp);

            }
            else {

                Utils.print("You dodge the attack!");
            }

            // PLAYER DEFEATED

            if (Player.hp <= 0) {

                Player.alive = false;

                Utils.print();
                Utils.print("You died!");

                return false;
            }

            Utils.print();
        }

        return false;
    }
}