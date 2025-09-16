package ru.store.online.model;

import ru.store.online.model.enumeration.CoffeeType;
import ru.store.online.model.enumeration.Roasting;

public class Coffee extends Drink {
    private CoffeeType coffeeType;
    private Roasting roastng;

    public CoffeeType getCoffeeType() {
        return coffeeType;
    }

    public void setCoffeeType(CoffeeType coffeeType) {
        this.coffeeType = coffeeType;
    }

    public Roasting getRoastng() {
        return roastng;
    }

    public void setRoastng(Roasting roastng) {
        this.roastng = roastng;
    }
}
