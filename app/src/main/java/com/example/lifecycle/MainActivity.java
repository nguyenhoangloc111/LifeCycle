package com.example.lifecycle;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

public class MainActivity extends AppCompatActivity implements InputFragment.OnInputListener, DisplayFragment.OnDisplayFragmentInteractionListener {

    private DisplayFragment displayFragment;
    private InputFragment inputFragment;
    private EditText editTextFromActivity;
    private Button buttonSendToFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Log.d("MainActivity", "onCreate");
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editTextFromActivity = findViewById(R.id.editTextFromActivity);
        buttonSendToFragment = findViewById(R.id.buttonSendToFragment);

        // Only add the initial fragment if there's no saved instance state
        if (savedInstanceState == null) {
            inputFragment = new InputFragment();
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragmentContainer, inputFragment)
                    .commit();
        } else {
            // Re-acquire the fragment instance after a configuration change
            inputFragment = (InputFragment) getSupportFragmentManager().findFragmentById(R.id.fragmentContainer);
        }

        buttonSendToFragment.setOnClickListener(v -> {
            String data = editTextFromActivity.getText().toString();
            // Ensure inputFragment is available and visible
            Fragment currentFragment = getSupportFragmentManager().findFragmentById(R.id.fragmentContainer);
            if (currentFragment instanceof InputFragment) {
                ((InputFragment) currentFragment).updateEditText("Data from Activity: " + data);
            }
        });
    }

    @Override
    public void sendInput(String input) {
        displayFragment = new DisplayFragment();
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, displayFragment)
                .addToBackStack(null)
                .commit();

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (displayFragment != null && displayFragment.isAdded()) {
                displayFragment.updateText("Data from Fragment: " + input);
            }
        }, 100);
    }

    @Override
    public void onSendDataBack(String data) {
        // Pop the back stack to return to InputFragment
        getSupportFragmentManager().popBackStack();

        // We need to wait for the fragment transaction to complete.
        // We post the action to the main thread's message queue to be executed after the transaction.
        new Handler(Looper.getMainLooper()).post(() -> {
            // After popping, find the fragment again to ensure we have the correct instance
            Fragment fragment = getSupportFragmentManager().findFragmentById(R.id.fragmentContainer);
            if (fragment instanceof InputFragment) {
                ((InputFragment) fragment).updateEditText(data);
            }
        });
    }


    @Override
    protected void onStart() {
        super.onStart();
        Log.d("MainActivity", "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("MainActivity", "onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("MainActivity", "onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("MainActivity", "onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("MainActivity", "onDestroy");
    }
}