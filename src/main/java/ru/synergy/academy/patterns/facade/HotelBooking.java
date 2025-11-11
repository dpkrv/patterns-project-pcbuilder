package ru.synergy.academy.patterns.facade;

public class HotelBooking {
    public void book() { throw new RuntimeException("Hotel unavailable"); }
    public void cancel() { System.out.println("Hotel booking cancelled"); }
}