package csd214.bookstore.pojos;

import java.util.Objects;
import java.util.Scanner;

public class Iphone extends Mobile {

    private String name;
    private double price;
    private int copies;
    private int storage;

    public Iphone() {
        super();
    }

    public Iphone(String name, double price, int copies, String color, int storage) {
        super();
        this.name = name;
        this.price = price;
        this.copies = copies;
        setColor(color);
        this.storage = storage;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getCopies() { return copies; }
    public void setCopies(int copies) { this.copies = copies; }

    public int getStorage() { return storage; }
    public void setStorage(int storage) { this.storage = storage; }


    @Override
    public double getPrice() { return price; }

    public void setPrice(double price) { this.price = price; }

    @Override
    public void sellItem() {
        if (this.copies > 0) {
            this.copies--;
        }
    }

    @Override
    public void initialize(Scanner input) {
        super.initialize(input);
        System.out.println("Enter Storage in GB (<0>): ");
        this.storage = getInput(input, 0);
    }

    @Override
    public void edit(Scanner input) {
        super.edit(input);
        System.out.println("Edit Storage in GB [" + this.storage + "]:");
        this.storage = getInput(input, this.storage);
    }

    @Override
    public String toString() {
        return "Iphone{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", storage=" + storage + "GB" +
                "} " + super.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Iphone)) return false;
        if (!super.equals(o)) return false;
        Iphone iphone = (Iphone) o;
        return storage == iphone.storage &&
                Double.compare(iphone.price, price) == 0 &&
                Objects.equals(name, iphone.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), name, price, storage);
    }
}