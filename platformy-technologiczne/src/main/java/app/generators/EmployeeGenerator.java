package app.generators;

import app.entity.Employee;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class EmployeeGenerator {
    private static List<String> names = Arrays.asList(
        "Jakub", "Michal", "Pawel", "Mikolaj", "Dawid", "Piotr", "Tomasz", "Marcin", "Mateusz", "Jan",
        "Lukasz", "Adrian", "Patryk", "Sebastian", "Dominik", "Maciej", "Grzegorz", "Kamil", "Filip", "Rafal", "Damian",
        "Andrzej", "Bartlomiej", "Cezary", "Daniel", "Eryk", "Fryderyk", "Hubert", "Igor", "Jacek", "Karol",
        "Leon", "Marek", "Norbert", "Oskar", "Przemyslaw", "Ryszard", "Slawomir", "Wiktor", "Zbigniew", "Zenon"
    );
    private static List<String> surnames = Arrays.asList(
        "Pastuszka", "Kuzmicz", "Kurpiewski", "Kowalski", "Niewczas", "Nowak", "Wisniewski", "Wojcik", "Kaczmarek", "Zielinski",
        "Lewandowski", "Kaminski", "Dabrowski", "Szymanski", "Ostrowski", "Baran", "Czarnecki", "Krawczyk", "Piotrowski", "Grabowski",
        "Michalski", "Zawadzki", "Król", "Wieczorek", "Jankowski", "Mazur", "Gorski", "Wroblewski", "Chmielewski", "Sikora",
        "Lis", "Adamski", "Stepien", "Malinowski", "Pawlak", "Jaworski", "Gajewski", "Nowicki", "Kubiak", "Sobczak", "Kubale"
    );
    private static List<String> positions = Arrays.asList("Manager", "Developer", "Analyst", "HR", "Designer", "Tester", "Architect", "Consultant", "Administrator", "Support");
    private static Random random = new Random();

    // Generating employees
    public static Employee generateEmployee(){
        return new Employee(
            names.get(random.nextInt(names.size())),
                surnames.get(random.nextInt(surnames.size())),
                random.nextInt(40),                             // Internship 0-39
                3000 + (random.nextDouble()*7000),                     // Salary 3000-10000
                positions.get(random.nextInt(positions.size()))
        );
    }
}
