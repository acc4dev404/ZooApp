package ru.bmstu.zoo.employees;

import ru.bmstu.zoo.interfaces.ICleanable;
import ru.bmstu.zoo.animals.Animal;

public class Cleaner extends Employee implements ICleanable {
    public Cleaner(String name) {
        super(name);
    }

    @Override
    public void clean(Animal animal) {
        System.out.println(getName() + " убирает вольер " + animal.getName());
    }
}
