import java.util.*;

public class UniqueChars {
    static Map<String, Set<Character>> cache = new HashMap<>();

    static Set<Character> getUnique(String s) {
        if (cache.containsKey(s)) return cache.get(s);

        Set<Character> set = new HashSet<>();
        for (char c : s.toCharArray()) {
            set.add(c);
        }

        cache.put(s, set);
        return set;
    }

    public static void main(String[] args) {
        System.out.println(getUnique("banana"));
    }
}