//Practice: Composition objects.
//1. Create three classes: Hero, Weapon, and Armor.
//2. Weapon: name, attackPower (int)
//    Armor: name, defense (int)
//    Hero:  name, role, hp, weapon (Weapon), armor (Armor). 
// all three class create function printInfo and constructor for initialize value.
//in hero create a function attack(attackPower). when a hero is attacked. it will deduct armor of hero.

//3. Assign value to hero object and print info. 
//Hero Name: Tigreal
// Role: Tank
// HP: 5000
// Weapon Name: Hammer of Justice
// Attack Power: 200
// Armor Name: Shield of Valor
// Defense Value: 800

public class main19 {
    static class Weapon {
        String name;
        int attackPower;

        public Weapon(String name, int attackPower) {
            this.name = name;
            this.attackPower = attackPower;
        }

        public void printInfo() {
            System.out.println("Weapon Name: " + name);
            System.out.println("Attack Power: " + attackPower);
        }
    }

    static class Armor {
        String name;
        int defense;

        public Armor(String name, int defense) {
            this.name = name;
            this.defense = defense;
        }

        public void printInfo() {
            System.out.println("Armor Name: " + name);
            System.out.println("Defense Value: " + defense);
        }
    }

    static class Hero {
        String name;
        String role;
        int hp;
        Weapon weapon;
        Armor armor;

        public Hero(String name, String role, int hp, Weapon weapon, Armor armor) {
            this.name = name;
            this.role = role;
            this.hp = hp;
            this.weapon = weapon;
            this.armor = armor;
        }

        public void printInfo() {
            System.out.println("Hero Name: " + name);
            System.out.println("Role: " + role);
            System.out.println("HP: " + hp);
            weapon.printInfo();
            armor.printInfo();
        }
    }

    public static void main(String[] args) {
        Weapon weapon = new Weapon("Hammer of Justice", 200);
        Armor armor = new Armor("Shield of Valor", 800);
        Hero hero = new Hero("Tigreal", "Tank", 5000, weapon, armor);

        hero.printInfo();
    }
}