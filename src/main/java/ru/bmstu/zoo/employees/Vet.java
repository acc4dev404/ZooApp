package ru.bmstu.zoo.employees;

import ru.bmstu.zoo.interfaces.IHealable;
import ru.bmstu.zoo.animals.Animal;

public class Vet extends Employee implements IHealable {
    public Vet(String name) {
        super(name);
    }

    @Override
    public void heal(Animal animal) {
        System.out.println(getName() + " лечит " + animal.getName());
    }
}
