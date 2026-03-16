package bai3;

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

            Ticket ticket = null;

            boolean chooseRoomA = random.nextBoolean();

            if (chooseRoomA) {

                System.out.println(counterName + " bán vé phòng A");

                ticket = roomA.sellTicket();

                if (ticket == null) {
                    ticket = roomB.sellTicket();
                }

            } else {

                System.out.println(counterName + " bán vé phòng B");

                ticket = roomB.sellTicket();

                if (ticket == null) {
                    ticket = roomA.sellTicket();
                }

            }

            if (ticket != null) {

                System.out.println(counterName + " đã bán vé " + ticket.getTicketId());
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