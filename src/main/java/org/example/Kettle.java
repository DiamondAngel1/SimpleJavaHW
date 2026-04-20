package org.example;

public class Kettle extends Device {
    public Kettle(String name, String characteristics) {
        super(name, characteristics);
    }

    @Override
    public void Sound() {
        System.out.println("Чайник: Ш-ш-ш-ш (кипить вода)");
    }
}
