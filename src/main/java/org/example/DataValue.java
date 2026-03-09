package org.example;

public enum DataValue {
    BIT(1L),
    BYTE(8L),
    KILOBYTE(8L*1024),
    MEGABYTE(8L*1024*1024),
    TERABYTE(8L*1024*1024*1024),
    GIGABYTE(8L*1024*1024*1024*1024);

    private final long bits;

    DataValue(long bits) {
        this.bits = bits;
    }

    public long toBits (long value){
        return value * bits;
    }

    public long fromBits(long bits){
        return bits / this.bits;
    }
}
