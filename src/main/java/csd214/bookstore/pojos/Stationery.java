package csd214.bookstore.pojos;

import java.util.Objects;

public abstract class Stationery extends Product {
    private String brand;

    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public Stationery() {
    }
    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Stationery that)) return false;
        if (!super.equals(object)) return false;
        return java.util.Objects.equals(getBrand(), that.getBrand());
    }
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getBrand());
    }

    @Override
    public void initialize(){
        super.initialize();
        System.out.println("Enter Brand: ");
        this.brand = getInput("Generic");
    }
    @Override
    public void edit(){


        System.out.println("Edit Brand[" + this.brand + "]");
        this.brand = getInput(this.brand);
    }


}


