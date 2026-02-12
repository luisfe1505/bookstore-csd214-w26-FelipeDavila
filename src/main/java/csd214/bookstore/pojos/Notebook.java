package csd214.bookstore.pojos;

import java.util.Objects;
import java.util.Scanner;

public class Notebook extends Stationery {
    private int pageCount;

    public Notebook() {
    }

    public Notebook(String name, double price, int copies, String brand, int pageCount) {
        super(name, price, copies, brand);
        this.pageCount = pageCount;
    }

    public int getPageCount() { return pageCount; }
    public void setPageCount(int pageCount) { this.pageCount = pageCount; }

    @Override
    public void initialize(Scanner input) {
        super.initialize(input);
        System.out.println("Enter Page Count:");
        try {
            this.pageCount = Integer.parseInt(input.nextLine());
        } catch (Exception e) { this.pageCount = 0; }
    }

    @Override
    public void edit(Scanner input) {
        super.edit(input);
        System.out.println("Edit Page Count [" + this.pageCount + "]:");
        String temp = input.nextLine();
        if (!temp.isEmpty()) {
            try {
                this.pageCount = Integer.parseInt(temp);
            } catch (Exception e) {}
        }
    }

    @Override
    public void sellItem() {
        if (getCopies() > 0) {
            setCopies(getCopies() - 1);
            System.out.println("Sold 1 Notebook. Stock: " + getCopies());
        } else {
            System.out.println("Out of stock!");
        }
    }

    @Override
    public String toString() {
        return "Notebook: " + getBrand() + " " + getName() + " (" + pageCount + " pgs) - $" + getPrice();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Notebook)) return false;
        if (!super.equals(o)) return false;
        Notebook notebook = (Notebook) o;
        return pageCount == notebook.pageCount;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), pageCount);
    }
}