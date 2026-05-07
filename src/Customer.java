public class Customer {

    private int customerId ;
    private char pickupPoint;
    private char dropingPoint;
    private int pickupTime;


    Customer(int customerId , char pickupPoint , char dropingPoint , int pickupTime){

        this.customerId = customerId;
        this.pickupPoint = pickupPoint;
        this.dropingPoint = dropingPoint;
        this.pickupTime = pickupTime;

    }


    public int getCustomerId(){
        return customerId;
    }

    public char getPickupPoint() {
        return pickupPoint;
    }

    public char getDropingPoint() {
        return dropingPoint;
    }

    public int getPickupTime(){
        return pickupTime;
    }
}
