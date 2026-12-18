package oop.java.project;

/** Inheritance: Magazine extends LibraryItem. */
public class Magazine extends LibraryItem {
    private int issueNumber;
    private static final double FEE_PER_DAY = 0.25;
    private static final double MAX_FEE = 5.00; // magazines are capped

    public Magazine(int id, String title, int issueNumber) {
        super(id, title);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() { return issueNumber; }
    public void setIssueNumber(int issueNumber) { this.issueNumber = issueNumber; }

    @Override
    public String getDetails() {
        return "[Magazine] #" + getId() + " | " + getTitle() + " (Issue " + issueNumber
                + ") | " + (isBorrowed() ? "BORROWED" : "Available");
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate <= 0 ? 0 : Math.min(daysLate * FEE_PER_DAY, MAX_FEE);
    }
}
