package Week07.LibraryManagementSystem;

//Inheritance
public class Book extends LibraryItem {

    //Encapsulated
    private String author;
    //Demo difference between Encap and public
//    public  String content;

    public Book (String id, String title, String author){
        super(id, title);
        this.author = author;
//        this.content = content;
    }

    @Override
    public int getBorrowedDays() {
        return 7;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + "; Author: " + author;
    }

    @Override
    public String getCreator() {
        return author;
    }

    @Override
    public String getCreator(String str) {
        return "Prefix: " + str + " "  + author;
    }


    //Encapsulated method
//    private String  updateAuthor (String newAuth){
//        return this.author = newAuth;
//    }







}
