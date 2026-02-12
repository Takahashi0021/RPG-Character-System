package com.narxoz.rpg.equipment.theme;

import com.narxoz.rpg.equipment.Weapon;
import com.narxoz.rpg.equipment.Armor;
import com.narxoz.rpg.equipment.items.MagicStaff;
import com.narxoz.rpg.equipment.items.MagicRobe;

public class MagicFactory implements EquipmentFactory {
    public Weapon createWeapon() {
        return new MagicStaff();
    }

    public Armor createArmor() {
        return new MagicRobe();
    }

    public String getThemeName() {
        return "Magic";
    }
}