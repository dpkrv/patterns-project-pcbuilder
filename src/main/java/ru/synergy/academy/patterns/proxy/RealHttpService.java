package ru.synergy.academy.patterns.proxy;

public class RealHttpService implements HttpService {
    @Override
    public String get(String url) {
        System.out.println("RealHttpService: Loading from network: " + url);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "HTML content of " + url;
    }
}