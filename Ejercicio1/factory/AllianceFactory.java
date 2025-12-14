package Ejercicio1.factory;

import Ejercicio1.model.Character;
import Ejercicio1.model.Elf;
import Ejercicio1.model.Human;

public class AllianceFactory implements CharacterFactory {

    @Override
    public Character createCharacter(String type) {
        switch (type.toLowerCase()) {
            case "human":
                return new Human();
            case "elf":
                return new Elf();
            default:
                throw new IllegalArgumentException("Personaje no válido para la Alianza");
        }
    }
}