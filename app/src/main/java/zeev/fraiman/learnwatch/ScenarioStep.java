package zeev.fraiman.learnwatch;

public class ScenarioStep {
    private final String description;
    private final int hour;
    private final int minute;

    public ScenarioStep(String description, int hour, int minute) {
        this.description = description;
        this.hour = hour;
        this.minute = minute;
    }

    public String getDescription() {
        return description;
    }

    public int getHour() {
        return hour;
    }

    public int getMinute() {
        return minute;
    }
}
