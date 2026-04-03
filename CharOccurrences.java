import java.util.*;

public class CharOccurrences {
    public static void main(String[] args) {
        String str = "banana";

        Map<Character, List<Integer>> map = new TreeMap<>();

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            map.computeIfAbsent(c, k -> new ArrayList<>()).add(i);
        }

        System.out.println("Ascending: " + map);

        Map<Character, List<Integer>> desc = new TreeMap<>(Collections.reverseOrder());
        desc.putAll(map);

        System.out.println("Descending: " + desc);
    }
}