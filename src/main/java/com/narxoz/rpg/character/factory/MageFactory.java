package com.narxoz.rpg.character.factory;

import com.narxoz.rpg.character.Character;
import com.narxoz.rpg.character.Mage;

public class MageFactory implements CharacterFactory {
    public Character createCharacter() {
        return new Mage();
    }
}