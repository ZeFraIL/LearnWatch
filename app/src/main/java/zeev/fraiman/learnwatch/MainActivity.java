package zeev.fraiman.learnwatch;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.button_clock_fragment).setOnClickListener(v -> loadFragment(new ClockFragment()));
        findViewById(R.id.button_time_calculation_fragment).setOnClickListener(v -> loadFragment(new TimeCalculationFragment()));
        findViewById(R.id.button_scenario_fragment).setOnClickListener(v -> loadFragment(new ScenarioFragment()));
        findViewById(R.id.button_time_of_day_fragment).setOnClickListener(v -> loadFragment(new TimeOfDayFragment()));

        if (savedInstanceState == null) {
            loadFragment(new ClockFragment());
        }
    }

    private void loadFragment(Fragment fragment) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.fragment_container, fragment);
        ft.commit();
    }
}
