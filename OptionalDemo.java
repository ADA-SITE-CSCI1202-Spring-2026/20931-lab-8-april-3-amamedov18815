import java.util.*;

public class OptionalDemo {
    static Optional<String> findWord(String text, String prefix) {
        StringTokenizer st = new StringTokenizer(text, " .");

        while (st.hasMoreTokens()) {
            String word = st.nextToken();
            if (word.toLowerCase().startsWith(prefix.toLowerCase())) {
                return Optional.of(word);
            }
        }
        return Optional.empty();
    }

    public static void main(String[] args) {
        System.out.println(findWord("Today is a rainy day.", "rai"));
        System.out.println(findWord("Today is a rainy day.", "sun"));
    }
}