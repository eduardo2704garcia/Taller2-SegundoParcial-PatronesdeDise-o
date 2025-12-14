package Ejercicio1.model;

public class Undead extends Character {

    public Undead() {
        intelligence = 6;
        strength = 4;
        magicPower = 8;
        height = 1.70;
    }

    @Override
    public Character clone() {
        Undead copy = new Undead();
        copy.name = this.name;
        copy.photo = this.photo;
        copy.skills = this.skills;
        return copy;
    }
}
