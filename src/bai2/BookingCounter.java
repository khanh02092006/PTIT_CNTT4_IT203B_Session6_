package bai2;

import java.util.Random;

public class BookingCounter implements Runnable {

    private String counterName;
    private TicketPool roomA;
    private TicketPool roomB;
    private int soldCount = 0;

    public BookingCounter(String counterName, TicketPool roomA, TicketPool roomB) {
        this.counterName = counterName;
        this.roomA = roomA;
        this.roomB = roomB;
    }

    public int getSoldCount() {
        return soldCount;
    }

    @Override
    public void run() {

        Random random = new Random();

        while (true) {

            if (roomA.remainingTickets() == 0 && roomB.remainingTickets() == 0) {
                break;
            }

            boolean chooseRoomA = random.nextBoolean();

            Ticket ticket = null;

            if (chooseRoomA) {

                ticket = roomA.sellTicket();

                if (ticket != null) {
                    System.out.println(counterName + " đã bán vé " + ticket.getTicketId());
                }

            } else {

                ticket = roomB.sellTicket();

                if (ticket != null) {
                    System.out.println(counterName + " đã bán vé " + ticket.getTicketId());
                }

            }

            if (ticket != null) {
                soldCount++;
            }

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }

        System.out.println(counterName + " bán được: " + soldCount + " vé");

    }
}