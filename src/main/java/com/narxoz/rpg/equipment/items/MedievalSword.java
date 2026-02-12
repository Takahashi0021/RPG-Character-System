package com.narxoz.rpg.equipment.items;

import com.narxoz.rpg.equipment.Weapon;

public class MedievalSword implements Weapon {
    public String getName() {
        return "Dragon Slayer Sword";
    }

    public int getDamage() {
        return 45;
    }

    public String getSpecialEffect() {
        return "Bleeding - Deals 5 damage per second for 5 seconds";
    }
}