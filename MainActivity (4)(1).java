package com.example.checkboxexample;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tv;
    CheckBox cb;
    ToggleButton tb;
    Switch sw;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tv = findViewById(R.id.textView);
        cb = findViewById(R.id.checkBox);
        tb = findViewById(R.id.togglButton);
        sw = findViewById(R.id.switchBtn);

        // All of these widgets are combined with Compound Button Instance
        // All of these widgets are using boolean value to get data of UI
        // All of them can be managed by ClickListener also
        // One example is of CheckBox, shown below

        // cb.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
        //     @Override
        //     public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        //         if (isChecked) {
        //             tv.setTextSize(30);
        //         } else {
        //             tv.setTextSize(20);
        //         }
        //     }
        // });

        cb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Here we use the isChecked() method of CheckBox directly
                if (cb.isChecked()) {
                    tv.setTextSize(30);
                } else {
                    tv.setTextSize(20);
                }
            }
        });

        tb.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    tv.setTextSize(30);
                } else {
                    tv.setTextSize(20);
                }
            }
        });

        sw.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    tv.setTextSize(30);
                } else {
                    tv.setTextSize(20);
                }
            }
        });
    }
}

