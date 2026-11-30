package week06;

public class PhotoPost extends Post {

    private String filename;
    private String caption;


    public PhotoPost (String id,
                      String author,
                      String filename,
                      String caption) {
        super(id, author);
        this.filename = filename;
        this.caption = caption;

    }

    @Override
    public String getDetails() {
        return  super.getDetails() + " | Photo: " + filename + " (" +caption + ")";
    }






}
