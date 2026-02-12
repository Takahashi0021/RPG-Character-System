package com.narxoz.rpg.equipment.theme;

import com.narxoz.rpg.equipment.Weapon;
import com.narxoz.rpg.equipment.Armor;
import com.narxoz.rpg.equipment.items.MedievalSword;
import com.narxoz.rpg.equipment.items.MedievalArmor;

public class MedievalFactory implements EquipmentFactory {
    public Weapon createWeapon() {
        return new MedievalSword();
    }

    public Armor createArmor() {
        return new MedievalArmor();
    }

    public String getThemeName() {
        return "Medieval";
    }
}