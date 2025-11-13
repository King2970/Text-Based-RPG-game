import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.io.IOException;
import java.io.File;
import java.io.PrintWriter;

public class Rpggame
{
    public static Scanner keyboard = new Scanner(System.in);
    public static Random rand = new Random();
    public static int gold=0;
    public static int lastEvent=0;


    public static void main(String[] Args) throws IOException
    {
        System.out.println("============================================");
        System.out.println("Welcome to Denouement Delusion");
        System.out.println("============================================");
        System.out.println("Press 1 to load a game, press any other number for a new game");
        int choice = keyboard.nextInt();
        keyboard.nextLine();
        if (choice==1)
            {
                loadGame();
            }
            else {
                Character[] party = new Character[4];
                party[0] = createaCharacter();
                party[0].setID(1);
                party[1] = createaCharacter();
                party[1].setID(2);
                party[2] = createaCharacter();
                party[2].setID(3);
                party[3] = createaCharacter();
                party[3].setID(4);
                int difficulty = 0;
                randomEvent(party, difficulty);
            }
        }

    public static void loadGame() throws IOException
    {
        File aFile;
        aFile= new File("DDs.txt");
        Scanner inFile = new Scanner(aFile);
        Character[] party = new Character[4];

        party[0] = loadACharacter(inFile);
        party[0].setID(1);
        party[1] = loadACharacter(inFile);
        party[1].setID(2);
        party[2] = loadACharacter(inFile);
        party[2].setID(3);
        party[3] = loadACharacter(inFile);
        party[3].setID(4);

        int difficulty = Integer.parseInt(inFile.nextLine());
        gold = Integer.parseInt(inFile.nextLine());

        inFile.close();
        randomEvent(party,difficulty);
    }

    public static Character loadACharacter(Scanner inFile)
    {
        String name;
        int job, ability, health, damage, speed, elementOffense, elementDefense;

        name = inFile.nextLine();
        job =  Integer.parseInt(inFile.nextLine());
        ability =  Integer.parseInt(inFile.nextLine());
        health =  Integer.parseInt(inFile.nextLine());
        damage =  Integer.parseInt(inFile.nextLine());
        speed =  Integer.parseInt(inFile.nextLine());
        elementOffense =  Integer.parseInt(inFile.nextLine());
        elementDefense =  Integer.parseInt(inFile.nextLine());
        Element playerTyping = new Element(elementOffense,elementDefense);

        return new Character(name,job, ability, health, damage, speed,playerTyping);
    }

    public static Character createaCharacter()
    {
        String firstName;
        int ability,job,race;
        System.out.println("Character name?");
        firstName = keyboard.nextLine();
        System.out.println("Race/Species? (1 for Human, 2 for Orc, 3 for Elf)");
        race = keyboard.nextInt();
        System.out.println("Job? (1 for Warrior, 2 for Rogue, 3 for Wizard, 4 for hunter)");
        job = keyboard.nextInt();
        System.out.println("special ability? (1 for Haymaker, 2 for Cura, 3 for Multi-Strike)");
        ability = keyboard.nextInt();
        keyboard.nextLine();

        int initialHealth, initialDamage, initialSpeed;

        if (job == 1) {
            initialHealth = 150;
            initialDamage = 35;
            initialSpeed = 10;
        } else if (job == 2) {
            initialHealth = 150;
            initialDamage = 30;
            initialSpeed = 15;
        } else if (job == 3) {
            initialHealth = 150;
            initialDamage = 10;
            initialSpeed = 35;
        } else if (job == 4) {
            initialHealth = 150;
            initialDamage = 10;
            initialSpeed = 10;
        } else {
            initialHealth = 150;
            initialDamage = 44;
            initialSpeed = 1;
            job = 5;
        }
        if (race == 1) {
            initialDamage += 10;
            initialSpeed += 10;
        } else if (race == 2) {
            initialDamage += 20;
            initialSpeed += 0;
        } else if (race == 3) {
            initialDamage += 0;
            initialSpeed += 20;
        } else {
            initialDamage -= 10;
            initialSpeed += 30;
        }
         return new Character(firstName,ability,job,initialHealth, initialDamage, initialSpeed);
    }

