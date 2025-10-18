import java.util.LinkedList;
import java.util.Queue;

public class QueuePractice {

    public static void main(String[] args) {

        Queue<String> nameQueue = new LinkedList<>();

        nameQueue.add("Alice");
        nameQueue.add("Bob");
        nameQueue.add("Charlie");
        nameQueue.add("David");

        System.out.println("The queue is: " + nameQueue);

        String frontPerson = nameQueue.peek();
        System.out.println("The person at the front is: " + frontPerson);

        nameQueue.remove();
        System.out.println("After removing one person, the queue is: " + nameQueue);

        nameQueue.remove();
        System.out.println("After removing another person, the queue is: " + nameQueue);

        int currentSize = nameQueue.size();
        System.out.println("The current size of the queue is: " + currentSize);

        boolean isEmpty = nameQueue.isEmpty();
        System.out.println("Is the queue empty? " + isEmpty);
    }
}