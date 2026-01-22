package csd214.bookstore.pojos;

public class pen extends Stationery {

    // 2. Campo único: color
    private String color;

    public pen() {
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }


    @Override
    public void initialize() {

        super.initialize();
        System.out.println("Enter Color:");
        this.color = getInput("Blue");
    }

    @Override
    public void sellItem() {
        System.out.println("Selling " + this.color + " Pen...");
    }
    @Override
    public String toString() {
        return "Pen: " + getBrand() + " " + getName() + " (" + this.color + ") - $" + getPrice();
    }
}

