package csd214.bookstore.pojos;

import java.util.Objects;
import java.util.Scanner;

public abstract class Stationery extends Product {
    private String name;
    private double price;
    private int copies;
    private String brand;

    public Stationery() {
    }

    public Stationery(String name, double price, int copies, String brand) {
        super();
        this.name = name;
        this.price = price;
        this.copies = copies;
        this.brand = brand;
    }


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getCopies() { return copies; }
    public void setCopies(int copies) { this.copies = copies; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }


    @Override
    public void initialize(Scanner input) {
        System.out.println("Enter Name:");
        this.name = input.nextLine();

        System.out.println("Enter Price:");
        try {
            this.price = Double.parseDouble(input.nextLine());
        } catch (NumberFormatException e) { this.price = 0.0; }

        System.out.println("Enter Copies:");
        try {
            this.copies = Integer.parseInt(input.nextLine());
        } catch (NumberFormatException e) { this.copies = 0; }

        System.out.println("Enter Brand:");
        this.brand = input.nextLine();
    }

    @Override
    public void edit(Scanner input) {
        System.out.println("Edit Name [" + this.name + "]:");
        String temp = input.nextLine();
        if (!temp.isEmpty()) this.name = temp;

        System.out.println("Edit Price [" + this.price + "]:");
        temp = input.nextLine();
        if (!temp.isEmpty()) {
            try {
                this.price = Double.parseDouble(temp);
            } catch (Exception e) {}
        }

        System.out.println("Edit Copies [" + this.copies + "]:");
        temp = input.nextLine();
        if (!temp.isEmpty()) {
            try {
                this.copies = Integer.parseInt(temp);
            } catch (Exception e) {}
        }

        System.out.println("Edit Brand [" + this.brand + "]:");
        temp = input.nextLine();
        if (!temp.isEmpty()) this.brand = temp;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Stationery)) return false;
        Stationery that = (Stationery) o;
        return Double.compare(that.price, price) == 0 &&
                copies == that.copies &&
                Objects.equals(name, that.name) &&
                Objects.equals(brand, that.brand);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, copies, brand);
    }
}
