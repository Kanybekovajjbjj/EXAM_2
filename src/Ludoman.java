import java.util.Random;

public class Ludoman extends Hero {
    public Ludoman(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.LUDOMAN);


    }

    public void applySuperPower(Boss boss, Hero[] heroes) {
        Random random = RPG_Game.random;
        int dice_1 = random.nextInt(6) + 1;
        int dice_2 = random.nextInt(6) + 1;


        if (dice_1 == dice_2) {
            int damage = dice_1 * dice_2;
            boss.setHealth(boss.getHealth() - damage);
            System.out.println(this.getName() + "бросает две игральные кости--- " + dice_1 + " и " + dice_2
                    + " и делает удар боссу на  " + damage);

        } else {
            int damage = dice_1 + dice_2;
            for (Hero hero : heroes) {
                if (hero != this && hero.getHealth() > 0) {
                    hero.setHealth(hero.getHealth() - damage);
                    System.out.println(this.getName() + " бросает две игральные кости--- "
                            + dice_1 + " и " + dice_2
                            + " и случайно ударил " + hero.getName() + " на " + damage);

                }

            }
        }
    }
}