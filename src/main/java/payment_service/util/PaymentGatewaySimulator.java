package main.java.util;


import java.util.Random;

public class PaymentGatewaySimulator {

    public static boolean process() {
        Random random = new Random();
        return random.nextInt(10) > 1; // 90% success
    }
}
