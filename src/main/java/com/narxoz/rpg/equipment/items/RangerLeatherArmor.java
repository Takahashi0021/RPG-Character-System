package com.narxoz.rpg.equipment.items;

import com.narxoz.rpg.equipment.Armor;

public class RangerLeatherArmor implements Armor {
    public String getName() {
        return "Shadow Stalker Armor";
    }

    public int getDefense() {
        return 20;
    }

    public String getSpecialEffect() {
        return "Camouflage - 40% chance to avoid detection";
    }
}