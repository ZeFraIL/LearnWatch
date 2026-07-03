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

public class ClockFragment extends Fragment {

    private int targetHour;
    private int targetMinute;
    private ClockView clockView;
    private TextView timeToSetTextView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_clock, container, false);

        clockView = view.findViewById(R.id.clock_view);
        timeToSetTextView = view.findViewById(R.id.time_to_set);
        Button checkButton = view.findViewById(R.id.check_button);

        generateNewTime();

        checkButton.setOnClickListener(v -> {
            if (clockView.isTimeCorrect(targetHour, targetMinute)) {
                Toast.makeText(getContext(), "Correct!", Toast.LENGTH_SHORT).show();
                generateNewTime();
            } else {
                Toast.makeText(getContext(), "Try again", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }

    private void generateNewTime() {
        Random random = new Random();
        targetHour = random.nextInt(12);
        targetMinute = random.nextInt(60);

        timeToSetTextView.setText(String.format("%02d:%02d", targetHour, targetMinute));
        // Set the clock to 11:05 initially
        clockView.setTime(11, 5);
    }
}
