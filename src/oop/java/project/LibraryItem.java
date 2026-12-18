package oop.java.project;

/** Abstraction: common contract for every item the library holds. */
public abstract class LibraryItem {
    // Encapsulation: private fields, accessed only via getters/setters
    private int id;
    private String title;
    private boolean borrowed;

    public LibraryItem(int id, String title) {
        this.id = id;
        this.title = title;
        this.borrowed = false;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public boolean isBorrowed() { return borrowed; }
    public void setBorrowed(boolean borrowed) { this.borrowed = borrowed; }

    /** Abstract: each subclass describes itself differently. */
    public abstract String getDetails();

    /** Abstract: each subclass has its own late-fee rule. */
    public abstract double calculateLateFee(int daysLate);

    @Override
    public String toString() { return getDetails(); }
}
