package org.example;

public class Steamboat extends Device {
    public Steamboat(String name, String characteristics) {
        super(name, characteristics);
    }

    @Override
    public void Sound() {
        System.out.println("Пароплав: Туууууу!");
    }
}
