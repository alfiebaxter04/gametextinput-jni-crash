package com.example.game_text_input_cache_crash;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    static {
        System.loadLibrary("native-lib");
    }

    private boolean isGtiInitialized = false;

    private native void initGameTextInput();
    private native void triggerCrashFromBackgroundThread();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button initButton = findViewById(R.id.initButton);
        initButton.setOnClickListener(v -> {
            initGameTextInput();
            isGtiInitialized = true;
            Toast.makeText(MainActivity.this, "GameTextInput Initialized", Toast.LENGTH_SHORT).show();
        });

        Button triggerButton = findViewById(R.id.triggerBugButton);
        triggerButton.setOnClickListener(v -> {
            if (!isGtiInitialized) {
                Toast.makeText(MainActivity.this, "Initialize GTI first!", Toast.LENGTH_SHORT).show();
                return;
            }
            Toast.makeText(MainActivity.this, "Calling from new thread... app will crash.", Toast.LENGTH_LONG).show();
            new Handler(Looper.getMainLooper()).postDelayed(this::triggerCrashFromBackgroundThread, 1000);
        });
    }
}
