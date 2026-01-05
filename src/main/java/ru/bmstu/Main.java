package ru.bmstu;

import ru.bmstu.zoo.animals.*;
import ru.bmstu.zoo.employees.*;
import ru.bmstu.zoo.interfaces.IAnimalInfoProvider;
import ru.bmstu.zoo.report.ReportGenerator;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Animal lion = new Lion("Симба", "12:00");
        Animal parrot = new Parrot("Кеша", "18:00");
        Animal snake = new Snake("Стив", "16:00");

        List<IAnimalInfoProvider> animals = new ArrayList<>();
        animals.add(lion);
        animals.add(parrot);
        animals.add(snake);

        Feeder feeder = new Feeder("Иванов Иван Иванович");
        Cleaner cleaner = new Cleaner("Петров Петр Петрович");
        Vet vet = new Vet("Кириллин Кирилл Кириллович");

        feeder.feed(lion);
        cleaner.clean(parrot);
        vet.heal(snake);

        lion.makeSound();
        parrot.makeSound();
        snake.makeSound();

        ReportGenerator report = new ReportGenerator(animals);
        report.generateReport();
    }
}