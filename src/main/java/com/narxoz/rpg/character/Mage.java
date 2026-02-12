package com.narxoz.rpg.character;

public class Mage implements Character {
    private String name;
    private int health;
    private int mana;
    private int strength;
    private int agility;
    private int intelligence;
    private String weapon;
    private String armor;

    public Mage() {
        this.name = "Mage";
        this.health = 80;
        this.mana = 150;
        this.strength = 4;
        this.agility = 6;
        this.intelligence = 18;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getMana() { return mana; }
    public int getStrength() { return strength; }
    public int getAgility() { return agility; }
    public int getIntelligence() { return intelligence; }
    public String getSpecialAbility() { return "Fireball - Deals 100 damage and burns enemies"; }

    public void equipWeapon(String weapon) {
        this.weapon = weapon;
        if (weapon.contains("Staff")) {
            this.intelligence += 8;
            this.mana += 50;
        }
    }

    public void equipArmor(String armor) {
        this.armor = armor;
        if (armor.contains("Robe")) {
            this.mana += 40;
            this.intelligence += 5;
        }
    }

    public void displayStats() {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║           MAGE STATS              ║");
        System.out.println("╠════════════════════════════════════╣");
        System.out.println("║ Health: " + health + "                       ║");
        System.out.println("║ Mana: " + mana + "                       ║");
        System.out.println("║ Strength: " + strength + "                     ║");
        System.out.println("║ Agility: " + agility + "                      ║");
        System.out.println("║ Intelligence: " + intelligence + "                   ║");
        System.out.println("║ Weapon: " + (weapon != null ? weapon : "None") + "         ║");
        System.out.println("║ Armor: " + (armor != null ? armor : "None") + "          ║");
        System.out.println("╚════════════════════════════════════╝");
    }
}