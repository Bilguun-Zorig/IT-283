package Week07.Animal;

public class Bird extends Animal{

    @Override
    public  void makeSound(){
        System.out.println("Sing");
    }

    @Override
    public  void makeMove(){
        System.out.println("I am flying");
    }


}