    public static void saveGame(Character[] party, int difficulty) throws IOException
    {
        PrintWriter outputFile = new PrintWriter("DDs.txt");
        saveCharacter(party[0],outputFile);
        saveCharacter(party[1],outputFile);
        saveCharacter(party[2],outputFile);
        saveCharacter(party[3],outputFile);
        outputFile.println(difficulty);
        outputFile.println(gold);
        outputFile.close();
    }

    public static void saveCharacter(Character aCharacter, PrintWriter outputFile)
    {
        outputFile.println(aCharacter.getName());
        outputFile.println(aCharacter.getJob());
        outputFile.println(aCharacter.getAbility());
        outputFile.println(aCharacter.getHealth());
        outputFile.println(aCharacter.getDamage());
        outputFile.println(aCharacter.getSpeed());
        outputFile.println(aCharacter.getPlayerType().getOffense());
        outputFile.println(aCharacter.getPlayerType().getDefense());
    }
    public static void randomEvent(Character[] party, int difficulty) throws IOException {
        int randomVariable;
        do{
            randomVariable = rand.nextInt(1, 5);
        }while (randomVariable==lastEvent);
        switch (difficulty) {
            case 0 -> System.out.println("Welcome to the Sunset Plains");
            case 5 -> {
                System.out.println("============================================");
                speedSorter(party);
                System.out.println("An Assassin appears... and he wont leave without a fight");
                bossBattle(party, difficulty);
                IDSorter(party);
                System.out.println("============================================");
                System.out.println("You have entered the Dusky Desert");
                System.out.println("============================================");
            }
            case 10 -> {
                System.out.println("============================================");
                speedSorter(party);
                System.out.println("The fire bandits rule this land, and they have deemed you unfit to live");
                bossBattle(party, difficulty);
                IDSorter(party);
                System.out.println("============================================");
                System.out.println("You have entered the Rising Ocean");
                System.out.println("============================================");
            }
            case 15 -> System.out.println("Welcome to the Newn Forest");
            case 20 -> System.out.println("Welcome to the Orchid Castle");
            default -> {
            }
        }
                if (difficulty==25)
            {
                System.out.println("Time to face the final boss (He ain't here yet but just you wait)");

                System.out.println("you win");
                System.exit(0);
            }
            else if(randomVariable == 1)
            {
                lastEvent =1;
                speedSorter(party);
                System.out.println("============================================");
                encounterEvent(party,difficulty);
                IDSorter(party);
                difficulty++;
                System.out.println("would you like to save? press 1 to save");
                randomVariable = keyboard.nextInt();
                if (randomVariable==1)
                {
                    saveGame(party,difficulty);
                }
                randomEvent(party,difficulty);
            }
            else if (randomVariable == 2)
            {
                lastEvent =2;
                System.out.println("============================================");
                healingEvent(party);
                difficulty++;
                System.out.println("would you like to save? press 1 to save");
                randomVariable = keyboard.nextInt();
                if (randomVariable==1)
                {
                    saveGame(party,difficulty);
                }
                randomEvent(party,difficulty);
            }
            else if (randomVariable == 3)
            {
                lastEvent =3;
                System.out.println("============================================");
                itemEvent(party,difficulty);
                difficulty++;
                System.out.println("would you like to save? press 1 to save");
                randomVariable = keyboard.nextInt();
                if (randomVariable==1)
                {
                    saveGame(party,difficulty);
                }
                randomEvent(party,difficulty);
            }
            else if (randomVariable == 4)
            {
                lastEvent =4;
                System.out.println("============================================");
                shopEvent(party,difficulty);
                difficulty++;
                System.out.println("would you like to save? press 1 to save");
                randomVariable = keyboard.nextInt();
                if (randomVariable==1)
                {
                    saveGame(party,difficulty);
                }
                randomEvent(party,difficulty);
            }
        }
    public static void itemEvent(Character[] party, int difficulty )
    {
        int randomVariable=  rand.nextInt(1, 3);
        item freeItem = new item(randomVariable,difficulty);
        System.out.println("your party found '"+ freeItem.getItemName() +"', who gets it?");
        int itemUser =keyboard.nextInt();
        if (itemUser == 1)
        {
            freeItem.useitem(party[0],difficulty);
        }
        else if (itemUser == 2)
        {
            freeItem.useitem(party[1],difficulty);

        }
        else if (itemUser == 3)
        {
            freeItem.useitem(party[2],difficulty);
        }
        else if (itemUser == 4)
        {
            freeItem.useitem(party[3],difficulty);
        }
        else
        {
            System.out.println("Item thrown Away");
        }

    }

