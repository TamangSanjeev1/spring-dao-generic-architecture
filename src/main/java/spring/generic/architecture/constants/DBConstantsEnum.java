package spring.generic.architecture.constants;

/**
 * Developer: Sanjeev Tamang
 * All the Database related constants such as delete flags are set in this ENUM
 */
public enum DBConstantsEnum {

    ACTIVE("A", "Active Record"),
    DELETED("X", "Deleted Record");

    private final String status;
    private final String description;

    DBConstantsEnum(String status, String description) {
        this.status = status;
        this.description = description;
    }

    public String getStatus() {
        return this.status;
    }

    public String getDescription() {
        return this.description;
    }

    public static DBConstantsEnum getByStatus(String status) {
        for (DBConstantsEnum e : values()) {
            if (e.status.equals(status)) {
                return e;
            }
        }
        throw new IllegalArgumentException("No enum constant with code " + status);
    }
}
