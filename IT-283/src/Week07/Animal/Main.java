package Week07.Animal;

import week06.*;

public class Main {
    public static void main(String[] args) {


        Animal animal = new Animal();
//
//        animal.makeSound();
//        animal.makeSound(5);

//     Static         Dynamic
        Animal dog = new Dog();
        //Override
        dog.makeSound();
        //Overload
//        dog.makeSound(3);
//        dog.makeSound("A Dog");
        dog.makeMove();

        Animal cat = new Cat();
        //Override
//        cat.makeSound();
        //Overload
//        cat.makeSound(4);
//        cat.makeSound("I am a cat");

        Animal bird = new Bird();
        bird.makeSound();
        bird.makeSound("I am a bird");
        bird.makeSound(5);
        bird.makeMove();









    }
}







