package ru.bmstu.zoo.animals;

public class Parrot extends Animal {
    public Parrot(String name, String feedingSchedule) {
        super(name, "Попугай", feedingSchedule);
    }

    @Override
    public void makeSound() {
        System.out.println("Свист...Чик-чирик!");
    }
}
