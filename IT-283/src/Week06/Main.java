package week06;

public class Main {
    public static void main(String[] args) {

//    MessagePost message = new MessagePost("IT283", "Shanon", "Learning OOP");
//
//    System.out.println(message.getLikes());
//    message.like();
//
//    System.out.println(message.getLikes());
//    System.out.println(message.getDetails());
//    System.out.println(message.getAuthor());


    NewsFeed feed = new NewsFeed();

//    feed.addPost(new MessagePost("IT101", "Bruno", "First class"));
//    feed.addPost(new PhotoPost("IT201", "Wendy", "image.jpg", "CCDC"));

    System.out.println(feed.addPost(new MessagePost("IT101", "Bruno", "First class")));
    System.out.println(feed.addPost(new PhotoPost("IT201", "Wendy", "image.jpg", "CCDC")));

        System.out.println(feed.getCount());

    feed.printAll();

    Post found = feed.getPosts("IT101");

    System.out.println(found.getDetails());
    found.like();

    System.out.println(found.getDetails());


    System.out.println(feed.updatePost("IT201", new PhotoPost("IT201", "Wendy", "updateImage.jpg", "CCDC")));

        Post foundPhoto = feed.getPosts("IT201");

        System.out.println(foundPhoto.getDetails());

        System.out.println(feed.deletePost("IT201"));
    System.out.println(feed.getCount());


    //Create EventPost that:
        //1. Extends Post superclass
        //2. Contains private eventName and location String fields
        //3. Uses a constructor with parameters for ID, author, event name, and location
        //4. Calls superclass constructor using super()
        //5. Provides getDetails() method that includes event name and location
        // Then, in Main.java, must creat an EventPost and add it to the existing NewsFeed

    NewsFeed event = new NewsFeed();

    event.addPost(new EventPost("LabWorkShop", "Alex", "OOP implementation", "Room 301"));

    event.printAll();












    }
}







