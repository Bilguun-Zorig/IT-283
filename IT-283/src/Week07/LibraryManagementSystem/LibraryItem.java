package Week07.LibraryManagementSystem;

public abstract class LibraryItem {

    //Encapsulation
    private final  String id;
    private String title;
    private boolean borrowed;

    public LibraryItem(String id, String title){
        this.id = id;
        this.title = title;
        this.borrowed = false;
    }

    //Getters
    public String getId(){
        return  id;
    }
    public String getTitle(){
        return  title;
    }
    public boolean isBorrowed(){
        return  borrowed;
    }

    //Setters
    public boolean borrow (){
        if(borrowed){
            return false;
        }
        borrowed = true;
        return true;
    }
    public boolean returned  (){
        if(!borrowed){
            return false;
        }
        borrowed = false;
        return true;
    }

    public boolean setTitle(String title){
        if(title == null || title.isBlank()){
            return  false;
        }
        this.title = title;
        return true;
    }

    //Abstract method
    public abstract int getBorrowedDays();

    public String getDetails(){
        //shorter version of If else statement
//        if(borrowed){
//            status ="Borrowed";
//        } else {
//            status = "Available";
//        }
        String status = borrowed ? "Borrowed" : "Available";


        return "ID: " + id + "; Title: " + title + "; Borrowed Days: " + getBorrowedDays() + " days; Status: " + status;
    }

    @Override
    public String toString(){
        return getDetails();
    }

    //Overloading
    public abstract String getCreator();
    public abstract String getCreator(String str);


}
