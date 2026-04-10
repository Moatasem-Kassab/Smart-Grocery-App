package com.example.myapplication.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.MainActivity;
import com.example.myapplication.R;
import com.google.android.material.appbar.MaterialToolbar;

public class SettingsPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_settings_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        MaterialToolbar toolbar = findViewById(R.id.settingsToolBar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Settings");
        toolbar.setTitleTextColor(getResources().getColor(android.R.color.white));
    }
    public void editThreshold(View v){
        int t = Integer.parseInt(((EditText)findViewById(R.id.editThresholdInput)).getText().toString());
        if(t >= 0){
            MainActivity.threshold = t;
            Toast.makeText( this, "Succesfully Edited Threshold to " +  t , Toast.LENGTH_LONG).show();
        }
        else {
            Toast.makeText( this, "Please Enter a valid threshold" , Toast.LENGTH_LONG).show();
        }
    }
}