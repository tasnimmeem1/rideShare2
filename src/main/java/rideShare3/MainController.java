/**
 MainController class
 --------------------
 This class controls the behavior of the graphical user interface.

 It connects the GUI components defined in the FXML file
 with the program logic.

 The controller allows the user to:
 - Select a ride priority (Lowest Price or Fastest ETA)
 - View all available rides
 - Peek the best ride according to the selected priority
 - Choose a ride (remove it from the priority queue)

 The rides are stored in a custom heap-based priority queue
 implemented in the MyPriorityQueue class.
 */
package rideShare3;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;

import java.util.Comparator;
import java.util.List;

public class MainController {

    @FXML
    private ComboBox<String> priorityBox;

    @FXML
    private TextArea outputArea;

    private MyPriorityQueue<Ride> pq;

    @FXML
    public void initialize() {
        priorityBox.getItems().addAll("Lowest Price", "Fastest ETA");
        priorityBox.setValue("Lowest Price");
        initializeQueue();
        showAll();
    }

    private void initializeQueue() {
        Comparator<Ride> comparator;

        if ("Fastest ETA".equals(priorityBox.getValue())) {
            comparator = Comparator.comparingInt(Ride::getEtaMinutes);
        } else {
            comparator = Comparator.comparingDouble(Ride::getPrice);
        }

        pq = new MyPriorityQueue<>(comparator);

        pq.offer(new Ride("UberX", 17.85, 4));
        pq.offer(new Ride("Comfort", 19.85, 4));
        pq.offer(new Ride("Black", 27.98, 6));
        pq.offer(new Ride("UberXL", 20.98, 9));
    }

    @FXML
    private void changePriority() {
        initializeQueue();
        outputArea.setText("Priority changed to: " + priorityBox.getValue() + "\n\n");
        appendAll();
    }

    @FXML
    private void showAll() {
        outputArea.clear();
        appendAll();
    }

    @FXML
    private void peekBestRide() {
        Ride best = pq.peek();

        if (best == null) {
            outputArea.setText("Best Ride: Queue is empty.");
        } else {
            outputArea.setText("Best Ride:\n" + best);
        }
    }

    @FXML
    private void chooseRide() {
        Ride chosen = pq.poll();

        if (chosen == null) {
            outputArea.setText("No rides available. Queue is empty.");
        } else {
            outputArea.setText("Chosen Ride:\n" + chosen + "\n\nRemaining Rides:\n");
            appendAll();
        }
    }

    private void appendAll() {
        List<Ride> rides = pq.getAll();

        if (rides.isEmpty()) {
            outputArea.appendText("Queue is empty.");
            return;
        }

        for (Ride ride : rides) {
            outputArea.appendText(ride + "\n");
        }
    }
}