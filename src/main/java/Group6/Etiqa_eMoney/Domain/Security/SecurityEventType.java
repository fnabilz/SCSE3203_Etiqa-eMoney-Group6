package Group6.Etiqa_eMoney.Domain.Security;

public enum SecurityEventType {
    LOGIN_SUCCESS("Login Success"),
    LOGIN_FAILED("Login Failed"),
    LOGOUT("Logout"),
    SESSION_EXPIRED("Session Expired"),
    ACCOUNT_CREATED("Account Created"),
    PROFILE_UPDATED("Profile Updated"),
    PASSWORD_CHANGED("Password Changed"),
    ROLE_CHANGED("Role Changed"),
    ACCOUNT_LOCKED("Account Locked"),
    ACCOUNT_ACTIVATED("Account Activated"),
    ACCESS_DENIED("Access Denied");

    private final String displayName;

    SecurityEventType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
