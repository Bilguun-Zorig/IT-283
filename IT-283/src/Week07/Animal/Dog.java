package Week07.Animal;

public class Dog extends Animal {

    @Override
    public void makeSound(){
//        super.makeSound();
        System.out.println("Dog barks");
    }

    @Override
    public  void makeMove(){
        System.out.println("Dog is walking");
    }




}
