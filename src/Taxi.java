import java.util.ArrayList;
import java.util.List;

public class Taxi {

    private int taxiId;
    private char currentSpot;
    private int freeTime ;
    private int earnings;
    private List<Booking> bookings;


    Taxi(int id){
        this.taxiId = id;
        this.currentSpot = 'A';
        this.freeTime = 0;
        this.earnings = 0;
        this.bookings = new ArrayList<>();
    }

    public int getTaxiId(){
        return taxiId;
    }
    public char getCurrentSpot(){
        return currentSpot;
    }
    public int getFreeTime(){
        return freeTime;
    }
    public List<Booking> getBookings(){
        return bookings;
    }

    public int getEarnings(){
        return earnings;
    }

    public void setFreeTime(int freeTime){
        this.freeTime = freeTime;
    }

    public void setTaxiId(int taxiId) {
        this.taxiId = taxiId;
    }

    public void assignBookings(Booking booking){
        bookings.add(booking);
    }

    public void setEarnings(int earnings){
        this.earnings = earnings;
    }
    public void setCurrentSpot(char currentSpot){
        this.currentSpot = currentSpot;
    }

    public boolean checkIsFree(char pickup ,int pickupTime ){

        int distance = Math.abs(pickup - currentSpot);

        if(freeTime + distance <= pickupTime){
            return true;
        }

        return false;
    }
}
