import java.util.*;

public class FrequencyCache {
    static Map<String, String> cache = new HashMap<>();

    static String analyze(String s) {
        if (cache.containsKey(s)) return cache.get(s);

        Map<Character, Integer> freq = new HashMap<>();
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        char maxChar = s.charAt(0), minChar = s.charAt(0);

        for (char c : freq.keySet()) {
            if (freq.get(c) > freq.get(maxChar)) maxChar = c;
            if (freq.get(c) < freq.get(minChar)) minChar = c;
        }

        String res = "Max: " + maxChar + ", Min: " + minChar;
        cache.put(s, res);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(analyze("banana"));
        System.out.println(analyze("banana"));
    }
}