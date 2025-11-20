package com.example.sneakers;

/**
 * Кроссовки для футбола.
 */
public class FootballSneakers extends Sneakers {
    public FootballSneakers(String name, double cost, String producerName, String producerCountry) {
        super(name, cost, SneakerType.FOOTBALL, producerName, producerCountry);
    }
}
