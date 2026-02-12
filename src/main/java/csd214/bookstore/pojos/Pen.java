package csd214.bookstore.pojos;

import java.util.Objects;
import java.util.Scanner;

public class Pen extends Stationery {
    private String color;

    public Pen() {
    }

    public Pen(String name, double price, int copies, String brand, String color) {
        super(name, price, copies, brand);
        this.color = color;
    }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    @Override
    public void initialize(Scanner input) {
        super.initialize(input);
        System.out.println("Enter Color:");
        this.color = input.nextLine();
    }

    @Override
    public void edit(Scanner input) {
        super.edit(input);
        System.out.println("Edit Color [" + this.color + "]:");
        String temp = input.nextLine();
        if (!temp.isEmpty()) this.color = temp;
    }

    @Override
    public void sellItem() {
        if (getCopies() > 0) {
            setCopies(getCopies() - 1);
            System.out.println("Sold 1 " + color + " Pen. Stock: " + getCopies());
        } else {
            System.out.println("Out of stock!");
        }
    }

    @Override
    public String toString() {
        return "Pen: " + getBrand() + " " + getName() + " (" + color + ") - $" + getPrice();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pen)) return false;
        if (!super.equals(o)) return false;
        Pen pen = (Pen) o;
        return Objects.equals(color, pen.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), color);
    }
}