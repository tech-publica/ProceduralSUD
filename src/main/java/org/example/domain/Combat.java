package org.example.domain;

import org.example.utils.OutputUtils;

import java.util.Random;

public class Combat {

    static Random random = new Random();

    public static boolean fightGoblin() {

        int goblinHp = 40;
        int goblinDamage = 8;
        int goblinDodge = 10;

        OutputUtils.print();
        OutputUtils.print("A goblin attacks!");
        OutputUtils.print();

        for (int turn = 1; Player.hp > 0 && goblinHp > 0; turn++) {

            OutputUtils.print("===== TURN " + turn + " =====");

            // PLAYER ATTACK

            int playerRoll = random.nextInt(100);

            if (playerRoll > goblinDodge) {

                OutputUtils.print("You hit the goblin!");

                goblinHp -= Player.damage;

                OutputUtils.print("Goblin HP: " + goblinHp);

            }
            else {

                OutputUtils.print("The goblin dodges!");
            }

            // GOBLIN DEFEATED

            if (goblinHp <= 0) {

                OutputUtils.print();
                OutputUtils.print("You defeated the goblin!");

                return true;
            }

            // GOBLIN ATTACK

            int goblinRoll = random.nextInt(100);

            if (goblinRoll > Player.dodge) {

                OutputUtils.print("The goblin hits you!");

                Player.hp -= goblinDamage;

                OutputUtils.print("Player HP: " + Player.hp);

            }
            else {

                OutputUtils.print("You dodge the attack!");
            }

            // PLAYER DEFEATED

            if (Player.hp <= 0) {

                Player.alive = false;

                OutputUtils.print();
                OutputUtils.print("You died!");

                return false;
            }

            OutputUtils.print();
        }

        return false;
    }
}