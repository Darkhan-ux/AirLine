public class Flight {
    private String flightNumber;
    private String origin;
    private String destination;
    private int seatsAvailable;

    public Flight(String flightNumber, String origin, String destination, int seatsAvailable) {
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.seatsAvailable = seatsAvailable;
    }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public int getSeatsAvailable() { return seatsAvailable; }
    public void setSeatsAvailable(int seatsAvailable) { this.seatsAvailable = seatsAvailable; }

    public void displayFlightInfo() {
        System.out.println("Flight " + flightNumber + ": " + origin + " -> " + destination + ", Seats Available: " + seatsAvailable);
    }
}
