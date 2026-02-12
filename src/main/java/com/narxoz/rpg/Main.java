package com.narxoz.rpg;

import com.narxoz.rpg.character.*;
import com.narxoz.rpg.character.factory.*;
import com.narxoz.rpg.equipment.Weapon;
import com.narxoz.rpg.equipment.Armor;
import com.narxoz.rpg.equipment.theme.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║     RPG CHARACTER & EQUIPMENT SYSTEM DEMONSTRATION      ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();

        System.out.println("▓▓▓▓▓▓▓▓▓▓ FACTORY METHOD PATTERN - CHARACTER CREATION ▓▓▓▓▓▓▓▓▓▓");
        System.out.println();

        CharacterFactory warriorFactory = new WarriorFactory();
        CharacterFactory mageFactory = new MageFactory();
        CharacterFactory archerFactory = new ArcherFactory();

        Warrior warrior = (Warrior) warriorFactory.createCharacter();
        Mage mage = (Mage) mageFactory.createCharacter();
        Archer archer = (Archer) archerFactory.createCharacter();

        System.out.println("▓▓▓▓▓▓▓▓▓▓ ABSTRACT FACTORY PATTERN - EQUIPMENT SETS ▓▓▓▓▓▓▓▓▓▓");
        System.out.println();

        EquipmentFactory medievalFactory = new MedievalFactory();
        EquipmentFactory magicFactory = new MagicFactory();
        EquipmentFactory rangerFactory = new RangerFactory();

        System.out.println("══════════════════════════════════════════════════════════════════");
        System.out.println("SCENARIO 1: Warrior with Medieval Set");
        System.out.println("══════════════════════════════════════════════════════════════════");

        Weapon medievalWeapon = medievalFactory.createWeapon();
        Armor medievalArmor = medievalFactory.createArmor();

        warrior.equipWeapon(medievalWeapon.getName());
        warrior.equipArmor(medievalArmor.getName());

        warrior.displayStats();
        displayEquipmentDetails(medievalWeapon, medievalArmor, medievalFactory.getThemeName());

        System.out.println("\n══════════════════════════════════════════════════════════════════");
        System.out.println("SCENARIO 2: Mage with Magic Set");
        System.out.println("══════════════════════════════════════════════════════════════════");

        Weapon magicWeapon = magicFactory.createWeapon();
        Armor magicArmor = magicFactory.createArmor();

        mage.equipWeapon(magicWeapon.getName());
        mage.equipArmor(magicArmor.getName());

        mage.displayStats();
        displayEquipmentDetails(magicWeapon, magicArmor, magicFactory.getThemeName());

        System.out.println("\n══════════════════════════════════════════════════════════════════");
        System.out.println("SCENARIO 3: Archer with Ranger Set");
        System.out.println("══════════════════════════════════════════════════════════════════");

        Weapon rangerWeapon = rangerFactory.createWeapon();
        Armor rangerArmor = rangerFactory.createArmor();

        archer.equipWeapon(rangerWeapon.getName());
        archer.equipArmor(rangerArmor.getName());

        archer.displayStats();
        displayEquipmentDetails(rangerWeapon, rangerArmor, rangerFactory.getThemeName());

        System.out.println("\n══════════════════════════════════════════════════════════════════");
        System.out.println("DEMONSTRATION OF SYSTEM FLEXIBILITY");
        System.out.println("══════════════════════════════════════════════════════════════════");

        Warrior newWarrior = (Warrior) warriorFactory.createCharacter();
        System.out.println("Creating new Warrior with MAGIC set:");
        newWarrior.equipWeapon(magicWeapon.getName());
        newWarrior.equipArmor(magicArmor.getName());
        newWarrior.displayStats();

        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║              SPECIAL ABILITIES UNLOCKED                  ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║ Warrior: " + warrior.getSpecialAbility() + "║");
        System.out.println("║ Mage: " + mage.getSpecialAbility() + "           ║");
        System.out.println("║ Archer: " + archer.getSpecialAbility() + "║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }

    private static void displayEquipmentDetails(Weapon weapon, Armor armor, String theme) {
        System.out.println("┌────────────────────────────────────────────────────┐");
        System.out.println("│              " + theme + " EQUIPMENT SET                │");
        System.out.println("├────────────────────────────────────────────────────┤");
        System.out.println("│ WEAPON: " + weapon.getName());
        System.out.println("│ Damage: " + weapon.getDamage());
        System.out.println("│ Effect: " + weapon.getSpecialEffect());
        System.out.println("├────────────────────────────────────────────────────┤");
        System.out.println("│ ARMOR: " + armor.getName());
        System.out.println("│ Defense: " + armor.getDefense());
        System.out.println("│ Effect: " + armor.getSpecialEffect());
        System.out.println("└────────────────────────────────────────────────────┘");
    }
}