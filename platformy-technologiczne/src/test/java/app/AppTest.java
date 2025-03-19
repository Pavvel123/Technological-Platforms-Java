package app;

import app.entity.User;
import app.utils.SortingByFriendsCount;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.TreeSet;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */
//
//    private User user1;
//    private User user2;
//    private User user3;
//
//    @BeforeEach
//    public void setup() {
//        user1 = new User(21, "Pasterzka", "Jakub", "Pastuszka"); // jestem git
//        user2 = new User(22, "Pablo", "Pawel", "Kurpiewski"); // wiem że masz 21
//        user3 = new User(20, "Qzmik", "Mikolaj", "Kuzmicz"); // wiem że masz 21
//    }
//
//    @Test
//    public void testUserCreation() {
//        assertNotNull(user1);
//        assertEquals("Pasterzka", user1.getUsername());
//        assertEquals("Jakub", user1.getName());
//        assertEquals("Pastuszka", user1.getSurname());
//        assertEquals(21, user1.getAge());
//    }
//
//    @Test
//    public void testAddFriend() {
//        user1.addFriend(user2);
//        assertTrue(user1.getFriends().contains(user2));
//    }
//
//    @Test
//    public void testRemoveFriend() {
//        user1.addFriend(user2);
//        user1.removeFriend(user2);
//        assertFalse(user1.getFriends().contains(user2));
//    }
//
//    @Test
//    public void testEqualsAndHashCode() {
//        User sameAsUser1 = new User(21, "Pasterzka", "Jakub", "Pastuszka");
//        assertEquals(user1, sameAsUser1);
//        assertEquals(user1.hashCode(), sameAsUser1.hashCode());
//    }
//
//    @Test
//    public void testNaturalOrdering() {
//        TreeSet<User> users = new TreeSet<>();
//        users.add(user1);
//        users.add(user2);
//        users.add(user3);
//        assertEquals("Pablo", users.first().getUsername());
//        assertEquals("Qzmik", users.last().getUsername());
//    }
//
//    @Test
//    public void testAlternativeSorting() {
//        TreeSet<User> users = new TreeSet<>(new SortingByFriendsCount());
//        user1.addFriend(user2);
//        user1.addFriend(user3);
//        user2.addFriend(user1);
//        users.add(user1);
//        users.add(user2);
//        users.add(user3);
//
//        assertEquals(user3, users.first());
//        assertEquals(user1, users.last());
//    }

    @Test
    public void shouldAnswerWithTrue() {
        assertTrue(true);
    }
}
