package week06;

public class Post {

    private String id;
    private String author;
    private int likes;

    public Post (String id, String author){
        this.id = id;
        this.author = author;
        this.likes = 0;
    }

    public String getId (){
        return id;
    }

    public String getAuthor() {
        return author;
    }

    public int getLikes(){
        return  likes;
    }

    public void like(){
        likes ++;
    }

    public  String getDetails () {
        return "[" + id + "] by " + author + " (like: " + likes + ")";
    }

}
