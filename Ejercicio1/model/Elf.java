package Ejercicio1.model;

public class Elf extends Character {

    public Elf() {
        intelligence = 8;
        strength = 4;
        magicPower = 7;
        height = 1.80;
    }

    @Override
    public Character clone() {
        Elf copy = new Elf();
        copy.name = this.name;
        copy.photo = this.photo;
        copy.skills = this.skills;
        return copy;
    }
}
