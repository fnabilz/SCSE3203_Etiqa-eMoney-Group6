package Group6.Etiqa_eMoney.Domain.Security;

import java.util.List;

public class MockSecurityLog {
    public static List<SecurityLog> getLogs() {
        return List.of(
            new SecurityLog("LOG-1001", "2026-12-01 08:45:12", "admin@etiqa-admin.com", "ADMIN",
                    SecurityEventType.LOGIN_SUCCESS, "SUCCESS", "Admin signed in"),

            new SecurityLog("LOG-1002", "2026-12-01 09:12:30", "fikri@etiqa-claims.com", "CLAIMS",
                    SecurityEventType.LOGIN_SUCCESS, "SUCCESS", "Claims officer signed in"),

            new SecurityLog("LOG-1003", "2026-12-01 10:05:44", "nurul@yahoo.com", "CUSTOMER",
                    SecurityEventType.ACCOUNT_CREATED, "SUCCESS", "New customer account registered"),

            new SecurityLog("LOG-1004", "2026-12-01 14:22:09", "nurul@yahoo.com", "CUSTOMER",
                    SecurityEventType.PROFILE_UPDATED, "SUCCESS", "Updated phone number"),

            new SecurityLog("LOG-1005", "2026-12-02 09:03:18", "ali@etiqa-finance.com", "FINANCE",
                    SecurityEventType.LOGIN_SUCCESS, "SUCCESS", "Finance officer signed in"),

            new SecurityLog("LOG-1006", "2026-12-02 11:40:51", "hafiz@gmail.com", "CUSTOMER",
                    SecurityEventType.LOGIN_FAILED, "WARNING", "Invalid password entered (attempt 1 of 3)"),

            new SecurityLog("LOG-1007", "2026-12-02 11:41:15", "hafiz@gmail.com", "CUSTOMER",
                    SecurityEventType.LOGIN_FAILED, "WARNING", "Invalid password entered (attempt 2 of 3)"),

            new SecurityLog("LOG-1008", "2026-12-02 11:42:03", "hafiz@gmail.com", "CUSTOMER",
                    SecurityEventType.ACCOUNT_LOCKED, "ALERT", "Account locked after 3 consecutive failed logins"),

            new SecurityLog("LOG-1009", "2026-12-02 15:10:27", "admin@etiqa-admin.com", "ADMIN",
                    SecurityEventType.ACCOUNT_ACTIVATED, "SUCCESS", "Unlocked account for hafiz@gmail.com"),

            new SecurityLog("LOG-1010", "2026-12-03 09:30:00", "fikri@etiqa-claims.com", "CLAIMS",
                    SecurityEventType.PASSWORD_CHANGED, "SUCCESS", "User changed account password"),

            new SecurityLog("LOG-1011", "2026-12-03 13:18:42", "admin@etiqa-admin.com", "ADMIN",
                    SecurityEventType.ROLE_CHANGED, "WARNING", "Updated role for aisyah@etiqa-claims.com to CLAIMS"),

            new SecurityLog("LOG-1012", "2026-12-03 17:05:19", "ali@etiqa-finance.com", "FINANCE",
                    SecurityEventType.SESSION_EXPIRED, "WARNING", "Session timed out after 30 minutes of inactivity"),

            new SecurityLog("LOG-1013", "2026-12-03 18:00:11", "fikri@etiqa-claims.com", "CLAIMS",
                    SecurityEventType.LOGOUT, "SUCCESS", "User signed out"),

            new SecurityLog("LOG-1014", "2026-12-04 22:10:15", "admin@etiqa-admin.com", "ADMIN",
                    SecurityEventType.LOGIN_SUCCESS, "SUCCESS", "Admin signed in"),

            new SecurityLog("LOG-1015", "2026-12-04 22:18:45", "siti@gmail.com", "CUSTOMER",
                    SecurityEventType.ACCOUNT_CREATED, "SUCCESS", "New customer account registered"),

            new SecurityLog("LOG-1016", "2026-12-04 22:25:11", "siti@gmail.com", "CUSTOMER",
                    SecurityEventType.ACCESS_DENIED, "ALERT", "Attempted to access /finance/finance-requests")
        );
    }
}
