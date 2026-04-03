import java.util.*;

class Task {
    String name;
    int priority;
    int duration;

    public Task(String name, int priority, int duration) {
        this.name = name;
        this.priority = priority;
        this.duration = duration;
    }
}

public class PriorityQueueExample {
    public static void main(String[] args) {
        PriorityQueue<Task> pq = new PriorityQueue<>(
            (a, b) -> b.priority - a.priority
        );

        pq.add(new Task("Task1", 5, 4));
        pq.add(new Task("Task2", 2, 2));
        pq.add(new Task("Task3", 8, 6));

        int availableTime = 7;
        int usedTime = 0;

        while (!pq.isEmpty()) {
            Task t = pq.poll();
            if (usedTime + t.duration <= availableTime) {
                usedTime += t.duration;
                System.out.println("Doing: " + t.name);
            } else {
                System.out.println("Cannot complete: " + t.name);
            }
        }

        System.out.println("Used time: " + usedTime + "/" + availableTime);
    }
}