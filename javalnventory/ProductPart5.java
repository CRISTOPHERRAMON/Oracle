package javalnventory;

public class ProductPart5 {
    private int itemNumber;
    private String name;
    private int unitsInStock;
    private double price;

    public ProductPart5() {
        this.itemNumber = 0;
        this.name = null;
        this.unitsInStock = 0;
        this.price = 0.0;
    }

    public ProductPart5(int itemNumber, String name, int unitsInStock, double price) {
        this.itemNumber = itemNumber;
        this.name = name;
        this.unitsInStock = unitsInStock;
        this.price = price;
    }

    public int getItemNumber() {
        return itemNumber;
    }

    public void setItemNumber(int itemNumber) {
        this.itemNumber = itemNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(getName) {
        this.name = getName;
    }

    public int getUnitsInStock() {
        return unitsInStock;
    }

    public void setUnitsInStock(int unitsInStock) {
        this.unitsInStock = unitsInStock;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void addUnits(int count) {
        this.unitsInStock += count;
    }

    public void deductUnits(int count) {
        this.unitsInStock = Math.max(0, this.unitsInStock - count);
    }

    public double calculateInventoryValue() {
        return unitsInStock * price;
    }

    @Override
    public String toString() {
        return "Item Number: " + itemNumber +
               "\nName: " + name +
               "\nUnits in Stock: " + unitsInStock +
               "\nPrice: $" + price +
               "\nInventory Value: $" + calculateInventoryValue();
    }
}
