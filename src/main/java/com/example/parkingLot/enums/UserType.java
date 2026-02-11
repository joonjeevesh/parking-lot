package com.example.parkingLot.enums;

public enum UserType {
    ADMIN(Values.ADMIN),
    PARKING_ATTENDANT(Values.PARKING_ATTENDANT);

    private final String value;

    UserType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static class Values {
        public static final String ADMIN = "ADMIN";
        public static final String PARKING_ATTENDANT = "PARKING_ATTENDANT";
    }
}
