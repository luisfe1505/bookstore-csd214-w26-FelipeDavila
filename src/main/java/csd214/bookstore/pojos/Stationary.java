package csd214.bookstore.pojos;

import java.util.Objects;

public abstract class Stationary extends Product {
    private String brand;

    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public Stationary() {
    }

    public boolean equals(Object object) {
        if (!(object instanceof Stationary that)) return false;
        if (!super.equals(object)) return false;
        return java.util.Objects.equals(getBrand(), that.getBrand());
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), getBrand());
    }
}
}
