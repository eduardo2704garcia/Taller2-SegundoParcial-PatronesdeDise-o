package Ejercicio1.model;

public class Orc extends Character {

    public Orc() {
        intelligence = 3;
        strength = 9;
        magicPower = 2;
        height = 2.00;
    }

    @Override
    public Character clone() {
        Orc copy = new Orc();
        copy.name = this.name;
        copy.photo = this.photo;
        copy.skills = this.skills;
        return copy;
    }
}