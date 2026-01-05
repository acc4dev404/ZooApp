package ru.bmstu.zoo.animals;

import ru.bmstu.zoo.interfaces.IAnimalInfoProvider;

public abstract class Animal implements IAnimalInfoProvider {
    private String name;
    private String species;
    private String feedingSchedule;

    public Animal(String name, String species, String feedingSchedule) {
        this.name = name;
        this.species = species;
        this.feedingSchedule = feedingSchedule;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getSpecies() {
        return species;
    }

    @Override
    public String getFeedingSchedule() {
        return feedingSchedule;
    }

    public abstract void makeSound();
}
