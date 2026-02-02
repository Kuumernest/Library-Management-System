public class Book extends LibraryItem {
    public float price;
    private Author author;

    public Book(int itemId, String title, float price, Author author) {
        super(itemId, title, 2.0f); // fine fixed at 2.0
        this.price = price;
        this.author = author;
    }

    @Override
    public float calculateFine(int daysLate) {
        return daysLate * getFine();
    }

    @Override
    public void displayDetails() {
        System.out.println("Book ID: " + getItemId());
        System.out.println("Title: " + getTitle());
        System.out.println("Author Name: " + author.authorName);
        System.out.println("Author Email: " + author.authorEmail);
    }
}
