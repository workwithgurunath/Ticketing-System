package service;
import java.util.*;
import model.*;
 
public class TicketService {

    public TicketService() {
    }
 
    Map<String, Ticket> tickets = new HashMap<>();
 
    public Ticket createTicket(TicketType type, String id, String title) {
        Ticket t;
         if (tickets.containsKey(id)) {
        throw new IllegalArgumentException("Ticket with ID " + id + " already exists");
    }
        if (type == TicketType.STORY) {
            t = new Story(id, title);
        } else if (type == TicketType.EPIC) {
            t = new Epic(id, title);
        } else {
            t = new OnCall(id, title);
        }
 
        tickets.put(id, t);
        return t;
    }
 
    public Ticket getTicket(String id) {
        return tickets.get(id);
    }
 
    public void updateStatus(String id, Status status) {
        Ticket t = tickets.get(id);
        if (t != null) {
            t.updateStatus(status);
        }
    }
}
