package FrancisFinals;

public class Warrior extends FinalCharacter {
    private boolean bloodthirstActive = false;
    private int shieldTurnsRemaining = 0;

    public Warrior(String name) {
        super(name, 160, 100, 60);
    }

    @Override
    public void primarySkill(FinalCharacter target) {
        if (mp < 30) {
            System.out.println(name + " doesn’t have enough MP for Bloodthirst!");
            return;
        }
        mp -= 30;
        bloodthirstActive = true;
        System.out.println(name + " enters a rage! 💢 Next attack heals 50% of damage dealt!");
    }

    @Override
    public void secondarySkill(FinalCharacter target) {
        if (mp < 50) {
            System.out.println(name + " doesn’t have enough MP for Shield Block!");
            return;
        }
        mp -= 50;
        shieldTurnsRemaining = 2;
        System.out.println(name + " raises their shield! 🛡 Damage reduced by 40% for 2 turns!");
    }

    @Override
    public void attack(FinalCharacter target) {
        int damage = 40;
        target.takeDamage(damage);
        System.out.println(name + " slashes " + target.name + " for " + damage + " damage!");

        if (bloodthirstActive) {
            int healAmount = damage / 2;
            hp = Math.min(maxHP, hp + healAmount);
            System.out.println("💉 Bloodthirst restores " + healAmount + " HP!");
            bloodthirstActive = false;
        }
    }

    @Override
    public void takeDamage(int damage) {
        if (shieldTurnsRemaining > 0) {
            damage *= 0.6;
            shieldTurnsRemaining--;
            System.out.println(name + "'s Shield Block reduces the damage!");
        }
        super.takeDamage(damage);
    }
}
