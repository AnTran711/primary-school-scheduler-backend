package com.antran.primary_school_scheduler.enums;

public enum Period {
    FIRST(1), SECOND(2), THIRD(3), FOURTH(4), FIFTH(5);

    private final int value;

    Period(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
