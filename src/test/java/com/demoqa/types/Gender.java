package com.demoqa.types;

public enum Gender {
    MALE("Male"),
    FEMALE("Female"),
    OTHER("Other");

    private final String displayName;

    Gender(String displayName) {
        this.displayName = displayName;
    }

    public String displayName() {
        return displayName;
    }

    public static Gender fromDisplayName(String value) {
        for (Gender gender : values()) {
            if (gender.displayName.equalsIgnoreCase(value)) {
                return gender;
            }
        }
        throw new IllegalArgumentException("Unsupported gender: " + value);
    }
}
