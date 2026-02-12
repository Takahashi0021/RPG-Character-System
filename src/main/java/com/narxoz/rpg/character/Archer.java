package com.narxoz.rpg.character;

public class Archer implements Character {
    private String name;
    private int health;
    private int mana;
    private int strength;
    private int agility;
    private int intelligence;
    private String weapon;
    private String armor;

    public Archer() {
        this.name = "Archer";
        this.health = 90;
        this.mana = 60;
        this.strength = 8;
        this.agility = 16;
        this.intelligence = 7;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getMana() { return mana; }
    public int getStrength() { return strength; }
    public int getAgility() { return agility; }
    public int getIntelligence() { return intelligence; }
    public String getSpecialAbility() { return "Precision Shot - 90% chance to critically strike"; }

    public void equipWeapon(String weapon) {
        this.weapon = weapon;
        if (weapon.contains("Bow")) {
            this.agility += 7;
            this.strength += 3;
        }
    }

    public void equipArmor(String armor) {
        this.armor = armor;
        if (armor.contains("Leather")) {
            this.agility += 5;
            this.health += 15;
        }
    }

    public void displayStats() {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║          ARCHER STATS             ║");
        System.out.println("╠════════════════════════════════════╣");
        System.out.println("║ Health: " + health + "                       ║");
        System.out.println("║ Mana: " + mana + "                       ║");
        System.out.println("║ Strength: " + strength + "                     ║");
        System.out.println("║ Agility: " + agility + "                     ║");
        System.out.println("║ Intelligence: " + intelligence + "                  ║");
        System.out.println("║ Weapon: " + (weapon != null ? weapon : "None") + "         ║");
        System.out.println("║ Armor: " + (armor != null ? armor : "None") + "          ║");
        System.out.println("╚════════════════════════════════════╝");
    }
}