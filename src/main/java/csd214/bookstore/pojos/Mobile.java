package csd214.bookstore.pojos;

public abstract class Mobile extends Product {


    private String color;

    public Mobile() {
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
        System.out.println("Enter Color (e.g., Black, White):");
        this.color = getInput("Black");
    }

    @Override
    public void edit() {
        super.edit();
        System.out.println("Edit Color [" + this.color + "]:");
        this.color = getInput(this.color);
    }
}