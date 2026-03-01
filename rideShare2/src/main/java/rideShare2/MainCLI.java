/**
 MainCLI class
 --------------
 This is the entry point of the application.
 It allows the user to interact with the program using
 a command-line interface (CLI).

 The program:
 1. Asks the user to choose a priority type
 2. Loads rides
 3. Builds a priority queue using a heap
 4. Removes and displays rides based on priority
 */
package rideShare2;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class MainCLI {
    public static void main(String[] args) {

       // Create Scanner object to read user input
        Scanner sc = new Scanner(System.in);

        //Ask user to choose priority type
        System.out.println("Choose priority:");
        System.out.println("1 - Lowest Price");
        System.out.println("2 - Fastest ETA");

        int choice = sc.nextInt();
        sc.nextLine(); // read and discard the newline after nextInt()

        // Build a comparator based on the user's choice
        Comparator<Ride> comparator;

        if (choice == 1) {
            comparator = Comparator.comparingDouble(Ride::getPrice);
        } else {
            comparator = Comparator.comparingInt(Ride::getEtaMinutes);
        }
        // Create a priority queue implemented using a heap
        MyPriorityQueue<Ride> pq = new MyPriorityQueue<>(comparator);

        pq.offer(new Ride("UberX", 17.85, 4));
        pq.offer(new Ride("Comfort", 19.85, 4));
        pq.offer(new Ride("Black", 27.98, 6));
        pq.offer(new Ride("UberXL", 20.98, 9));

        // // Menu loop for user interaction
        while (true) {
            System.out.println("\n1 - Show All");
            System.out.println("2 - Peek Best Ride");
            System.out.println("3 - Choose Ride");
            System.out.println("4 - Exit");

            int option = sc.nextInt();
            sc.nextLine(); // read and discard the newline after nextInt()

            if (option == 4) break;

            switch (option) {

                case 1:
                    // Show all rides currently stored in the heap (array order)
                    List<Ride> rides = pq.getAll();
                    for (Ride r : rides) {
                        System.out.println(r);
                    }
                    break;

                case 2:
                    // Peek shows the current best ride without removing it
                    System.out.println("Best: " + pq.peek());
                    break;

                case 3:
                    // Poll removes and returns the best ride (highest priority)
                    System.out.println("Chosen: " + pq.poll());
                    break;
            }
        }

        sc.close();
    }
}
