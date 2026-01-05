package ru.bmstu.zoo.employees;

import ru.bmstu.zoo.interfaces.IFeedable;
import ru.bmstu.zoo.animals.Animal;

public class Feeder extends Employee implements IFeedable {
    public Feeder(String name) {
        super(name);
    }

    @Override
    public void feed(Animal animal) {
        System.out.println(getName() + " кормит " + animal.getName() + " в " + animal.getFeedingSchedule());
    }
}