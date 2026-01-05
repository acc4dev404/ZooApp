package ru.bmstu.zoo.animals;

public class Lion extends Animal {
    public Lion(String name, String feedingSchedule) {
        super(name, "Тигр", feedingSchedule);
    }

    @Override
    public void makeSound() {
        System.out.println("Ррр!");
    }
}
