package app;

import app.entity.User;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        System.out.println("Hello World!");

        User user1 = new User(25, "user1", "John", "Doe");
        User user2 = new User(30, "user2", "Jane", "Smith");
        User user3 = new User(22, "user3", "Alice", "Johnson");
        User user4 = new User(28, "user4", "Bob", "Brown");

        // Dodawanie przyjaciół
        user1.addFriend(user2);
        user1.addFriend(user3);
        user2.addFriend(user4);

        // Wypisywanie drzewa użytkowników
        System.out.println("Drzewo uzytkownikow:");
        user1.printUserTree("", true);
    }
}
