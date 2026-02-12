package com.narxoz.rpg.equipment.theme;

import com.narxoz.rpg.equipment.Weapon;
import com.narxoz.rpg.equipment.Armor;
import com.narxoz.rpg.equipment.items.RangerBow;
import com.narxoz.rpg.equipment.items.RangerLeatherArmor;

public class RangerFactory implements EquipmentFactory {
    public Weapon createWeapon() {
        return new RangerBow();
    }

    public Armor createArmor() {
        return new RangerLeatherArmor();
    }

    public String getThemeName() {
        return "Ranger";
    }
}