package com.example.myapplication;



import android.app.TabActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TabHost;

@SuppressWarnings("deprecation") // TabActivity is deprecated, but works for simple labs
public class MainActivity extends TabActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TabHost tabHost = getTabHost();

        // Top Stories Tab
        TabHost.TabSpec spec1 = tabHost.newTabSpec("Top Stories");
        spec1.setIndicator("Top Stories");
        spec1.setContent(new TabHost.TabContentFactory() {
            public android.view.View createTabContent(String tag) {
                android.widget.TextView tv = new android.widget.TextView(MainActivity.this);
                tv.setText("Top Stories Section");
                tv.setPadding(20, 20, 20, 20);
                tv.setTextSize(22);
                return tv;
            }
        });
        tabHost.addTab(spec1);

        // Sports Tab
        TabHost.TabSpec spec2 = tabHost.newTabSpec("Sports");
        spec2.setIndicator("Sports");
        spec2.setContent(new TabHost.TabContentFactory() {
            public android.view.View createTabContent(String tag) {
                android.widget.TextView tv = new android.widget.TextView(MainActivity.this);
                tv.setText("Sports Section");
                tv.setPadding(20, 20, 20, 20);
                tv.setTextSize(22);
                return tv;
            }
        });
        tabHost.addTab(spec2);

        // Entertainment Tab
        TabHost.TabSpec spec3 = tabHost.newTabSpec("Entertainment");
        spec3.setIndicator("Entertainment");
        spec3.setContent(new TabHost.TabContentFactory() {
            public android.view.View createTabContent(String tag) {
                android.widget.TextView tv = new android.widget.TextView(MainActivity.this);
                tv.setText("Entertainment Section");
                tv.setPadding(20, 20, 20, 20);
                tv.setTextSize(22);
                return tv;
            }
        });
        tabHost.addTab(spec3);
    }
}
