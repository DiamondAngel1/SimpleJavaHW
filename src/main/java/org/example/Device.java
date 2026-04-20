package org.example;

public class Device {
    protected String name;
    protected String characteristics;

    public Device(String name, String characteristics) {
        this.name = name;
        this.characteristics = characteristics;
    }

    public void Sound() {
        System.out.println("Пристрій видає звук...");
    }

    public void Show() {
        System.out.println("Назва пристрою: " + name);
    }

    public void Desc() {
        System.out.println("Опис: " + characteristics);
    }
}