package Ejercicio1.client;

import Ejercicio1.factory.*;
import Ejercicio1.model.Character;

public class Game {

    public static void main(String[] args) {

        CharacterFactory allianceFactory = new AllianceFactory();
        CharacterFactory hordeFactory = new HordeFactory();

        Character human = allianceFactory.createCharacter("human");
        human.setName("Arthas");

        Character orc = hordeFactory.createCharacter("orc");
        orc.setName("Thrall");

        System.out.println("Personajes creados:");
        System.out.println(human.getName());
        System.out.println(orc.getName());
    }
}