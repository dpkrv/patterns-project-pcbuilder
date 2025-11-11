package ru.synergy.academy.patterns.composite;

public interface MenuComponent {
    void print(String indent);
    int countItems();
}