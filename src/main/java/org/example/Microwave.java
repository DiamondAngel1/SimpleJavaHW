package org.example;

class Microwave extends Device {
    public Microwave(String name, String characteristics) {
        super(name, characteristics);
    }

    @Override
    public void Sound() {
        System.out.println("Мікрохвильовка: Дзинь (готово)");
    }
}
