package ru.synergy.academy.patterns.facade;

public class TravelFacade {
    private final FlightBooking flight = new FlightBooking();
    private final HotelBooking hotel = new HotelBooking();
    private final CarRental car = new CarRental();

    public void planTrip() {
        try {
            flight.book();
            hotel.book();
            car.book();
        } catch (Exception e) {
            System.out.println("Error during booking: " + e.getMessage());
            cancelTrip();
        }
    }

    public void cancelTrip() {
        System.out.println("Cancelling trip due to unconfirmed vacation...");
        try { flight.cancel(); } catch (Exception ignored) {}
        try { hotel.cancel(); } catch (Exception ignored) {}
        try { car.cancel(); } catch (Exception ignored) {}
    }
}