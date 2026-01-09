package com.pragma.powerup.domain.genericUtil;

import java.security.SecureRandom;

public class PinGenerator {
    private static final SecureRandom RANDOM = new SecureRandom();

    public static String generatePin() {
        int pin = 100000 + RANDOM.nextInt(900000);
        return String.valueOf(pin);
    }
}
