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

import java.util.Random;

public class TimeCalculationFragment extends Fragment {

    private ClockView clockView;
    private TextView instructionTextView;
    private int targetHour;
    private int targetMinute;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_time_calculation, container, false);

        clockView = view.findViewById(R.id.clock_view);
        instructionTextView = view.findViewById(R.id.instruction_text_view);
        Button checkButton = view.findViewById(R.id.check_button);

        generateNewProblem();

        checkButton.setOnClickListener(v -> {
            if (clockView.isTimeCorrect(targetHour, targetMinute)) {
                Toast.makeText(getContext(), "Correct!", Toast.LENGTH_SHORT).show();
                generateNewProblem();
            } else {
                Toast.makeText(getContext(), "Try again", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }

    private void generateNewProblem() {
        Random random = new Random();

        int startHour = random.nextInt(12);
        int startMinute = random.nextInt(60);
        int minutesToAdd = random.nextInt(120) + 1; // Add 1 to 120 minutes

        int totalStartMinutes = startHour * 60 + startMinute;
        int totalEndMinutes = totalStartMinutes + minutesToAdd;

        targetHour = (totalEndMinutes / 60) % 12;
        targetMinute = totalEndMinutes % 60;

        String instruction = String.format("Set the time for %d minutes after %02d:%02d", minutesToAdd, startHour, startMinute);
        instructionTextView.setText(instruction);

        // Set the clock to 11:05 initially
        clockView.setTime(11, 5);
    }
}
