package com.narxoz.rpg.equipment.items;

import com.narxoz.rpg.equipment.Weapon;

public class MagicStaff implements Weapon {
    public String getName() {
        return "Archmage's Staff";
    }

    public int getDamage() {
        return 30;
    }

    public String getSpecialEffect() {
        return "Arcane Power - Increases spell damage by 40%";
    }
}