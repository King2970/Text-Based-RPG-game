import java.util.Random;

abstract class abstractEnemy
{
    String name;
    int job;
    int ability;
    int health;
    int damage;
    int speed;
    Element enemyTyping;
    public abstractEnemy(int health, int damage, Element enemyTyping) {
        Random rand =  new Random();
        int speciesInt = rand.nextInt(1,4);
        this.health = health;
        this.damage = damage;
        this.enemyTyping = enemyTyping;
        name = enemyTyping.getName();
        if (speciesInt ==1)
        {
            name = name+" slime";
            ability = 1;
            speed = 0;
        }
        else if (speciesInt ==2)
        {
            name = name+" witch";
            ability = 2;
            speed = 0;

        }
        else
        {
            name = name+" dragon";
            ability = 3;
            speed = 0;

        }
    }
    abstract void takeDamage (int pain, Element playerType);

}

public class Enemy extends abstractEnemy {

    public Enemy(int health, int damage, Element enemyTyping) {
        super(health, damage, enemyTyping);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getJob() {
        return job;
    }

    public void setJob(int job) {
        this.job = job;
    }

    public int getAbility() {
        return ability;
    }

    public void setAbility(int ability) {
        this.ability = ability;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public Element getEnemyTyping() {
        return enemyTyping;
    }

    public void setEnemyTyping(Element enemyTyping) {
        this.enemyTyping = enemyTyping;
    }

    public void takeDamage (int pain, Element playerType)
    {
        int elementBonus= advantageCalculator(playerType,enemyTyping);
        health = health - (pain*elementBonus);
    }

    void useSpecialAbility(Character[] party ) {
        Random rand =  new Random();

        if (ability ==1)
        {
            int randomNumber = rand.nextInt(0,4);
            int bonusDamage = 20;
            System.out.println(name + " uses a powerful melee strike!");
            party[randomNumber].takeDamage(damage + bonusDamage,enemyTyping);
        }
        else if (ability == 2)
        {
            int healAmount = 30;
            System.out.println(name + " uses a healing spell!");
            health += healAmount;
            System.out.println(name + " heals for " + healAmount + " HP.");
        }
        else if (ability ==3)
        {
            System.out.println(name + " launches a breath attack!");
            party[0].takeDamage(damage,enemyTyping);
            party[1].takeDamage(damage,enemyTyping);
            party[2].takeDamage(damage,enemyTyping);
            party[3].takeDamage(damage,enemyTyping);
        }
        else if (ability ==4)
        {
            System.out.println(name + " aims for the heart!");
            int randomNumber = rand.nextInt(0,4);
            party[randomNumber].setHealth(1);
        }
    }

    public String toString() {
        return "Monster:" + name +
                "hp:" + health +
                "Attack:" + damage
                ;
    }

    public static int advantageCalculator(Element atype, Element btype)
    {
        int multiplier=1;

        if(atype.getOffense() == 5||(btype.getDefense() == 1))
        {
             multiplier=2;
        } else if (atype.getOffense() == btype.getDefense())
        {
            multiplier=3;
        }
        return multiplier;
    }
}

class Enemy2 extends abstractEnemy
{
    public Enemy2(int health, int damage, Element enemyTyping) {
        super(health, damage, enemyTyping);
    }
    public void takeDamage (int pain, Element playerType)
    {
        health = health - 1;
    }
}

