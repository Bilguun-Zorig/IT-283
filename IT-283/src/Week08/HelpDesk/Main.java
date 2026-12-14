package Week08.HelpDesk;


public class Main {
    public static void main(String[] args) {


        //IT help desk
        //HardwareTicket - Computer, printer, monitor, other issues
        //SoftwareTicket - application, OS, or other issues

        //CRUD - user create tickets, get a single ticket, display all tickets, update ticket info, delete ticket, resolve tickets, handle invalid input

        //- Classes
        // Resolvable - interface - isResolved or resolve
        // Ticket
        // HardwareTicket and SoftwareTicket
        // TicketManager
//
//        Ticket hardware = new Hardware("Laptop will not start", "Laptop");
//        System.out.println(hardware);
//
//        Ticket software = new Software("Out dated OS", "OS");
//        System.out.println(software);
//
//
//        hardware.resolve();
//        System.out.println(hardware.isResolved());
//        System.out.println(hardware.getDescription());
//        System.out.println(hardware.getType());
//        System.out.println(hardware.getDetails());


        //CRUD Implementation

        TicketManager manager = new TicketManager();

        manager.addTicket(new Hardware("Laptop doesn't start", "Dell Laptop"));
        manager.addTicket(new Software("Email is not working", "Outlook"));
        manager.addTicket(new Software("OS  is out dated", "Operating System"));


//       System.out.println( manager.getTicket(0));

//       manager.printAll();
       System.out.println(manager.getTotalNum());














    }
}







