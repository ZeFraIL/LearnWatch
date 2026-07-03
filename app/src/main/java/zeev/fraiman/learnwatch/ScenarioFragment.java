package zeev.fraiman.learnwatch;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ScenarioFragment extends Fragment {

    private ClockView clockView;
    private TextView scenarioStepTextView;
    private TextView scenarioTitleTextView;
    private Button checkButton;

    private List<Scenario> scenarios;
    private Scenario currentScenario;
    private int currentStepIndex;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_scenario, container, false);

        clockView = view.findViewById(R.id.clock_view);
        scenarioStepTextView = view.findViewById(R.id.scenario_step_text_view);
        scenarioTitleTextView = view.findViewById(R.id.scenario_title_text_view);
        checkButton = view.findViewById(R.id.check_button);

        loadScenarios();
        startNewScenario();

        checkButton.setOnClickListener(v -> checkStep());

        return view;
    }

    private void loadScenarios() {
        scenarios = new ArrayList<>();
        scenarios.add(new Scenario("Morning Routine", Arrays.asList(
                new ScenarioStep("I wake up at 7:00 AM", 7, 0),
                new ScenarioStep("I have breakfast 30 minutes later", 7, 30),
                new ScenarioStep("I go to school 1 hour after breakfast", 8, 30)
        )));
        scenarios.add(new Scenario("Movie Night", Arrays.asList(
                new ScenarioStep("Dinner is at 6:30 PM", 18, 30),
                new ScenarioStep("The movie starts 1 hour after dinner", 19, 30),
                new ScenarioStep("Bedtime is 2 hours after the movie starts", 21, 30)
        )));
    }

    private void startNewScenario() {
        currentScenario = scenarios.get((int) (Math.random() * scenarios.size()));
        currentStepIndex = 0;
        clockView.setTime(11, 5); // Reset clock only when a new scenario starts
        displayCurrentStep();
    }

    private void displayCurrentStep() {
        ScenarioStep currentStep = currentScenario.getSteps().get(currentStepIndex);
        scenarioTitleTextView.setText(currentScenario.getTitle());
        scenarioStepTextView.setText(String.format("%d. %s", currentStepIndex + 1, currentStep.getDescription()));
        // The clock is NOT reset here anymore
    }

    private void checkStep() {
        ScenarioStep currentStep = currentScenario.getSteps().get(currentStepIndex);
        if (clockView.isTimeCorrect(currentStep.getHour() % 12, currentStep.getMinute())) {
            Toast.makeText(getContext(), "Correct!", Toast.LENGTH_SHORT).show();
            currentStepIndex++;
            if (currentStepIndex < currentScenario.getSteps().size()) {
                displayCurrentStep();
            } else {
                Toast.makeText(getContext(), "Scenario complete!", Toast.LENGTH_LONG).show();
                startNewScenario();
            }
        } else {
            Toast.makeText(getContext(), "Try again", Toast.LENGTH_SHORT).show();
        }
    }
}
