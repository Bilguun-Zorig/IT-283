package Week08.HelpDesk;

import java.util.ArrayList;

public class TicketManager {

    private final ArrayList<Ticket> tickets;

    public TicketManager(){
        tickets = new ArrayList<>();
    }

    //Create
    public boolean addTicket(Ticket ticket){
        if (ticket == null){
            return  false;
        }
        tickets.add(ticket);
        return true;
    }

    //Read
    public Ticket getTicket(int index) {
        if (!(index >= 0 && index < tickets.size())){
            return  null;
        }
        return tickets.get(index);
    }
    //Update
    public boolean updateTicket(int index, Ticket update){
        if (!(index >= 0 && index < tickets.size()) || update == null){
            return  false;
        }
        tickets.set(index, update);
        return true;
    }
    //Delete
    public boolean deleteTicket(int index){
        tickets.remove(index);
        return  true;
    }

    //Print All
    public void printAll(){
        for (int i = 0; i < tickets.size(); i++){
            System.out.println(i + 1 +  ": " + tickets.get(i));
        }
    }

    //Get Total Number
    public int getTotalNum (){
        return tickets.size();
    }






}