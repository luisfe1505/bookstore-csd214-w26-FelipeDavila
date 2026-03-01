package csd214.bookstore.pojos;

import java.util.Scanner;

public abstract class Mobile extends Product {


    private String color;

    public Mobile() {
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public void initialize(Scanner input) {

        System.out.println("Enter Color (e.g., Black, White):");
        this.color = getInput(input, "Black");
    }

    @Override
    public void edit(Scanner input) {

        System.out.println("Edit Color [" + this.color + "]:");
        this.color = getInput(input, this.color);
    }
    }