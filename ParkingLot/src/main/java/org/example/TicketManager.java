package org.example;

import java.util.HashMap;
import java.util.Map;

public class TicketManager {
    private final Map<String,Ticket> activeTickets=new HashMap<String,Ticket>();
    
    public void addTicket(Ticket ticket)
    {
        activeTickets.put(ticket.getTicketId(),ticket);
    }
    
    public Ticket getTicket(String ticketId)
    {
        return activeTickets.get(ticketId);
    }
    
    public void removeTicket(String ticketId)
    {
        activeTickets.remove(ticketId);
    }
    
}
