package Week07.Animal;

public class Animal {


    public void makeSound(){
        System.out.println("Animal make sound");
    }
    //Overload
    public void makeSound(int times){
        for(int i=0; i< times; i++){
            makeSound();
        }
    }
    //Overload
    public void makeSound(String name){
        System.out.println(name);
    }

    public  void makeMove(){
        System.out.println("I am walking");
    }


}
