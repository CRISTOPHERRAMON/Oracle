package javalnventory;

public class DVD extends ProductPart5 {
    private String movieTitle;
    private int lengthMinutes;

    public DVD() {
        super();
        this.movieTitle = null;
        this.lengthMinutes = 0;
    }

    public DVD(int itemNumber, String name, int unitsInStock, double price, String movieTitle, int lengthMinutes) {
        super(itemNumber, name, unitsInStock, price);
        this.movieTitle = movieTitle;
        this.lengthMinutes = lengthMinutes;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public void setMovieTitle(String movieTitle) {
        this.movieTitle = movieTitle;
    }

    public int getLengthMinutes() {
        return lengthMinutes;
    }

    public void setLengthMinutes(int lengthMinutes) {
        this.lengthMinutes = lengthMinutes;
    }

    @Override
    public double calculateInventoryValue() {
        double baseValue = super.calculateInventoryValue();
        return baseValue + (baseValue * 0.05);
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nMovie Title: " + movieTitle +
               "\nLength: " + lengthMinutes + " mins" +
               "\nInventory Value (incl. 5% restocking fee): $" + calculateInventoryValue();
    }
}
