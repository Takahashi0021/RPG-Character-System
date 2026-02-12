package com.narxoz.rpg.character;

public class Warrior implements Character {
    private String name;
    private int health;
    private int mana;
    private int strength;
    private int agility;
    private int intelligence;
    private String weapon;
    private String armor;

    public Warrior() {
        this.name = "Warrior";
        this.health = 120;
        this.mana = 30;
        this.strength = 15;
        this.agility = 8;
        this.intelligence = 5;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getMana() { return mana; }
    public int getStrength() { return strength; }
    public int getAgility() { return agility; }
    public int getIntelligence() { return intelligence; }
    public String getSpecialAbility() { return "Berserker Rage - Increases damage by 50% for 10 seconds"; }

    public void equipWeapon(String weapon) {
        this.weapon = weapon;
        if (weapon.contains("Sword") || weapon.contains("Staff") || weapon.contains("Bow")) {
            this.strength += 5;
        }
    }

    public void equipArmor(String armor) {
        this.armor = armor;
        if (armor.contains("Plate") || armor.contains("Robe") || armor.contains("Leather")) {
            this.health += 30;
        }
    }

    public void displayStats() {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║         WARRIOR STATS             ║");
        System.out.println("╠════════════════════════════════════╣");
        System.out.println("║ Health: " + health + "                       ║");
        System.out.println("║ Mana: " + mana + "                         ║");
        System.out.println("║ Strength: " + strength + "                     ║");
        System.out.println("║ Agility: " + agility + "                      ║");
        System.out.println("║ Intelligence: " + intelligence + "                  ║");
        System.out.println("║ Weapon: " + (weapon != null ? weapon : "None") + "         ║");
        System.out.println("║ Armor: " + (armor != null ? armor : "None") + "          ║");
        System.out.println("╚════════════════════════════════════╝");
    }
}