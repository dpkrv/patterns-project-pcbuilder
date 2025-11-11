package ru.synergy.academy.patterns.proxy;

import java.util.HashMap;
import java.util.Map;

public class CachingProxy implements HttpService {
    private final RealHttpService realService = new RealHttpService();
    private final Map<String, String> cache = new HashMap<>();

    @Override
    public String get(String url) {
        long start = System.nanoTime();
        String result = cache.computeIfAbsent(url, realService::get);
        long end = System.nanoTime();
        System.out.printf("CachingProxy: %s (%.2f ms)%n",
                cache.containsKey(url) ? "Cache HIT" : "Cache MISS", (end - start) / 1_000_000.0);
        return result;
    }
}