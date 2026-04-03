import java.util.*;

public class Grades {
    public static void main(String[] args) {
        Map<String, Double> gpa = new HashMap<>();

        gpa.put("Ali", 3.5);
        gpa.put("Sadi", 3.9);
        gpa.put("John", 2.8);

        double max = Collections.max(gpa.values());
        System.out.println("Top students:");
        for (var e : gpa.entrySet()) {
            if (e.getValue() == max) {
                System.out.println(e.getKey());
            }
        }

        double avg = gpa.values().stream().mapToDouble(d -> d).average().orElse(0);
        System.out.println("Average: " + avg);

        long count = gpa.values().stream().filter(v -> v < avg).count();
        System.out.println("Below avg: " + count);
    }
}