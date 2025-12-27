public class WorkoutSession {
    private int sessionId;
    private String memberName;
    private String trainerName;
    private int duration;

    public WorkoutSession(int sessionId, String memberName, String trainerName, int duration) {
        this.sessionId = sessionId;
        this.memberName = memberName;
        this.trainerName = trainerName;
        this.duration = duration;
    }

    public WorkoutSession() {
        this.sessionId = 0;
        this.memberName = "Unknown";
        this.trainerName = "Unknown";
        this.duration = 30;
    }

    public int getSessionId() { return sessionId; }
    public String getMemberName() { return memberName; }
    public String getTrainerName() { return trainerName; }
    public int getDuration() { return duration; }

    public void setSessionId(int sessionId) { this.sessionId = sessionId; }
    public void setMemberName(String memberName) { this.memberName = memberName; }
    public void setTrainerName(String trainerName) { this.trainerName = trainerName; }
    public void setDuration(int duration) { this.duration = duration; }

    public void extendSession(int extraMinutes) { this.duration += extraMinutes; }

    public void complete() { System.out.println("Session " + sessionId + " completed!"); }

    @Override
    public String toString() {
        return "WorkoutSession{id=" + sessionId + ", member='" + memberName +
                "', trainer='" + trainerName + "', duration=" + duration + " mins}";
    }
}
