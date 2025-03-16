package app;

import app.entity.User;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class testUser {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Podaj sposób sortowania: brak, naturalny, alternatywny");
            return;
        }

        Set<User> users;

        switch (args[0].toLowerCase()) {
            case "brak":
                users = new HashSet<>();
                break;
            case "naturalny":
                users = new TreeSet<>();
                break;
            case "alternatywny":
                users = new TreeSet<>(new AgeComparator());
                break;
            default:
                System.out.println("Nieznany tryb sortowania: " + args[0]);
                return;
        }

        // Dodajemy testowych użytkowników
        users.add(new User(21, "Pasterzka", "Jakub", "Pastuszka"));
        users.add(new User(22, "Pablo", "Pawel", "Kurpiewski"));
        users.add(new User(20, "Qzmik", "Mikolaj", "Kuzmicz"));

        // Wypisujemy użytkowników
        System.out.println("Lista użytkowników:");
        for (User user : users) {
            System.out.println(user);
        }
    }

    // Komparator do sortowania po wieku
    static class AgeComparator implements Comparator<User> {
        @Override
        public int compare(User u1, User u2) {
            return Integer.compare(u1.getAge(), u2.getAge());
        }
    }
}
