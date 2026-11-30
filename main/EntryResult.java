package main;

public class EntryResult {

    private final boolean success;
    private final String message;

    private final String spotId;
    private final UserType userType;

    public EntryResult(boolean success, String message, String spotId, UserType userType) {

        this.success = success;
        this.message = message;
        this.spotId = spotId;
        this.userType = userType;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getSpotId() {
        return spotId;
    }

    public UserType getUserType() {
        return userType;
    }
}
