package bai4;

public class Main {

    public static void main(String[] args) {

        TicketPool roomA = new TicketPool("A", 5);
        TicketPool roomB = new TicketPool("B", 5);

        BookingCounter c1 = new BookingCounter("Quầy 1", roomA, roomB, true);
        BookingCounter c2 = new BookingCounter("Quầy 2", roomA, roomB, false);

        new Thread(c1).start();
        new Thread(c2).start();
    }
}