package Ejercicio1.model;

public class Human extends Character {

    public Human() {
        intelligence = 7;
        strength = 5;
        magicPower = 4;
        height = 1.75;
    }

    @Override
    public Character clone() {
        Human copy = new Human();
        copy.name = this.name;
        copy.photo = this.photo;
        copy.skills = this.skills;
        return copy;
    }
}
