import java.util.*;

public class FriendsMap {
    static Map<String, List<String>> map = new HashMap<>();

    static void addFriend(String a, String b) {
        map.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
        map.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
    }

    static void removeFriend(String a, String b) {
        map.getOrDefault(a, new ArrayList<>()).remove(b);
        map.getOrDefault(b, new ArrayList<>()).remove(a);
    }

    public static void main(String[] args) {
        addFriend("Ali", "Sadi");
        addFriend("Ali", "John");

        System.out.println(map);

        removeFriend("Ali", "Sadi");
        System.out.println(map);
    }
}