import java.util.*;

public class SortedLinkedList {
    public static void main(String[] args) {
        List<Integer> list1 = new LinkedList<>();
        Random rand = new Random();

        long start1 = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            int num = rand.nextInt(1000);
            int j = 0;
            while (j < list1.size() && list1.get(j) < num) j++;
            list1.add(j, num);
        }
        long end1 = System.nanoTime();

        List<Integer> list2 = new LinkedList<>();
        long start2 = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            list2.add(rand.nextInt(1000));
        }
        Collections.sort(list2);
        long end2 = System.nanoTime();

        System.out.println("Insert sorted time: " + (end1 - start1));
        System.out.println("Add then sort time: " + (end2 - start2));
    }
}