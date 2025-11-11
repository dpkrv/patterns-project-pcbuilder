package ru.synergy.academy.patterns.bridge;

public class Square extends Shape {
    public Square(Color color) { super(color); }

    @Override
    public void draw() {
        System.out.print("Drawing Square: ");
        color.apply("Square");
    }
}