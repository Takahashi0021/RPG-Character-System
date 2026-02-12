package com.narxoz.rpg.equipment.items;

import com.narxoz.rpg.equipment.Armor;

public class MedievalArmor implements Armor {
    public String getName() {
        return "Knight's Plate Armor";
    }

    public int getDefense() {
        return 35;
    }

    public String getSpecialEffect() {
        return "Iron Will - 20% chance to stun attackers";
    }
}