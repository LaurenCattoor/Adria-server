package be.howest.adria.domain.enums;

public enum TrashType {
    HOUSEHOLD,
    RECYCLABLE,
    BULK,
    HAZARDOUS;

    public static TrashType fromString(String type) {
        return TrashType.valueOf(type.toUpperCase());
    }
}
