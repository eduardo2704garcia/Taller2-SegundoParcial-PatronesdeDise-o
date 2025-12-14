package Ejercicio1.factory;


import Ejercicio1.model.Character;

public interface CharacterFactory {
    Character createCharacter(String type);
}
