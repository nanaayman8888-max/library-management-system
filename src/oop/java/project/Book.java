package oop.java.project;

/** Inheritance: Book extends LibraryItem. */
public class Book extends LibraryItem {
    private String author;
    private static final double FEE_PER_DAY = 0.50;

    public Book(int id, String title, String author) {
        super(id, title);
        this.author = author;
    }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    @Override
    public String getDetails() {
        return "[Book] #" + getId() + " | " + getTitle() + " by " + author
                + " | " + (isBorrowed() ? "BORROWED" : "Available");
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate <= 0 ? 0 : daysLate * FEE_PER_DAY;
    }
}
