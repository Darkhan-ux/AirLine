public class Main {
    public static void main(String[] args) {

        Flight flight1 = new Flight("AI101", "New York", "London", 50);
        Flight flight2 = new Flight("BA202", "Paris", "Tokyo", 30);

        Passenger passenger1 = new Passenger("John Doe", "P1234567", 35);
        Passenger passenger2 = new Passenger("Alice Smith", "P9876543", 28);

        Booking booking1 = new Booking("B001", flight1, passenger1, 12);
        Booking booking2 = new Booking("B002", flight2, passenger2, 5);

        booking1.displayBookingInfo();
        System.out.println("--------------------");
        booking2.displayBookingInfo();

        if (booking1.getFlight().getFlightNumber().equals(booking2.getFlight().getFlightNumber())) {
            System.out.println("Both bookings are on the same flight.");
        } else {
            System.out.println("Bookings are on different flights.");
        }
    }
}
