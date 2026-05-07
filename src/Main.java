import java.util.Scanner;

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n=====================================================");
        System.out.println("                 🚕 TAXI BOOKING SYSTEM");
        System.out.println("=====================================================");

        System.out.print("Enter Number of Taxis: ");
        int taxiCount = sc.nextInt();

        BookingSystem bookingSystem = new BookingSystem(taxiCount);

        while(true) {
            System.out.println("\n1️⃣  Book Taxi");
            System.out.println("2️⃣  View Taxi Details");
            System.out.println("3️⃣  Exit");
            System.out.println("-----------------------------------------------------");
            System.out.print("Enter Your Choice : ");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    System.out.print("Customer Id: ");
                    int id = sc.nextInt();

                    System.out.print("Pickup Point (A-F): ");
                    char pickup = sc.next().toUpperCase().charAt(0);

                    System.out.print("Drop Point (A-F): ");
                    char drop = sc.next().toUpperCase().charAt(0);

                    System.out.print("Pickup Time: ");
                    int time = sc.nextInt();

                    Customer customer = new Customer(id, pickup, drop, time);
                    bookingSystem.bookTaxi(customer);
                    break;

                case 2:
                    bookingSystem.displayTaxi();
                    break;

                case 3:
                    System.out.println("\n=================================");
                    System.out.println("Thank You For Using Our Service 🚕");
                    System.out.println("=================================");
                    sc.close();
                    return;

                default:
                    System.out.println("\n❌ Invalid Choice! Try Again.");
            }
        }
    }
}