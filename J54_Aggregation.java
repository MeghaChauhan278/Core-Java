import javax.sound.sampled.SourceDataLine;

class Book {
    String title;
    int pages;

    Book(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }

    String displayInfo() {
        return this.title + " (" + this.pages + ") pages";
    }
}

class Library {
    String name;
    int year;
    Book[] books;

    Library(String name, int year, Book[] books) {
        this.name = name;
        this.year = year;
        this.books = books;
    }
    void displayInfo() {
        System.out.println("The " + this.year + " " + this.name);
        System.out.println("Books available: ");
        for(Book book:books){
            System.out.println(book.displayInfo());
        }
    }    
}

public class J54_Aggregation {
    public static void main(String[] args) {

        
        Book book1 = new Book("Harry potter", 423);
        Book book2 = new Book("2 Twoers", 493);
        Book book3 = new Book("king", 49);
        
        Book[] books = { book1, book2, book3 };
        
        for (Book book : books) {
            System.out.println(book.displayInfo());
        }
        System.out.println("--------------------------------------------------");
        // System.out.println(book1.displayInfo());

        Library library = new Library("abc", 1999, books);
        library.displayInfo();

    }
}

/*
 * Aggregation = Represents a "has-a" relationship b/w objects.
 * One object contain another object as a part of its structure,
 * but the contained object/s can exits independently.
 */

// no need of extends and implements
//Objects can exist independently