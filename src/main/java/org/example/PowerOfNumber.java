package org.example;

import java.math.BigInteger;

public class PowerOfNumber {

    public static BigInteger powerOfGivenNumber (long number, long powerOfNumber){
        long result = number;

        for (int i = 1; i < powerOfNumber; i++) {

            result *= number;
        }

        return BigInteger.valueOf(result);
    }
}
