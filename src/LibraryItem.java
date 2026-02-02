public abstract class LibraryItem {
    private int itemId;
    private String title;
    private float fine;

    public LibraryItem(int itemId, String title, float fine) {
        this.itemId = itemId;
        this.title = title;
        this.fine = fine;
    }

    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public float getFine() { return fine; }
    public void setFine(float fine) { this.fine = fine; }

    public abstract float calculateFine(int daysLate);
    public abstract void displayDetails();
}
