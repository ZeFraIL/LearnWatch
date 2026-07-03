package zeev.fraiman.learnwatch;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.Random;

public class TimeOfDayFragment extends Fragment {

    private enum TimeOfDay {
        MORNING, DAY, EVENING, NIGHT
    }

    private ClockView clockView;
    private TextView timeOfDayTextView;
    private TimeOfDay correctTimeOfDay;
    private int problemHour, problemMinute;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_time_of_day, container, false);

        clockView = view.findViewById(R.id.clock_view);
        timeOfDayTextView = view.findViewById(R.id.time_of_day_text_view);
        view.findViewById(R.id.hint_button).setOnClickListener(v -> showHint());

        View.OnClickListener timeOfDayClickListener = v -> {
            TimeOfDay selectedTimeOfDay = null;
            int id = v.getId();
            if (id == R.id.morning_button) {
                selectedTimeOfDay = TimeOfDay.MORNING;
            } else if (id == R.id.day_button) {
                selectedTimeOfDay = TimeOfDay.DAY;
            } else if (id == R.id.evening_button) {
                selectedTimeOfDay = TimeOfDay.EVENING;
            } else if (id == R.id.night_button) {
                selectedTimeOfDay = TimeOfDay.NIGHT;
            }
            checkAnswer(selectedTimeOfDay);
        };

        view.findViewById(R.id.morning_button).setOnClickListener(timeOfDayClickListener);
        view.findViewById(R.id.day_button).setOnClickListener(timeOfDayClickListener);
        view.findViewById(R.id.evening_button).setOnClickListener(timeOfDayClickListener);
        view.findViewById(R.id.night_button).setOnClickListener(timeOfDayClickListener);

        generateNewProblem();
        return view;
    }

    private void generateNewProblem() {
        Random random = new Random();
        problemHour = random.nextInt(24);
        problemMinute = random.nextInt(60);

        correctTimeOfDay = getTimeOfDay(problemHour);

        timeOfDayTextView.setText(String.format("It is %02d:%02d. What time of day is it?", problemHour, problemMinute));

        int displayHour = problemHour % 12;
        if (displayHour == 0) {
            displayHour = 12; // For 00:xx and 12:xx, clock shows 12
        }
        clockView.setTime(displayHour, problemMinute);
    }

    private TimeOfDay getTimeOfDay(int hour) {
        if (hour >= 6 && hour < 12) return TimeOfDay.MORNING;
        if (hour >= 12 && hour < 18) return TimeOfDay.DAY;
        if (hour >= 18 && hour < 22) return TimeOfDay.EVENING;
        return TimeOfDay.NIGHT; // 22:00 - 05:59
    }

    private void showHint() {
        new AlertDialog.Builder(getContext())
                .setTitle("Hint")
                .setMessage("Morning: 6:00 AM - 11:59 AM\nDay: 12:00 PM - 5:59 PM\nEvening: 6:00 PM - 9:59 PM\nNight: 10:00 PM - 5:59 AM")
                .setPositiveButton("OK", null)
                .show();
    }

    private void checkAnswer(TimeOfDay selectedTimeOfDay) {
        if (selectedTimeOfDay == null) return;

        if (selectedTimeOfDay == correctTimeOfDay) {
            Toast.makeText(getContext(), "Correct!", Toast.LENGTH_SHORT).show();
            generateNewProblem();
        } else {
            Toast.makeText(getContext(), "Try again. That's not the right time of day.", Toast.LENGTH_LONG).show();
        }
    }
}
