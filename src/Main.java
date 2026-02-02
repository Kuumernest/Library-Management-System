public class Main {
    public static void main(String[] args) {
        Author author = new Author("Chinua Achebe", "achebe@email.com");

        LibraryItem book = new Book(101, "Things Fall Apart", 4500.0f, author);
        LibraryItem magazine = new Magazine(201, "National Geographic", "NatGeo");

        book.displayDetails();
        System.out.println("Book Fine (3 days late): " + book.calculateFine(3));

        System.out.println();

        magazine.displayDetails();
        System.out.println("Magazine Fine (3 days late): " + magazine.calculateFine(3));
    }
}