    public static void encounterEvent(Character[] party, int difficulty )
    {
        ArrayList<Enemy> monsterTeam = new ArrayList<Enemy>();
        int monsterTeamSize= rand.nextInt(1,4);
        for (int i =0; i<monsterTeamSize; i++)
        {
        monsterTeam.add(generateMonster(difficulty));
        System.out.println("You encounter a "+monsterTeam.get(i).getName());
        }

        do
        {
            if ((party[0].getHealth()>=0&&monsterTeamSize>0))
            {
                combatPhase(party[0],monsterTeam);
                monsterTeamSize=monsterTeam.size();
            }

            if ((party[1].getHealth()>=0&&monsterTeamSize>0))
            {
                combatPhase(party[1],monsterTeam);
                monsterTeamSize=monsterTeam.size();
            }

            if ((party[2].getHealth()>=0&&monsterTeamSize>0))
            {
                combatPhase(party[2],monsterTeam);
                monsterTeamSize=monsterTeam.size();
            }

            if ((party[3].getHealth()>=0&&monsterTeamSize>0))
            {
                combatPhase( party[3],monsterTeam);
                monsterTeamSize=monsterTeam.size();
            }

            if ((monsterTeamSize>0))
            {
                System.out.println("Its the monsters turn");
                monsterCombatPhase( party,monsterTeam);
            }
        }while(((party[0].getHealth() >= 0) || (party[1].getHealth() >= 0) || (party[2].getHealth() >= 0) || (party[3].getHealth() >= 0)) && (monsterTeamSize > 0));

        if (monsterTeamSize<=0)
        {
            System.out.println("monster Defeated");
        }
        else
        {
            System.out.println("Game over");

            System.exit(0);
        }
        
    }
    public static void healingEvent(Character[] party)
    {
        System.out.println("all health is restored");
        party[0].setHealth(150);
        party[1].setHealth(150);
        party[2].setHealth(150);
        party[3].setHealth(150);
        gold +=10;
        viewStats(party);
    }

    public static void shopEvent(Character[] party, int difficulty)
    {
        boolean firstItemBought = false, secondItemBought = false, thirdItemBought = false;
        System.out.println("A traveler is selling his wares, They have 3 items");
        item firstItem =new item(rand.nextInt(1,6),difficulty);
        int firstItemCost = rand.nextInt(1,30);
        System.out.println(firstItem.getItemName()+" for "+firstItemCost +" gold");
        item secondItem =new item(rand.nextInt(1,6),difficulty);
        int secondItemCost = rand.nextInt(1,30);
        System.out.println(secondItem.getItemName()+" for "+secondItemCost +" gold");
        item thirdItem =new item(rand.nextInt(1,6),difficulty);
        int thirdItemCost = rand.nextInt(1,30);
        System.out.println(thirdItem.getItemName()+" for "+thirdItemCost +" gold");
        System.out.println("You have "+gold+" gold.");
        System.out.println("What are you buying? Press 4 to leave");
        int userChoice=keyboard.nextInt();
        do {
            if (userChoice ==1)
            {
                if (gold < firstItemCost) {
                    System.out.println("not enough gold");
                }
                if (firstItemBought) {
                    System.out.println("Item bought");
                }
                else
                {
                    gold= gold-firstItemCost;
                    firstItemBought=true;
                    System.out.println("Who is using it? Press another number to cancel purchase");
                    int itemUser =keyboard.nextInt();
                    if (itemUser == 1) {
                        firstItem.useitem(party[0],difficulty);
                    }
                    else if (itemUser == 2) {
                        firstItem.useitem(party[1],difficulty);

                    }
                    else if (itemUser == 3) {
                        firstItem.useitem(party[2],difficulty);
                    }
                    else if (itemUser == 4) {
                        firstItem.useitem(party[3],difficulty);
                    }
                    else {
                        System.out.println("Purchase Canceled");
                        firstItemBought=false;
                        gold= gold+firstItemCost;
                    }
                }
            }
            else if (userChoice ==2)
            {
                if (gold < secondItemCost) {
                    System.out.println("not enough gold");
                }
                if (secondItemBought) {
                    System.out.println("Item bought");
                } else {
                    gold = gold - secondItemCost;
                    secondItemBought = true;
                    System.out.println("Who is using it? Press another number to cancel purchase");
                    int itemUser = keyboard.nextInt();
                    if (itemUser == 1) {
                        secondItem.useitem(party[0], difficulty);
                    } else if (itemUser == 2) {
                        secondItem.useitem(party[1], difficulty);
                    } else if (itemUser == 3) {
                        secondItem.useitem(party[2], difficulty);
                    } else if (itemUser == 4) {
                        secondItem.useitem(party[3], difficulty);
                    } else {
                        System.out.println("Purchase Canceled");
                        secondItemBought = false;
                        gold = gold + secondItemCost;
                    }
                }
            }
            else if (userChoice ==3)
            {
                if (gold < thirdItemCost) {
                    System.out.println("not enough gold");
                }
                if (thirdItemBought) {
                    System.out.println("Item bought");
                } else {
                    gold = gold - thirdItemCost;
                    thirdItemBought = true;
                    System.out.println("Who is using it? Press another number to cancel purchase");
                    int itemUser = keyboard.nextInt();
                    if (itemUser == 1) {
                        thirdItem.useitem(party[0], difficulty);
                    } else if (itemUser == 2) {
                        thirdItem.useitem(party[1], difficulty);
                    } else if (itemUser == 3) {
                        thirdItem.useitem(party[2], difficulty);
                    } else if (itemUser == 4) {
                        thirdItem.useitem(party[3], difficulty);
                    } else {
                        System.out.println("Purchase Canceled");
                        thirdItemBought = false;
                        gold = gold + thirdItemCost;
                    }
                }
            }
            else if (userChoice ==4)
            {
                System.out.println("nothing purchased");
            }
            else {
                System.out.println("Not an item");
            }
            System.out.println("would you Like to purchase another item?");
            userChoice= keyboard.nextInt();
        }while (userChoice!=4);


        viewStats(party);
    }

