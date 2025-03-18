package app.entity;

import java.util.*;

import app.utils.SortingByFriendsCount;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class User implements Comparable<User> {

    private int age;
    private String username;
    private String name;
    private String surname;
    private Set<User> friends;

    public User(int age, String username, String name, String surname) {
        this.age = age;
        this.username = username;
        this.name = name;
        this.surname = surname;
        this.friends = new HashSet<User>();
    }

    public void addFriend(User friendToAdd) {
        if (!friends.contains(friendToAdd) && friendToAdd != null && !friendToAdd.equals(this)) {
            friends.add(friendToAdd);
        }
    }

    public void removeFriend(User friendToRemove) {
        if (friends.contains(friendToRemove)) {
            friends.remove(friendToRemove);
        }
    }

    @Override
    public String toString() {
        return "User{" +
                "age=" + age +
                ", username='" + username + '\'' +
                ", name='" + name + '\'' +
                ", surname='" + surname + '}';
    }

    public void printUserTree(String prefix, boolean isTail) {
        System.out.println(prefix + (isTail ? "└── " : "├── ") + this);

        int count = 0;
        for (User friend : friends) {
            boolean isLast = (count == friends.size() - 1);
            friend.printUserTree(prefix + (isTail ? "    " : "│   "), isLast);
            count++;
        }
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || !(object instanceof User)) {
            return false;
        }
        User other = (User) object;
        return this.age == other.age && this.username.equals(other.username) && this.name.equals(other.name)
                && this.surname.equals(other.surname);
    }

    @Override
    public int hashCode() {
        int hash = age * (name.hashCode()) * (username.hashCode()) * (surname.hashCode());
        return hash;
    }

    @Override
    public int compareTo(User otherUser) {
        if (this.username.compareTo(otherUser.username) != 0) {
            return this.username.compareTo(otherUser.username);
        }
        if (this.name.compareTo(otherUser.name) != 0) {
            return this.name.compareTo(otherUser.name);
        }
        if (this.surname.compareTo(otherUser.surname) != 0) {
            return this.surname.compareTo(otherUser.surname);
        }
        if (this.age > otherUser.age)
            return 1;
        else if (this.age == otherUser.age)
            return 0;
        return -1;
    }

    public int countAllSubElements()
    {
        int count = friends.size();
        for (User friend : friends)
        {
            count += friend.countAllSubElements();
        }
        return count;
    }
}
