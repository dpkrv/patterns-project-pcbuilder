package ru.synergy.academy.patterns.bridge;

public class Green implements Color {
    @Override public void apply(String shape) {
        System.out.println("Applying GREEN color to " + shape);
    }
}