    public static void viewStats(Character[] party )
    {
        System.out.println("Current Gold: "+ gold);
        System.out.println("Do you want to see the stats? Input 1-4 to see that characters stats. Input any other number to continue");
        int viewStats =keyboard.nextInt();
        keyboard.nextLine();

        if (viewStats == 1)
        {
            System.out.println(party[0]);
            viewStats(party);
        }
        else if (viewStats == 2)
        {
            System.out.println(party[1]);
            viewStats(party);
        }
        else if (viewStats == 3)
        {
            System.out.println(party[2]);
            viewStats(party);
        }
        else if (viewStats == 4)
        {
            System.out.println(party[3]);
            viewStats(party);
        }
    }

    public static void combatPhase(Character attacker, ArrayList<Enemy> monsterTeam)
    {
        System.out.println("Its " + attacker.getName() + " turn's");

        System.out.println("What number monster will " +attacker.getName()+ " attack? Default is first one.");
        int target = keyboard.nextInt();

        if (target > monsterTeam.size())
        {
            target=1;
        }

        Enemy monster = monsterTeam.get(target-1);

        int choice;
        if ((attacker.getHealth()>=0&&monster.getHealth()>=0))
        {
            System.out.println("Type 1 for normal attack, type 2 for Class ability, type 3 for Special ability");
            choice = keyboard.nextInt();
            if (choice == 1)
            {
                monster.takeDamage(attacker.getDamage(),attacker.getPlayerType());
            }
            else if (choice == 2)
            {
                attacker.useClassAbility(monster);
            }
            else
            {
                attacker.useSpecialAbility(monster);
            }
            if (monster.getHealth() <= 0 )
            {
                System.out.println("The "+monster.getName()+" Has been defeated.");
                int goldGet = rand.nextInt(20,100);
                gold =goldGet+gold;
                monsterTeam.remove(monster);
            }
            else {
            System.out.println("The "+monster.getName()+" has "+monster.getHealth()+" health left.");
            }
        }
    }

    public static Enemy generateMonster(int difficulty)
    {
        int modifier = difficulty/5;
        int randomHealth=  rand.nextInt(0,100000) % 300+10;
        int randomAttack=  rand.nextInt(0, 100000)% 50+1;
        int randomWeakness=  rand.nextInt(1,5);
        Element monsterElement = new Element((modifier+1),randomWeakness);

        if (modifier >=1)
        {
            randomHealth = randomHealth * modifier;
            randomAttack = randomAttack * modifier;

        }
        return new Enemy(randomHealth,randomAttack,monsterElement);
    }

