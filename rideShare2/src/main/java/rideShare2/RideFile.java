/**
 RideFile class
 --------------
 This class reads ride data from a text file.

 Expected file format (comma separated):
 RideName,Price,ETA

 Example:
 UberX,17.85,4
 Comfort,19.85,4
 */
package rideShare2;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class RideFile {

    /**
     Reads rides from a file and converts them into Ride objects.

     param filePath path to the input file
     return list of Ride objects
     throws Exception if file reading fails
     */
    public static List<Ride> readFromFile(String filePath) throws Exception {
        List<Ride> rides = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;

        // Read file line by line
        while ((line = br.readLine()) != null) {

            String[] parts = line.split(",");

            // Extract ride information
            String name = parts[0];
            double price = Double.parseDouble(parts[1]);
            int eta = Integer.parseInt(parts[2]);

            // Create Ride object and add to list
            rides.add(new Ride(name, price, eta));
        }

        br.close();
        return rides;
    }
}
