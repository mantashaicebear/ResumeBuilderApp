package com.example.mad_mp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

public class chrono extends AppCompatActivity {

    Button ch1btn,ch2btn;
    LinearLayout ch1,ch2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chrono);

        ch1btn = findViewById(R.id.ch1btn);
        ch2btn = findViewById(R.id.ch2btn);
        ch1 = findViewById(R.id.ch1);
        ch2 = findViewById(R.id.ch2);

        ch1btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ch2.setVisibility(View.GONE);
                ch1.setVisibility(View.VISIBLE);
            }
        });

        ch2btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ch1.setVisibility(View.GONE);
                ch2.setVisibility(View.VISIBLE);
            }
        });
    }
}