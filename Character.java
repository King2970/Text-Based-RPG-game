import java.util.Random;

abstract class abstractCharacter
{
    String name;
    int job;
    int ability;
    int health;
    int damage;
    int speed;
    int ID;
    Element playerType;
    public abstractCharacter(String name, int job, int ability, int health, int damage, int speed) {
        this.name = name;
        this.job = job;
        this.ability = ability;
        this.health = health;
        this.damage = damage;
        this.speed = speed;
        playerType = new Element(1,1);
    }
}
public class Character extends abstractCharacter {


    //Constructor
    public Character(String name, int job, int ability, int health, int damage, int speed)
    {
        super(name, job, ability, health, damage, speed);
    }

    //Constructor for loading existing character.
    public Character(String name, int job, int ability, int health, int damage, int speed, Element playerType) {
        super(name, job, ability, health, damage, speed);
        this.playerType = playerType;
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

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public Element getPlayerType() {
        return playerType;
    }

    public void setPlayerType(Element playerType) {
        this.playerType = playerType;
    }

    public String toString() {
        return "Character:" + name +
                " job number:" + job +
                " skill number:" + ability +
                " hp:" + health +
                " Attack:" + damage +
                " speed:" + speed +
                " Element:" + playerType.getName()
                ;
    }

    public void takeDamage (int pain,Element enemyTyping)
    {
        int multiplier = advantageCalculator(enemyTyping,playerType);
        health = health - (pain*multiplier);
    }
    
    void useSpecialAbility(Enemy monster) {
        useAbility(getAbility(),monster);
    }

    void useClassAbility(Enemy monster) {
        useAbility((getJob()*-1),monster);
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

    void useAbility(int skillNumber, Enemy monster) {
        if (skillNumber ==-1)
        {
            System.out.println(name + " uses a powerful melee technique: Haymaker!");
            monster.takeDamage(damage + speed,playerType);
        }
        else if (skillNumber ==-2 )
        {
            System.out.println(name + " uses a deceptive skill: Power redirect!");
            monster.takeDamage(monster.getDamage(),monster.getEnemyTyping());
        }
        else if (skillNumber ==-3)
        {
            System.out.println(name + " uses a light spell: Holy!");
            Random rand = new Random();
            int fireDamage = rand.nextInt(0,60);
            Element spellType= new Element(1,0);
            monster.takeDamage(speed+fireDamage,spellType);
        }
        else if (skillNumber == -4)
        {
            System.out.println(name + " throws a capture net");
            Random rand = new Random();
            int captureChance = rand.nextInt(30,100);
            if (captureChance>= monster.getHealth())
            {
                damage += monster.getDamage();
                if (monster.getName().equalsIgnoreCase("goblin"))
                {
                    damage = damage + monster.getDamage();
                    job = 101;
                    monster.setHealth(0);
                }
                if (monster.getName().equalsIgnoreCase("witch"))
                {
                    speed = speed + monster.getDamage();
                    job = 102;
                    monster.setHealth(0);
                }
                if (monster.getName().equalsIgnoreCase("dragon"))
                {
                    damage = damage + monster.getDamage();
                    speed = speed + monster.getDamage();
                    playerType = monster.getEnemyTyping();
                    job = 103;
                    monster.setHealth(0);
                }
                if (monster.getAbility()>3)
                {
                    System.out.println("Monster cannot be captured");
                    damage -= monster.getDamage();

                }
            }
            else
            {
                System.out.println("Failed to capture");
            }
        }
        else if (skillNumber == -101)
        {
            System.out.println(name + " and their slime attack in unison: Reckless Slash!");
            Random rand = new Random();
            int unisonDamage = rand.nextInt(0,60);
            monster.takeDamage(damage+speed+unisonDamage,playerType);
            setHealth(health-unisonDamage);
        }
        else if (skillNumber == -102)
        {
            System.out.println(name + " and their witch attack in unison: Antipode Bomb!");
            Random rand = new Random();
            int fireDamage = rand.nextInt(0,60);
            Element spellType= new Element(5,0);

            monster.takeDamage(speed+fireDamage,spellType);
        }
        else if (skillNumber == -103)
        {
            System.out.println(name + " and their dragon attack in unison: Air Raid!");
            Random rand = new Random();
            int fireDamage = rand.nextInt(0,60);

            monster.takeDamage(damage+fireDamage,playerType);
        }
        else if (skillNumber ==1)
        {
            System.out.println(name + " uses a powerful melee strike: Slot Edge!");
            Random rand = new Random();
            int randomDamage = rand.nextInt(0,60);
            monster.takeDamage(damage + randomDamage,playerType);
        } else if (skillNumber == 2)
        {
            System.out.println(name + " uses a healing spell: Cura!");
            health += speed;
            System.out.println(name + " heals for " + speed + " HP.");
        }
        else if (skillNumber == 3)
        {
            int attackAmount = speed % 10;
            System.out.println(name + " uses the deceptive skill: Rapid Strike!");
            for (int i = 1;i<= attackAmount ;i++)
            {
                monster.takeDamage(damage,playerType);
            }
        }
        else if (skillNumber == 4)
        {
            System.out.println(name + " uses a fire spell: Fire!");
            Random rand = new Random();
            int magicDamage = rand.nextInt(10,20);
            Element spellType= new Element(2,0);
            monster.takeDamage(speed+magicDamage,spellType);
        }
        else if (skillNumber == 5)
        {
            System.out.println(name + " uses a fire spell: Fira!");
            Random rand = new Random();
            int fireDamage = rand.nextInt(20,40);
            Element spellType= new Element(2,0);
            monster.takeDamage(speed+fireDamage,spellType);
        }
        else if (skillNumber == 6)
        {
            System.out.println(name + " uses a fire spell: Firaga!");
            Random rand = new Random();
            int fireDamage = rand.nextInt(30,60);
            Element spellType= new Element(2,0);
            monster.takeDamage(speed+fireDamage,spellType);
        }
        else if (skillNumber == 7)
        {
            System.out.println(name + " uses a water spell: Blizzard!");
            Random rand = new Random();
            int magicDamage = rand.nextInt(10,20);
            Element spellType= new Element(3,0);
            monster.takeDamage(speed+magicDamage,spellType);
        }
        else if (skillNumber == 8)
        {
            System.out.println(name + " uses a fire spell: Blizzara!");
            Random rand = new Random();
            int fireDamage = rand.nextInt(20,40);
            Element spellType= new Element(3,0);
            monster.takeDamage(speed+fireDamage,spellType);
        }
        else if (skillNumber == 9)
        {
            System.out.println(name + " uses a fire spell: Blizzaga!");
            Random rand = new Random();
            int fireDamage = rand.nextInt(30,60);
            Element spellType= new Element(3,0);
            monster.takeDamage(speed+fireDamage,spellType);
        }
    }
}

