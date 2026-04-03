import java.util.*;

public class MapsExample {
    public static void main(String[] args) {
        Map<String, Integer> ages = new TreeMap<>(Collections.reverseOrder());

        ages.put("Ali", 20);
        ages.put("Sadi", 25);
        ages.put("John", 22);

        for (String key : ages.keySet()) {
            System.out.println(key + " " + ages.get(key));
        }

        Iterator<Map.Entry<String, Integer>> it = ages.entrySet().iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        System.out.println(ages);

        List<Map.Entry<String, Integer>> list = new ArrayList<>(ages.entrySet());
        list.sort((a, b) -> b.getValue() - a.getValue());

        System.out.println("Sorted by values:");
        for (var e : list) {
            System.out.println(e);
        }
    }
}