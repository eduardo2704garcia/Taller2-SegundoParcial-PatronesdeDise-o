package Ejercicio1.factory;

import Ejercicio1.model.Character;
import Ejercicio1.model.Orc;
import Ejercicio1.model.Undead;

public class HordeFactory implements CharacterFactory {

    @Override
    public Character createCharacter(String type) {
        switch (type.toLowerCase()) {
            case "orc":
                return new Orc();
            case "undead":
                return new Undead();
            default:
                throw new IllegalArgumentException("Personaje no válido para la Horda");
        }
    }
}
