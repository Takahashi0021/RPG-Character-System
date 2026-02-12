package com.narxoz.rpg.character.factory;

import com.narxoz.rpg.character.Character;
import com.narxoz.rpg.character.Archer;

public class ArcherFactory implements CharacterFactory {
    public Character createCharacter() {
        return new Archer();
    }
}