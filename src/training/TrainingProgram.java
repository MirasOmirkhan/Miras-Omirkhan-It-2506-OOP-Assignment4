package training;

import exception.InvalidInputException;

public class TrainingProgram implements Trainable {

    private String title;
    private double price;

    public TrainingProgram(String title, double price) {
        if (price <= 0)
            throw new IllegalArgumentException("Price must be positive");
        this.title = title;
        this.price = price;
    }

    @Override
    public void conduct() {
        System.out.println("Training program " + title + " is running");
    }

    @Override
    public String toString() {
        return "Program: " + title + ", Price: " + price;
    }
}
