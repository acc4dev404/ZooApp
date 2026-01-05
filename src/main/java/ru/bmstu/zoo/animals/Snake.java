package ru.bmstu.zoo.animals;

public class Snake extends Animal {
    public Snake(String name, String feedingSchedule) {
        super(name, "Змея", feedingSchedule);
    }

    @Override
    public void makeSound() {
        System.out.println("Сссс...");
    }
}