package csd214.bookstore.pojos;

public class Android extends Mobile {


    private int storage;

    public Android() {
    }

    public int getStorage() {
        return storage;
    }

    public void setStorage(int storage) {
        this.storage = storage;
    }

    @Override
    public void initialize() {
        super.initialize(); // Pide Nombre, Precio y Color

        System.out.println("Enter Storage Capacity (GB):");
        try {

            this.storage = Integer.parseInt(getInput("128"));
        } catch (NumberFormatException e) {
            this.storage = 128;
        }
    }

    @Override
    public void edit() {
        super.edit();

        System.out.println("Edit Storage GB [" + this.storage + "]:");
        try {
            this.storage = Integer.parseInt(getInput(String.valueOf(this.storage)));
        } catch (NumberFormatException e) {

        }
    }

    @Override
    public void sellItem() {

        System.out.println("Selling " + getColor() + " Android Device (" + this.storage + "GB)...");
    }

    @Override
    public String toString() {

        return "Android: " + getName() + " (" + getColor() + ") - " + this.storage + "GB - $" + getPrice();
    }
}