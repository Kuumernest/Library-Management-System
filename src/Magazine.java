public class Magazine extends LibraryItem {
    public String publisher;

    public Magazine(int itemId, String title, String publisher) {
        super(itemId, title, 5.0f); // fine fixed at 5.0
        this.publisher = publisher;
    }

    @Override
    public float calculateFine(int daysLate) {
        return daysLate * getFine();
    }

    @Override
    public void displayDetails() {
        System.out.println("Magazine ID: " + getItemId());
        System.out.println("Title: " + getTitle());
        System.out.println("Publisher: " + publisher);
    }
}
