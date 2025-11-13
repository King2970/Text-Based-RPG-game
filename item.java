import java.util.Random;

public class item

{
    String itemName;
    int indexNumber;
    Element itemElement;

    public item(int number, int difficulty) {
        this.indexNumber = number;

        Random rand = new Random();
        int randomVariable=  rand.nextInt(1, 3);

            int elementOff=  rand.nextInt(1, 5);
            if (difficulty>20&&randomVariable==1)
            {
                elementOff=  rand.nextInt(1, 6);
            }
             int elementDff=  rand.nextInt(1, 5);
            itemElement = new Element(elementOff,elementDff);

        switch (indexNumber) {
            case 1:
                itemElement.setDefense(1);
                itemElement.updateName();
                itemName = itemElement.getName() + " Sword";
                break;
            case 2:
                itemName = "Cool Book";
                break;
            case 3:
                itemElement.setOffense(1);
                itemElement.updateName();
                itemName = itemElement.getName() + " talisman";
                break;
            case 4:
                itemName = "milk pudding";
                break;
            case 5:
                itemName = "Health Potion";
        }
    }

    void useitem(Character achar,int modifier)
    {
        switch (indexNumber) {
            case 1:
                achar.setDamage(achar.getDamage() + (5 * modifier));
                achar.getPlayerType().setOffense(itemElement.getOffense());
                System.out.println(achar);
                break;
            case 2:
                achar.setSpeed(achar.getSpeed()+(5*modifier));
                System.out.println(achar);
                break;
            case 3:
                achar.getPlayerType().setDefense(itemElement.getOffense());
                System.out.println(achar);
                break;
            case 4:
                achar.setHealth(achar.getHealth()+1);
            case 5:
                achar.setHealth(150);
        }
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public int getIndexNumber() {
        return indexNumber;
    }

    public void setIndexNumber(int indexNumber) {
        this.indexNumber = indexNumber;
    }

    public Element getItemElement() {
        return itemElement;
    }

    public void setItemElement(Element itemElement) {
        this.itemElement = itemElement;
    }
}