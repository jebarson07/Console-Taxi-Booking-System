import java.util.ArrayList;
import java.util.List;

public class BookingSystem {

    private List<Taxi> taxis;
    int bookingId = 1;

    BookingSystem(int taxiCount) {

        taxis = new ArrayList<>();

        for (int i = 1; i <= taxiCount; i++) {
            taxis.add(new Taxi(i));
        }

    }

    public int calculateCharges(char picupPoint, char dropingPoint) {

        int distance = Math.abs(picupPoint - dropingPoint);
        int charges = 100;
        distance -= 5;
        charges = charges + (distance * 10);

        return charges;
    }


    // Find Taxi

    Taxi findTaxi(char picupPoint, int picupTime) {
        List<Taxi> freeTaxi = new ArrayList<>();
        for (Taxi t : taxis) {
            if (t.checkIsFree(picupPoint, picupTime)) {
                freeTaxi.add(t);
            }
        }

        // Taxi is Empty return null
        if (freeTaxi.isEmpty()) {
            return null;
        }

        // Find MIN_DISTANCE_TAXI
        int minDistance = Integer.MAX_VALUE;

        for (Taxi t : freeTaxi) {

            int distance = Math.abs(picupPoint - t.getCurrentSpot());
            minDistance = Math.min(minDistance, distance);
        }

        // ADD MINIUM DISTANCE TAXI IN LIST
        List<Taxi> minDistanceTaxi = new ArrayList<>();

        for (Taxi t : freeTaxi) {
            int distance = Math.abs(picupPoint - t.getCurrentSpot());
            if (distance == minDistance) {
                minDistanceTaxi.add(t);
            }
        }

        // ALL TAXI HAVE MINIUM DISTANCE SO RETURN MIN EARNINGS SO WE CAN FIND MIN EARNINGS

        Taxi selectedTaxi = minDistanceTaxi.get(0);

        for (Taxi t : minDistanceTaxi) {
            if (t.getEarnings() < selectedTaxi.getEarnings()) {
                selectedTaxi = t;
            }
        }


        return selectedTaxi;
    }

    void bookTaxi(Customer c) {
        Taxi selected = findTaxi(c.getPickupPoint(), c.getPickupTime());

        if (selected == null) {
            System.out.println("Taxi Is Not Available");
            return;
        }

        int travelTime = Math.abs(c.getPickupPoint() - c.getDropingPoint());
        int dropTime = travelTime + c.getPickupTime();
        int charges = calculateCharges(c.getPickupPoint(), c.getDropingPoint());

        Booking booking = new Booking(bookingId, dropTime, charges, c);
        bookingId++;

        selected.assignBookings(booking);
        selected.setFreeTime(dropTime);
        selected.setEarnings(selected.getEarnings() + charges);
        selected.setCurrentSpot(c.getDropingPoint());

        System.out.println(" Taxi " + selected.getTaxiId() + " is Allocated ");


    }

    Taxi findNextAvailableTaxi() {
        Taxi earliestTaxi = taxis.get(0);
        for (Taxi t : taxis) {
            if (t.getFreeTime() < earliestTaxi.getFreeTime()) {
                earliestTaxi = t;
            }
        }

        return earliestTaxi;
    }
    
    void displayTaxi() {
        System.out.println("\n==============================================================");
        System.out.println("                       🚕 TAXI DETAILS");
        System.out.println("==============================================================");

        System.out.printf("%-10s %-15s %-15s %-10s\n",
                "Taxi ID", "Current Location", "Total Earnings", "Trips");

        System.out.println("--------------------------------------------------------------");

        for (Taxi taxi : taxis) {
            System.out.printf("%-10s %-15c %-15d %-10d\n",
                    "T" + taxi.getTaxiId(),
                    taxi.getCurrentSpot(),
                    taxi.getEarnings(),
                    taxi.getBookings().size());
        }
        System.out.println("==============================================================");
    }
}
