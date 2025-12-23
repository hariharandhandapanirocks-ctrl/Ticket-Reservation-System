class Ticket {
    int ticketId;
    String passengerName;
    String source;
    String destination;
    String compartment;

    Ticket(int ticketId, String passengerName, String source, String destination, String compartment) {
        this.ticketId = ticketId;
        this.passengerName = passengerName;
        this.source = source;
        this.destination = destination;
        this.compartment = compartment;
    }
}