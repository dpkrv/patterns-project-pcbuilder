package ru.synergy.academy.patterns;

import ru.synergy.academy.patterns.bridge.*;
import ru.synergy.academy.patterns.builder.GamingPC;
import ru.synergy.academy.patterns.composite.*;
import ru.synergy.academy.patterns.facade.TravelFacade;
import ru.synergy.academy.patterns.proxy.*;

public class Main {
    public static void main(String[] args) {
        demoBuilder();
        demoProxy();
        demoComposite();
        demoFacade();
        demoBridge();
    }

    private static void demoBuilder() {
        System.out.println("=== BUILDER ===");
        GamingPC budget = new GamingPC.Builder("i5", "RTX 4060")
                .ram(16).build();

        GamingPC top = new GamingPC.Builder("i9", "RTX 5090")
                .ram(64).liquidCooling(true).rgbLighting(true).build();

        System.out.println(budget);
        System.out.println(top);
        System.out.println();
    }

    private static void demoProxy() {
        System.out.println("=== PROXY ===");
        HttpService client = new CachingProxy();
        client.get("https://example.com");
        client.get("https://example.com");
        System.out.println();
    }

    private static void demoComposite() {
        System.out.println("=== COMPOSITE ===");
        Menu file = new Menu("File");
        file.add(new MenuItem("New", 0));
        file.add(new MenuItem("Open", 0));
        file.add(new MenuItem("Exit", 0));

        Menu edit = new Menu("Edit");
        edit.add(new MenuItem("Copy", 0));
        edit.add(new MenuItem("Paste", 0));

        Menu root = new Menu("Main Menu");
        root.add(file);
        root.add(edit);

        root.print("");
        System.out.println("Total items: " + root.countItems());
        System.out.println();
    }

    private static void demoFacade() {
        System.out.println("=== FACADE ===");
        TravelFacade facade = new TravelFacade();
        facade.planTrip();
        System.out.println();
    }

    private static void demoBridge() {
        System.out.println("=== BRIDGE ===");
        Shape redCircle = new Circle(new Red());
        Shape blueSquare = new Square(new Blue());
        Shape greenCircle = new Circle(new Green());

        redCircle.draw();
        blueSquare.draw();
        greenCircle.draw();
        System.out.println();
    }
}