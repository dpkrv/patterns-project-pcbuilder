package ru.synergy.academy.patterns.bridge;

public class Blue implements Color {
    @Override public void apply(String shape) {
        System.out.println("Applying BLUE color to " + shape);
    }
}