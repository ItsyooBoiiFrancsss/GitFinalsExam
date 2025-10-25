package FrancisFinals;

import java.util.Scanner;

public abstract class FinalCharacter {
    protected String name;
    protected int maxHP, hp, maxMP, mp, maxSP, sp;
    protected int healingPotions = 1, manaPotions = 1;
    protected boolean defending = false;
    protected int level = 1, exp = 0;

    public FinalCharacter(String name, int hp, int mp, int sp) {
        this.name = name;
        this.maxHP = hp;
        this.hp = hp;
        this.maxMP = mp;
        this.mp = mp;
        this.maxSP = sp;
        this.sp = sp;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void attack(FinalCharacter target) {
        if (sp < 2) {
            System.out.println(name + " doesn’t have enough SP to attack!");
            return;
        }
        sp -= 2;

        int damage = 15 + (int) (Math.random() * 10);
        if (Math.random() < 0.1) { // critical
            damage *= 2;
            System.out.println("🔥 CRITICAL HIT!");
        } else if (Math.random() < 0.1) { // miss
            System.out.println("❌ " + name + " misses the attack!");
            return;
        }

        if (target.defending) damage /= 2;
        target.takeDamage(damage);
        System.out.println(name + " attacks " + target.name + " for " + damage + " damage!");
    }

    public void defend() {
        if (sp < 3) {
            System.out.println(name + " doesn’t have enough SP to defend!");
            return;
        }
        sp -= 3;
        defending = true;
        System.out.println(name + " takes a defensive stance! 🛡");
    }

    public void useItem(Scanner sc) {
        System.out.println("\n-- 🎒 Use Item --");
        System.out.println("1. Healing Potion (" + healingPotions + ")");
        System.out.println("2. Mana Potion (" + manaPotions + ")");
        System.out.print("Choose: ");
        int choice = sc.nextInt();

        if (choice == 1 && healingPotions > 0) {
            int heal = 40;
            hp = Math.min(maxHP, hp + heal);
            healingPotions--;
            System.out.println(name + " healed for " + heal + " HP! ❤️");
        } else if (choice == 2 && manaPotions > 0) {
            int restore = 30;
            mp = Math.min(maxMP, mp + restore);
            manaPotions--;
            System.out.println(name + " restored " + restore + " MP! 🔵");
        } else {
            System.out.println("❌ No potions available!");
        }
    }

    public void getPotion() {
        if (Math.random() < 0.5) {
            healingPotions++;
            System.out.println("🎁 You found a Healing Potion!");
        } else {
            manaPotions++;
            System.out.println("🎁 You found a Mana Potion!");
        }
    }

    public void gainEXP(int amount) {
        exp += amount;
        System.out.println("⭐ You gained " + amount + " EXP!");
        if (exp >= level * 100) {
            exp -= level * 100;
            level++;
            maxHP += 10;
            maxMP += 5;
            maxSP += 5;
            hp = maxHP;
            mp = maxMP;
            sp = maxSP;
            System.out.println("⬆ LEVEL UP! You are now Level " + level + "!");
        }
    }

    public void restoreResources() {
        sp = Math.min(maxSP, sp + 5);
        defending = false;
    }

    public void takeDamage(int damage) {
        hp -= damage;
        if (hp < 0) hp = 0;
    }

    public abstract void primarySkill(FinalCharacter target);
    public abstract void secondarySkill(FinalCharacter target);

    public void showStats() {
        System.out.printf("\n[%s] ❤️ %d/%d  🔵 %d/%d  ⚡ %d/%d  (Lv %d)\n",
                name, hp, maxHP, mp, maxMP, sp, maxSP, level);
    }
}
