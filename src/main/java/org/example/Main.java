package org.example;

import static org.example.Tasks.*;

public class Main {
    public static void main(String[] args) {
//        task1();
//        task2();
//        task3();
//        task4();
//        task5();
//        task6();
//        task7();
//        task8();
//        task9();
//        task10();
//        task11(10,"horizontal", '=');
//        task11(5,"vertical", '#');
//        task12();

//        Car car1 = new Car("Model S", "Tesla", 2022, 3.0);
//        car1.printData();
//
//        Car car2 = new Car();
//        car2.inputData();
//        car2.printData();
//
//        Car car3 = new Car();
//        car3.setData("X5", "BMW");
//        car3.printData();
//
//        car3.setData("X5", "BMW", 2019);
//        car3.printData();
//
//        car3.setData("X5", "BMW", 2019, 3);
//        car3.printData();


        Device kettle = new Kettle("Philips Kettle", "Електричний чайник, 1.7 л");
        Device microwave = new Microwave("Samsung Microwave", "Мікрохвильовка 800W");
        Device steamboat = new Steamboat("River Queen", "Пароплав для прогулянок");

        kettle.Show();
        kettle.Desc();
        kettle.Sound();

        microwave.Show();
        microwave.Desc();
        microwave.Sound();

        steamboat.Show();
        steamboat.Desc();
        steamboat.Sound();
    }
}