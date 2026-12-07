package utils;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public final class DataFactory {

    private static final String[] FIRST_NAMES = {"Omar", "Nour", "Salma", "Youssef", "Mariam", "Karim"};
    private static final String[] LAST_NAMES = {"Hassan", "Adel", "Fathy", "Samir", "Mansour", "Ezzat"};
    private static final String[] CITIES = {"Cairo", "Giza", "Alexandria", "Mansoura", "Tanta"};

    private DataFactory() {
    }

    private static String pick(String[] values) {
        return values[ThreadLocalRandom.current().nextInt(values.length)];
    }

    public static UserData newUser() {
        String id = UUID.randomUUID().toString().substring(0, 8);
        return new UserData(
                "hassan" + id,
                "hassan" + id + "@example.com",
                "Pw@" + id,
                pick(FIRST_NAMES),
                pick(LAST_NAMES),
                "AMIT " + id,
                id + " 4th Street",
                "Floor " + ThreadLocalRandom.current().nextInt(1, 9),
                "Canada",
                "Ontario",
                pick(CITIES),
                String.valueOf(ThreadLocalRandom.current().nextInt(10000, 99999)),
                "01" + ThreadLocalRandom.current().nextInt(100000000, 999999999));
    }

    public static String randomEmail() {
        return "nobody_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
    }
}
