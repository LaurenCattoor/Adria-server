package be.howest.adria.domain;

public enum TrashType {
    HOUSEHOLD,
    RECYCLABLE,
    BULK,
    HAZARDOUS;

    public static TrashType fromString(String type) {
        return TrashType.valueOf(type.toUpperCase());
    }
}
