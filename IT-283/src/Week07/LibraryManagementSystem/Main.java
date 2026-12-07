package Week07.LibraryManagementSystem;

import Week07.Animal.Animal;
import Week07.Animal.Bird;
import Week07.Animal.Cat;
import Week07.Animal.Dog;

public class Main {
    public static void main(String[] args) {

//    LibraryItem libitem = new LibraryItem("1234", "Test Title");
//
//    System.out.println(libitem.getId());
    LibraryItem book = new Book("1234", "Java OOP", "Columbia College");
    System.out.println(book.getBorrowedDays());
    System.out.println(book);
    System.out.println(book.getCreator());
    System.out.println(book.getCreator("Mr"));

//    String content = book.content;
//        Book book2 = new Book("1234", "Java OOP", "Columbia College", "Java");


LibraryItem dvd = new DVD("234235", "Java tutorials", "CCDC");

System.out.println(dvd);
System.out.println(dvd.getId());
System.out.println(dvd.getTitle());








    }
}







