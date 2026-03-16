package bai4;

public class BookingCounter implements Runnable {

    private String name;
    private TicketPool roomA;
    private TicketPool roomB;
    private boolean lockAFirst;

    public BookingCounter(String name, TicketPool roomA, TicketPool roomB, boolean lockAFirst) {
        this.name = name;
        this.roomA = roomA;
        this.roomB = roomB;
        this.lockAFirst = lockAFirst;
    }

    public void sellCombo() {

        Ticket ticketA = null;
        Ticket ticketB = null;

        if (lockAFirst) {

            synchronized (roomA) {

                ticketA = roomA.getAvailableTicket();
                System.out.println(name + ": Đã lấy vé " + ticketA.getTicketId());

                synchronized (roomB) {

                    ticketB = roomB.getAvailableTicket();

                    if (ticketB != null) {

                        System.out.println(name + " bán combo thành công: "
                                + ticketA.getTicketId() + " & " + ticketB.getTicketId());

                    } else {

                        roomA.returnTicket(ticketA);
                        System.out.println(name + ": Không lấy được vé B");
                    }
                }
            }

        } else {

            synchronized (roomB) {

                ticketB = roomB.getAvailableTicket();
                System.out.println(name + ": Đã lấy vé " + ticketB.getTicketId());

                synchronized (roomA) {

                    ticketA = roomA.getAvailableTicket();

                    if (ticketA != null) {

                        System.out.println(name + " bán combo thành công: "
                                + ticketA.getTicketId() + " & " + ticketB.getTicketId());

                    } else {

                        roomB.returnTicket(ticketB);
                        System.out.println(name + ": Không lấy được vé A");
                    }
                }
            }

        }

    }

    @Override
    public void run() {

        while (true) {

            sellCombo();

            try {
                Thread.sleep(200);
            } catch (Exception e) {
            }

        }
    }
}