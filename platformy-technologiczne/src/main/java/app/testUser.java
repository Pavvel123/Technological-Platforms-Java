package app;

import app.entity.User;
import app.utils.SortingByFriendsCount;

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
                users = new TreeSet<>(new SortingByFriendsCount());
                break;
            default:
                System.out.println("Nieznany tryb sortowania: " + args[0]);
                return;
        }

        User user1 = new User(21, "Pasterzka", "Jakub", "Pastuszka");
        User user2 = new User(22, "Pablo", "Pawel", "Kurpiewski");
        User user3 = new User(20, "Qzmik", "Mikolaj", "Kuzmicz");
        User user4 = new User(28, "user4", "Bob", "Brown");

        user1.addFriend(user2);
        user1.addFriend(user3);
        user1.addFriend(user4);
        user2.addFriend(user3);
        user2.addFriend(user4);
        user3.addFriend(user4);


        // Dodajemy testowych użytkowników
        users.add(user1);
        users.add(user2);
        users.add(user3);
        users.add(user4);

        // Wypisujemy użytkowników
        System.out.println("Lista użytkowników:");
        for (User user : users) {
            System.out.println(user);
        }
    }
}
