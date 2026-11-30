package week06;

import  java.util.ArrayList;

public class NewsFeed {

    private  ArrayList <Post> posts;

    public NewsFeed() {
        posts = new ArrayList<>();
    }

    //CRUD
    //Create
//    public void addPost(Post post){
//        posts.add(post);
//    }
    public boolean addPost(Post post){
        if(post == null
                || post.getId() == null
                || post.getId().isBlank()
                || findIndexById(post.getId()) != -1 ){
            return false;
        }
        posts.add(post);
        return true;
    }

    public int findIndexById(String id){
        if (id == null){
            return  -1;
        }

        int index = 0;

        while (index < posts.size()){
            if (id.equals(posts.get(index).getId())){
                return  index;
            }
            index ++;
        }

        return -1;

    }


    //Read
    //Retrieve a single item
    public Post getPosts (String id){
        int index = findIndexById(id);
        if (index >= 0) {
            return posts.get(index);
        }

        return  null;
    }

    //Retrieve all
    public void printAll (){
        if (posts.isEmpty()){
            System.out.print("Error: 404");
            return;
        }
        for (Post post : posts) {
            System.out.println(post.getDetails());
        }
    }

    //Update
    public boolean updatePost (String id, Post replacement){
        if (id == null || replacement == null || !id.equals(replacement.getId())){
            return false;
        }

        int index = findIndexById(id);

        if(index == -1){
            return  false;
        }

        posts.set(index, replacement);

        return true;

    }

    //Delete
    public boolean deletePost (String id){
        int index = findIndexById(id);
        if (index == -1){
            return  false;
        }

        posts.remove(index);
        return true;
    }

    //Return size of collection
    public int getCount(){
        return posts.size();
    }








}
