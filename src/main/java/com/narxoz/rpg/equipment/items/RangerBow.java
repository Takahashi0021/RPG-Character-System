package com.narxoz.rpg.equipment.items;

import com.narxoz.rpg.equipment.Weapon;

public class RangerBow implements Weapon {
    public String getName() {
        return "Elven Longbow";
    }

    public int getDamage() {
        return 38;
    }

    public String getSpecialEffect() {
        return "Swift Strike - 25% chance to attack twice";
    }
}