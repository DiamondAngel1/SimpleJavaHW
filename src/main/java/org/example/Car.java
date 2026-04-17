package org.example;

import java.util.Scanner;

public class Car {
    private String name;
    private String manufacturer;
    private int year;
    private double engineVolume;

    public Car() {
        this.name = "Невідомо";
        this.manufacturer = "Невідомо";
        this.year = 0;
        this.engineVolume = 0.0;
    }

    public Car(String name, String manufacturer, int year, double engineVolume) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.year = year;
        this.engineVolume = engineVolume;
    }

    public void inputData() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть назву автомобіля:");
        this.name = scanner.nextLine();
        System.out.println("Введіть виробника:");
        this.manufacturer = scanner.nextLine();
        System.out.println("Введіть рік випуску:");
        this.year = scanner.nextInt();
        System.out.println("Введіть об’єм двигуна:");
        this.engineVolume = scanner.nextDouble();
    }

    public void printData() {
        System.out.printf("Автомобіль: %s\nВиробник: %s\nРік випуску: %d\nОб’єм двигуна: %.1f л\n",
                name, manufacturer, year, engineVolume);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public double getEngineVolume() { return engineVolume; }
    public void setEngineVolume(double engineVolume) { this.engineVolume = engineVolume; }

    public void setData(String name, String manufacturer) {
        this.name = name;
        this.manufacturer = manufacturer;
    }

    public void setData(String name, String manufacturer, int year) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.year = year;
    }

    public void setData(String name, String manufacturer, int year, double engineVolume) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.year = year;
        this.engineVolume = engineVolume;
    }
}
