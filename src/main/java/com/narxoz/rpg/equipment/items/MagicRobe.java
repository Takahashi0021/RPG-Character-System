package com.narxoz.rpg.equipment.items;

import com.narxoz.rpg.equipment.Armor;

public class MagicRobe implements Armor {
    public String getName() {
        return "Ethereal Wizard Robe";
    }

    public int getDefense() {
        return 15;
    }

    public String getSpecialEffect() {
        return "Mana Shield - 30% of damage taken is absorbed by mana";
    }
}