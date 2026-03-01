package rideShare2;
/**
 Ride class
 ----------
 This class represents a ride option in the system.

 Each ride has:
 - name
 - price
 - ETA (in minutes)

 objects of this class are stored inside MyPriorityQueue.
 The priority is determined externally using a Comparator.
 */
public class Ride {
    private String name;
    private double price;
    private int etaMinutes;

   // Constructor: creates a Ride object.
    public Ride(String name, double price, int etaMinutes) {
        this.name = name;
        this.price = price;
        this.etaMinutes = etaMinutes;
    }

    //return ride name
    public String getName() {
        return name;
    }

    //return ride price
    public double getPrice() {
        return price;
    }

    //return estimated arrival time in minutes
    public int getEtaMinutes() {
        return etaMinutes;
    }

    //Converts Ride object to readable text.
    //This is automatically called when printing the object.
    @Override
    public String toString() {
        return name + " | $" + price + " | " + etaMinutes + " min";
    }

}
