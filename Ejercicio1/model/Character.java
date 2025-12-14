package Ejercicio1.model;

import java.util.List;

public abstract class Character {

    protected String name;
    protected String photo;
    protected int intelligence;
    protected int strength;
    protected int magicPower;
    protected double height;
    protected List<String> skills;

    public abstract Character clone();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
