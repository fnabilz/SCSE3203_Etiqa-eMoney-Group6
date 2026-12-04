package Group6.Etiqa_eMoney.Domain.Security;

public class SecurityLog {
    private String logId;
    private String timestamp;
    private String actorEmail;
    private String role;
    private SecurityEventType eventType;
    private String status;      // e.g., "SUCCESS", "WARNING", "ALERT"
    private String description;

    public SecurityLog(String logId, String timestamp, String actorEmail, String role,
                       SecurityEventType eventType, String status, String description) {
        this.logId = logId;
        this.timestamp = timestamp;
        this.actorEmail = actorEmail;
        this.role = role;
        this.eventType = eventType;
        this.status = status;
        this.description = description;
    }

    // Getters (needed by Thymeleaf to read fields)
    public String getLogId() { return logId; }
    public String getTimestamp() { return timestamp; }
    public String getActorEmail() { return actorEmail; }
    public String getRole() { return role; }
    public SecurityEventType getEventType() { return eventType; }
    public String getStatus() { return status; }
    public String getDescription() { return description; }
}
