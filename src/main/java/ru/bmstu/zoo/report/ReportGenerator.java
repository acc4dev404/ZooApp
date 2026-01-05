package ru.bmstu.zoo.report;

import ru.bmstu.zoo.interfaces.IAnimalInfoProvider;

import java.util.List;

public class ReportGenerator {
    private List<IAnimalInfoProvider> animals;

    public ReportGenerator(List<IAnimalInfoProvider> animals) {
        this.animals = animals;
    }

    public void generateReport() {
        System.out.println("Отчет:");
        System.out.println("Всего животных: " + animals.size());
        System.out.println("Список животных:");
        for (IAnimalInfoProvider animal : animals) {
            System.out.println("- " + animal.getSpecies() + " с кличкой " + animal.getName() + ", кормится в " + animal.getFeedingSchedule());
        }
    }
}
