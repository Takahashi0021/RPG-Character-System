package com.narxoz.rpg.character.factory;

import com.narxoz.rpg.character.Character;
import com.narxoz.rpg.character.Warrior;

public class WarriorFactory implements CharacterFactory {
    public Character createCharacter() {
        return new Warrior();
    }
}