package com.example.mad_mp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class temp_themes extends AppCompatActivity {

    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_temp_themes);

        String[] str = {"Chronological resume", "Functional resume", "Combination resume", "Resume profile", "Infographic resume"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.list_item, R.id.textView, str);
        listView = findViewById(R.id.listView);
        listView.setAdapter(adapter);

        String user = getIntent().getStringExtra("user");

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent intent = new Intent(temp_themes.this,Input_collection.class);
                intent.putExtra("type",str[i]);
                intent.putExtra("user",user);
                startActivity(intent);
            }
        });
    }
}