package Week07.LibraryManagementSystem;

public class DVD extends LibraryItem{

    //Encapsulation
    private String director;

    public DVD (String id, String title, String director){
        super(id, title);
        this.director = director;
    }

    @Override
    public int getBorrowedDays() {
        return 14;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + "; Director: " + director;
    }

    @Override
    public String getCreator() {
        return director;
    }

    @Override
    public String getCreator(String str) {
        return "Prefix: " + director;
    }


}
