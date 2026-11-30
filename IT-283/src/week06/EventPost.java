package week06;

public class EventPost extends Post {

    private String eventName;
    private  String location;

    public  EventPost (String id, String author, String eventName, String location){
        super(id, author);
        this.eventName = eventName;
        this.location = location;

    }

    @Override
    public String getDetails(){
        return  super.getDetails() + "Event Name: " + eventName + " | Location: " + location;
    }


}
