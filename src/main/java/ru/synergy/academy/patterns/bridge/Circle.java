package ru.synergy.academy.patterns.bridge;

public class Circle extends Shape {
    public Circle(Color color) { super(color); }

    @Override
    public void draw() {
        System.out.print("Drawing Circle: ");
        color.apply("Circle");
    }
}