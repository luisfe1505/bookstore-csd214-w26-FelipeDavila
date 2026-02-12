package csd214.bookstore.pojos;

import java.util.Objects;
import java.util.Scanner;

public abstract class Mobile extends Product {
    private String name;
    private double price;
    private int copies;
    private String color;

    public Mobile() { }

    public Mobile(String name, double price, int copies, String color) {
        super();
        this.name = name;
        this.price = price;
        this.copies = copies;
        this.color = color;
    }


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getCopies() { return copies; }
    public void setCopies(int copies) { this.copies = copies; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    @Override
    public void initialize(Scanner input) {
        System.out.println("Enter Name:");
        this.name = input.nextLine();
        System.out.println("Enter Price:");
        try { this.price = Double.parseDouble(input.nextLine()); } catch (Exception e) { this.price = 0.0; }
        System.out.println("Enter Copies:");
        try { this.copies = Integer.parseInt(input.nextLine()); } catch (Exception e) { this.copies = 0; }

        System.out.println("Enter Color:");
        this.color = input.nextLine();
    }

    @Override
    public void edit(Scanner input) {
        System.out.println("Edit Name [" + this.name + "]:");
        String temp = input.nextLine();
        if (!temp.isEmpty()) this.name = temp;

        System.out.println("Edit Price [" + this.price + "]:");
        temp = input.nextLine();
        if (!temp.isEmpty()) {
            try { this.price = Double.parseDouble(temp); } catch (Exception e) {}
        }

        System.out.println("Edit Copies [" + this.copies + "]:");
        temp = input.nextLine();
        if (!temp.isEmpty()) {
            try { this.copies = Integer.parseInt(temp); } catch (Exception e) {}
        }

        System.out.println("Edit Color [" + this.color + "]:");
        temp = input.nextLine();
        if (!temp.isEmpty()) this.color = temp;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Mobile)) return false;
        Mobile mobile = (Mobile) o;
        return Double.compare(mobile.price, price) == 0 &&
                copies == mobile.copies &&
                Objects.equals(name, mobile.name) &&
                Objects.equals(color, mobile.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, copies, color);
    }
}