import java.util.LinkedList;
import java.util.Queue;

public class TicketPool {

    private Queue<Ticket> tickets = new LinkedList<>();
    private String roomName;
    private int counter = 1;

    public TicketPool(String roomName, int initialTickets) {
        this.roomName = roomName;

        for (int i = 0; i < initialTickets; i++) {
            String code = roomName + "-" + String.format("%03d", counter++);
            tickets.add(new Ticket(code));
        }
    }

    public synchronized Ticket sellTicket() {
        if (tickets.isEmpty()) {
            return null;
        }
        return tickets.poll();
    }

    public synchronized void addTickets(int count) {
        for (int i = 0; i < count; i++) {
            String code = roomName + "-" + String.format("%03d", counter++);
            tickets.add(new Ticket(code));
        }
    }

    public synchronized int remainingTickets() {
        return tickets.size();
    }

    public String getRoomName() {
        return roomName;
    }
}