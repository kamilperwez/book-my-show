package dev.kamil.BookMyShow.entity;

import java.util.List;

public class Ticket extends BaseModel {
    private TransactionPaymentStatus payment;
    private User user;
    private Show show;
    private List<ShowSeat> showSeatList;
    private TicketStatus ticketStatus;
}
