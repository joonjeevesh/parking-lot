package com.example.parkingLot.utils;

import java.util.concurrent.ThreadLocalRandom;

public class RandomNumberGenerator {
    public static int generateRandomInteger() {
        int min = 10000000;
        int max = 99999999;

        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }

    public static long generateRandomLong() {
        long min = 1000000000000000L;
        long max = 9999999999999999L;
        return ThreadLocalRandom.current().nextLong(min, max);
    }
}
