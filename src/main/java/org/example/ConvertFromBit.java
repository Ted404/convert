package org.example;

public class ConvertFromBit {

    public static long convertBitToByte (long bitValue){
        return bitValue/8;
    }

    public static long convertByteToKilobyte (long byteValue){
        return byteValue/1024;
    }

    public static long convertKilobyteToMegabyte (long kilobyteValue){
        return kilobyteValue/1024;
    }
    public static long convertMegabyteToGigabyte (long megabyteValue){
        return megabyteValue/1024;
    }

    public static long convertGigabyteToTerabyte (long gigabyteValue){
        return gigabyteValue/1024;
    }

}
