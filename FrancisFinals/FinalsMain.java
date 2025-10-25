package FrancisFinals;

import java.util.Random;
import java.util.Scanner;

public class FinalsMain {

    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    public static void main(String[] args) {
        printSlow("***** TEXT-BASED BATTLE ARENA *****", 30);
        System.out.println("\nWelcome, brave fighter!");
        FinalCharacter player = chooseClass();

        int round = 1;

        while (player.isAlive()) {
            System.out.println("\n===========================");
            System.out.println("        ROUND " + round++);
            System.out.println("===========================");

            FinalCharacter enemy = createEnemy();
            battleIntro(enemy);

            while (player.isAlive() && enemy.isAlive()) {
                player.showStats();
                enemy.showStats();

                System.out.println("\n1. ⚔ Attack\n2. 🛡 Defend\n3. 💊 Use Item\n4. 💥 Primary Skill\n5. ✨ Secondary Skill");
                System.out.print("Choose an action: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1 -> player.attack(enemy);
                    case 2 -> player.defend();
                    case 3 -> player.useItem(sc);
                    case 4 -> player.primarySkill(enemy);
                    case 5 -> player.secondarySkill(enemy);
                    default -> System.out.println("Invalid choice!");
                }

                // Enemy’s turn
                if (enemy.isAlive()) {
                    enemyTurn(enemy, player);
                }

                player.restoreResources();
                enemy.restoreResources();
            }

            // Post-battle
            if (player.isAlive()) {
                System.out.println("\n✨ You defeated " + enemy.name + "! ✨");
                player.gainEXP(50 + rand.nextInt(50));
                player.getPotion();
                pause();
            } else {
                System.out.println("\n💀 You have fallen in battle... Game Over.");
            }
        }
    }

    static FinalCharacter chooseClass() {
        System.out.println("\nChoose your class:");
        System.out.println("1. 🏹 Hunter");
        System.out.println("2. ⚔ Warrior");
        System.out.print("Enter number: ");
        int choice = sc.nextInt();

        FinalCharacter chosen = (choice == 2)
                ? new Warrior("Hero Warrior")
                : new Hunter("Hero Hunter");

        printSlow("\nYou have chosen the path of the " + chosen.getClass().getSimpleName() + "!", 40);
        return chosen;
    }

    static FinalCharacter createEnemy() {
        return (rand.nextBoolean())
                ? new Warrior("Enemy Warrior")
                : new Hunter("Enemy Hunter");
    }

    static void enemyTurn(FinalCharacter enemy, FinalCharacter player) {
        int action = rand.nextInt(4);
        switch (action) {
            case 0 -> enemy.attack(player);
            case 1 -> enemy.defend();
            case 2 -> enemy.primarySkill(player);
            case 3 -> enemy.secondarySkill(player);
        }
    }

    static void battleIntro(FinalCharacter enemy) {
        printSlow("\n⚡ A wild " + enemy.name + " appears!", 35);
        String[] intros = {
                "The air grows tense...",
                "You tighten your grip on your weapon.",
                "Your opponent grins confidently.",
                "A fierce glare meets your eyes."
        };
        printSlow(intros[rand.nextInt(intros.length)], 25);
    }

    static void printSlow(String text, int delay) {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            try { Thread.sleep(delay); } catch (InterruptedException ignored) {}
        }
        System.out.println();}
    

    static void pause() {
        System.out.println("\nPress ENTER to continue...");
    }
    }
    
