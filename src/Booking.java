public class Booking {
    private String bookingId;
    private Flight flight;
    private Passenger passenger;
    private int seatNumber;

    public Booking(String bookingId, Flight flight, Passenger passenger, int seatNumber) {
        this.bookingId = bookingId;
        this.flight = flight;
        this.passenger = passenger;
        this.seatNumber = seatNumber;
    }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }

    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }

    public int getSeatNumber() { return seatNumber; }
    public void setSeatNumber(int seatNumber) { this.seatNumber = seatNumber; }

    public void displayBookingInfo() {
        System.out.println("Booking ID: " + bookingId + ", Seat Number: " + seatNumber);
        flight.displayFlightInfo();
        passenger.displayPassengerInfo();
    }
}
