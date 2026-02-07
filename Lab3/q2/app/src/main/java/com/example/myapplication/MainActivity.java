package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ListView sportsListView;
    String[] sports = {"Football", "Cricket", "Basketball", "Tennis", "Badminton", "Hockey"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect ListView from layout
        sportsListView = findViewById(R.id.sportsListView);

        // Create ArrayAdapter to display the sports
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, sports);

        sportsListView.setAdapter(adapter);

        // Handle item click
        sportsListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedSport = sports[position];
                Toast.makeText(MainActivity.this,
                        "You selected: " + selectedSport, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
