package csd214.bookstore.pojos;

import java.io.Serializable;

// Marked abstract because it implements SaleableItem but doesn't implement getPrice()
// (Price is defined in children: Ticket and Publication)
public abstract class Product extends Editable implements SaleableItem, Serializable {
    private String productId;

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    private String name;
    private double price;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    @Override
    public void initialize() {
        System.out.println("Enter Product Name:");
        this.name = getInput("Generic Product");

        System.out.println("Enter Price:");
        try {

            this.price = Double.parseDouble(getInput("0.0"));
        } catch (NumberFormatException e) {
            this.price = 0.0;
        }
    }


    @Override
    public void edit() {

        System.out.println("Edit Name [" + this.name + "]:");
        this.name = getInput(this.name);


        System.out.println("Edit Price [" + this.price + "]:");
        try {

            this.price = Double.parseDouble(getInput(String.valueOf(this.price)));
        } catch (NumberFormatException e) {

        }
    }
}
