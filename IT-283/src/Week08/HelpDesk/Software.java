package Week08.HelpDesk;

public class Software extends Ticket {

    private  final String app;

    public Software(String description, String app){
        super(description);
        this.app = app;
    }

    @Override
    public String getType(){
        return "Software";
    }

    @Override
    public String getDetails(){
        return super.getDetails() + " | Software: " + app;
    }




}