    public static void monsterCombatPhase(Character[] party, ArrayList<Enemy> monsterTeam)
    {
        System.out.println("Its the monsters turn");
        for (Enemy monster : monsterTeam)
        {
            int choice = rand.nextInt(1, 3);
            if (choice == 1) {
                int randomNumber = rand.nextInt(0, 4);
                party[randomNumber].takeDamage(monster.getDamage(),monster.getEnemyTyping());
            } else {
                monster.useSpecialAbility(party);
            }
        }
    }

    public static void IDSorter(Character[] party)
    {
        boolean swapped;
        do {
            swapped = false;
            for (int i = 0; i < 3; i++) {
                if (party[i].getID() > party[i+1].getID()) {
                    Character temp = party[i];
                    party[i] = party[i+1];
                    party[i+1] = temp;
                    swapped = true;
                }
            }
        } while (swapped);
    }

    public static void speedSorter(Character[] party)
    {
        int n = party.length;
        boolean swapped;

        do {
            swapped = false;
            for (int i = 1; i < n; i++) {
                if (party[i - 1].getID() > party[i].getID()) {
                    Character temp = party[i - 1];
                    party[i - 1] = party[i];
                    party[i] = temp;
                    swapped = true;
                }
            }
        } while (swapped);
    }

    public static void bossBattle(Character[] party, int difficulty )
    {
        ArrayList<Enemy> monsterTeam = new ArrayList<Enemy>();
        int monsterTeamSize=0;
        int health = 0;
        int attack = 0;

        if (difficulty == 5) {
            monsterTeamSize = 1;
            health=  350;
            attack=  50;
            Element monsterElement = new Element(1,1);
            Enemy boss = new  Enemy(health,attack,monsterElement);
            boss.setAbility(4);
            boss.setName("Assassin");
            monsterTeam.add(boss);
        }
        if (difficulty == 10) {
            monsterTeamSize = 3;
            health=  400;
            attack=  60;
            Element monsterElementA = new Element(2,2);
            Element monsterElementB = new Element(2,3);
            Element monsterElementC = new Element(2,4);

            Enemy bossA = new  Enemy(health,attack,monsterElementA);
            Enemy bossB = new  Enemy(health,attack,monsterElementB);
            Enemy bossC = new  Enemy(health,attack,monsterElementC);

            bossA.setAbility(5);
            bossA.setName("Fire Bandit A");
            bossB.setAbility(5);
            bossB.setName("Fire Bandit B");
            bossC.setAbility(5);
            bossC.setName("Fire Bandit C");
            monsterTeam.add(bossA);
        }
        if (difficulty == 25) {
            monsterTeamSize = 1;
            health=  999;
            attack=  149;
            Element monsterElement = new Element(1,1);
            Enemy boss = new  Enemy(health,attack,monsterElement);
            boss.setAbility(2);
            boss.setName("Delusional Denouementer");
            monsterTeam.add(boss);
        }
        do
        {
            if ((party[0].getHealth()>=0&&monsterTeamSize>0))
            {
                combatPhase(party[0],monsterTeam);
                monsterTeamSize=monsterTeam.size();
            }

            if ((party[1].getHealth()>=0&&monsterTeamSize>0))
            {
                combatPhase(party[1],monsterTeam);
                monsterTeamSize=monsterTeam.size();
            }

            if ((party[2].getHealth()>=0&&monsterTeamSize>0))
            {
                combatPhase(party[2],monsterTeam);
                monsterTeamSize=monsterTeam.size();
            }

            if ((party[3].getHealth()>=0&&monsterTeamSize>0))
            {
                combatPhase( party[3],monsterTeam);
                monsterTeamSize=monsterTeam.size();
            }

            if ((monsterTeamSize>0))
            {
                System.out.println("Its the monsters turn");
                monsterCombatPhase( party,monsterTeam);
            }
        }while(((party[0].getHealth() >= 0) || (party[1].getHealth() >= 0) || (party[2].getHealth() >= 0) || (party[3].getHealth() >= 0)) && (monsterTeamSize > 0));

        if (monsterTeamSize<=0)
        {
            System.out.println("monster Defeated");
        }
        else
        {
            System.out.println("Game over");

            System.exit(0);
        }
    }
}