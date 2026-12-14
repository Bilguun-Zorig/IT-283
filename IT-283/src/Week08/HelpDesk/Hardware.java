package Week08.HelpDesk;

public  class Hardware extends Ticket {

    private final String device;

    public Hardware (String description, String device){
        super(description);
        this.device = device;
    }

    @Override
    public String getType(){
        return "Hardware";
    }
    @Override
    public String getDetails(){
        return super.getDetails() + " | Device: " + device;
    }












}