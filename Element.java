public class Element
{
    int offense;
    int defense;
    String Name;

    public int getOffense() {
        return offense;
    }

    public void setOffense(int offense) {
        this.offense = offense;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public Element(int offense, int defense) {
        this.offense = offense;
        this.defense = defense;

        switch (offense) {
            case 1 -> {
                switch (defense) {
                    case 1:
                        Name = "Normal";
                        break;
                    case 2:
                        Name = "Metal";
                        break;
                    case 3:
                        Name = "Rock";
                        break;
                    default:
                        Name = "Technology";
                        break;
                }
            }
            case 2 -> {
                switch (defense) {
                    case 1:
                        Name = "Fire";
                        break;
                    case 2:
                        Name = "Explosive";
                        break;
                    case 3:
                        Name = "Steam";
                        break;
                    default:
                        Name = "Ash";
                        break;
                }
            }
            case 3 -> {
                switch (defense) {
                    case 1:
                        Name = "Water";
                        break;
                    case 2:
                        Name = "Ice";
                        break;
                    case 3:
                        Name = "Snow";
                        break;
                    default:
                        Name = "Mud";
                        break;
                }
            }
            case 4 -> {
                switch (defense) {
                    case 1:
                        Name = "Grass";
                        break;
                    case 2:
                        Name = "Air";
                        break;
                    case 3:
                        Name = "Earth";
                        break;
                    default:
                        Name = "Venom";
                        break;
                }
            }
            default -> {
                switch (defense) {
                    case 1:
                        Name = "Dark";
                        break;
                    case 2:
                        Name = "Space";
                        break;
                    case 3:
                        Name = "Sin";
                        break;
                    default:
                        Name = "Death";
                        break;
                }
            }
        }


    }

    public void updateName()
    {
        switch (offense) {
            case 1 -> {
                switch (defense) {
                    case 1:
                        Name = "Normal";
                        break;
                    case 2:
                        Name = "Metal";
                        break;
                    case 3:
                        Name = "Rock";
                        break;
                    default:
                        Name = "Technology";
                        break;
                }
            }
            case 2 -> {
                switch (defense) {
                    case 1:
                        Name = "Fire";
                        break;
                    case 2:
                        Name = "Explosive";
                        break;
                    case 3:
                        Name = "Steam";
                        break;
                    default:
                        Name = "Ash";
                        break;
                }
            }
            case 3 -> {
                switch (defense) {
                    case 1:
                        Name = "Water";
                        break;
                    case 2:
                        Name = "Ice";
                        break;
                    case 3:
                        Name = "Snow";
                        break;
                    default:
                        Name = "Mud";
                        break;
                }
            }
            case 4 -> {
                switch (defense) {
                    case 1:
                        Name = "Grass";
                        break;
                    case 2:
                        Name = "Air";
                        break;
                    case 3:
                        Name = "Earth";
                        break;
                    default:
                        Name = "Venom";
                        break;
                }
            }
            default -> {
                switch (defense) {
                    case 1:
                        Name = "Dark";
                        break;
                    case 2:
                        Name = "Space";
                        break;
                    case 3:
                        Name = "Sin";
                        break;
                    default:
                        Name = "Death";
                        break;
                }
            }
        }
    }
    }