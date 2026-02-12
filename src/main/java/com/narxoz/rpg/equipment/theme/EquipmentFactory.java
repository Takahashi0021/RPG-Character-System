package com.narxoz.rpg.equipment.theme;

import com.narxoz.rpg.equipment.Weapon;
import com.narxoz.rpg.equipment.Armor;

public interface EquipmentFactory {
    Weapon createWeapon();
    Armor createArmor();
    String getThemeName();
}