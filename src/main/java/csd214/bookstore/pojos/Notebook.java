package csd214.bookstore.pojos;

public class Notebook extends Stationery {

    private int pageCount;

    public Notebook() {
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }


    @Override
    public void initialize() {

        super.initialize();


        System.out.println("Enter Page Count:");
        try {

            this.pageCount = Integer.parseInt(getInput("0"));
        } catch (NumberFormatException e) {
            this.pageCount = 0;
        }
    }

    @Override
    public void sellItem() {

        System.out.println("Selling " + getBrand() + " Notebook with " + this.pageCount + " pages...");
    }
    @Override
    public String toString() {
        return "Notebook: " + getBrand() + " " + getName() + " - " + this.pageCount + " pages - $" + getPrice();
    }
}
