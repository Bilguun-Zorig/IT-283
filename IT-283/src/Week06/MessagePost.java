package week06;

public class MessagePost extends Post {

    private String message;

    public MessagePost(String id,String author, String message){
        super(id, author);
        this.message = message;
    }

    public String getMessage(){
        return  message;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + " | Message: " + message;
    }







}
