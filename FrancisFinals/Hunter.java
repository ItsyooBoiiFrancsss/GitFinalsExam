package FrancisFinals;

public class Hunter extends FinalCharacter {
    private boolean aimedShotActive = false;
    private int deflectTurnsRemaining = 0;

    public Hunter(String name) {
        super(name, 130, 120, 70);
    }

    @Override
    public void primarySkill(FinalCharacter target) {
        if (mp < 30) {
            System.out.println(name + " doesn’t have enough MP for Aimed Shot!");
            return;
        }
        mp -= 30;
        aimedShotActive = true;
        System.out.println(name + " readies an Aimed Shot! 🎯 Next attack deals massive damage!");
    }

    @Override
    public void secondarySkill(FinalCharacter target) {
        if (mp < 30) {
            System.out.println(name + " doesn’t have enough MP for Deflect!");
            return;
        }
        mp -= 30;
        deflectTurnsRemaining = 3;
        System.out.println(name + " activates Deflect! 🌀 Can dodge the next 3 physical attacks!");
    }

    @Override
    public void attack(FinalCharacter target) {
        int baseDamage = 35;
        int damage = aimedShotActive ? (int) (baseDamage * 1.8) : baseDamage;
        target.takeDamage(damage);
        System.out.println(name + " fires an arrow at " + target.name + " for " + damage + " damage!");

        if (aimedShotActive) {
            System.out.println("💥 Aimed Shot empowered the attack!");
            aimedShotActive = false;
        }
    }

    @Override
    public void takeDamage(int damage) {
        if (deflectTurnsRemaining > 0) {
            if (Math.random() < 0.7) {
                System.out.println(name + " dodges the attack! 🌀");
                deflectTurnsRemaining--;
                return;
            } else {
                System.out.println(name + " fails to dodge!");
                deflectTurnsRemaining--;
            }
        }
        super.takeDamage(damage);
    }
}
