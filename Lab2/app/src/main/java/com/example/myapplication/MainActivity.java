package com.example.myapplication;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    private static final String TAG="LifeCycleDemo";
            TextView lifecycleText;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        lifecycleText=findViewById(R.id.lifecycleText);
        Log.d(TAG,"onCreate() called");
        lifecycleText.append("\n onCreate()");
    }
    @Override
    public void onStart(){
        super.onStart();
        Log.d(TAG, "onStart() called");
        lifecycleText.append("\n onStart()");

    }
    @Override
    protected void onResume() {
        super.onResume();

        // Called when the activity is ready for user interaction
        Log.d(TAG, "onResume() called");

        // Show this lifecycle event on the screen
        lifecycleText.append("\nonResume()");
    }

    @Override
    protected void onPause() {
        super.onPause();

        // Called when the activity is partially hidden
        Log.d(TAG, "onPause() called");
    }

    @Override
    protected void onStop() {
        super.onStop();

        // Called when the activity is no longer visible
        Log.d(TAG, "onStop() called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        // Called before the activity is destroyed
        Log.d(TAG, "onDestroy() called");
    }

}