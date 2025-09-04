class TicketCounter {
    private int availableTickets = 10; // only 3 tickets available

    // synchronized method → one thread at a time
    public synchronized void bookTicket(String customerName, int numberOfTickets) {
        if (numberOfTickets <= availableTickets) {
            System.out.println(customerName + " booked " + numberOfTickets + " ticket(s).");
            availableTickets -= numberOfTickets;
            System.out.println("Tickets left: " + availableTickets);
        } else {
            System.out.println("Sorry " + customerName + ", not enough tickets available.");
        }
    }
}

// Thread class for customers
class Customer extends Thread {
    TicketCounter counter;
    String customerName;
    int ticketsToBook;
    

    Customer(TicketCounter counter, String customerName, int ticketsToBook) {
        this.counter = counter;
        this.customerName = customerName;
        this.ticketsToBook = ticketsToBook;
    }

    public void run() {
        counter.bookTicket(customerName, ticketsToBook);
    }
}

public class TicketBookingThreadDemo {
    public static void main(String[] args) {
        TicketCounter counter = new TicketCounter();

        // Multiple customers (threads) booking tickets
        Customer c1 = new Customer(counter, "Alice", 2);
        Customer c2 = new Customer(counter, "Bob", 2);
        Customer c3 = new Customer(counter, "Charlie", 1);

        // Start booking (threads)
        c1.start();
        c2.start();
        c3.start();
    }
}
