package zeev.fraiman.learnwatch;

import java.util.List;

public class Scenario {
    private final String title;
    private final List<ScenarioStep> steps;

    public Scenario(String title, List<ScenarioStep> steps) {
        this.title = title;
        this.steps = steps;
    }

    public String getTitle() {
        return title;
    }

    public List<ScenarioStep> getSteps() {
        return steps;
    }
}
