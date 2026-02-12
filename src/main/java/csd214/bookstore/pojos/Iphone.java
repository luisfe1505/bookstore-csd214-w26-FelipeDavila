package csd214.bookstore.pojos;

import java.util.Objects;
import java.util.Scanner;

public class Iphone extends Mobile {
    private int storage;

    public Iphone() { }

    public Iphone(String name, double price, int copies, String color, int storage) {
        super(name, price, copies, color);
        this.storage = storage;
    }

    public int getStorage() { return storage; }
    public void setStorage(int storage) { this.storage = storage; }

    @Override
    public void initialize(Scanner input) {
        super.initialize(input);
        System.out.println("Enter Storage (GB):");
        try {
            this.storage = Integer.parseInt(input.nextLine());
        } catch (Exception e) { this.storage = 128; }
    }

    @Override
    public void edit(Scanner input) {
        super.edit(input);
        System.out.println("Edit Storage [" + this.storage + "]:");
        String temp = input.nextLine();
        if (!temp.isEmpty()) {
            try { this.storage = Integer.parseInt(temp); } catch (Exception e) {}
        }
    }

    @Override
    public void sellItem() {
        if (getCopies() > 0) {
            setCopies(getCopies() - 1);
            System.out.println("Sold 1 iPhone (" + storage + "GB). Stock: " + getCopies());
        } else {
            System.out.println("Out of stock!");
        }
    }

    @Override
    public String toString() {
        return "iPhone: " + getName() + " (" + getColor() + ") - " + storage + "GB - $" + getPrice();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Iphone)) return false;
        if (!super.equals(o)) return false;
        Iphone iphone = (Iphone) o;
        return storage == iphone.storage;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), storage);
    }
}