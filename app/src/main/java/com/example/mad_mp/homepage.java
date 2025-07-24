package com.example.mad_mp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TableLayout;
import android.widget.TextView;

public class homepage extends AppCompatActivity {

    Button create_resume_btn,pfpbtn;
    TextView collapse,call,mail,home_prof_txt;
    TableLayout gallery_table;
    LinearLayout chronological,functional,combinational,resume,infographic;
    AutoCompleteTextView home_actv;
    RelativeLayout trending;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homepage);

        create_resume_btn = findViewById(R.id.create_resume_btn);
        pfpbtn = findViewById(R.id.pfpbtn);
        collapse = findViewById(R.id.collapse);
        gallery_table = findViewById(R.id.gallery_table);
        chronological = findViewById(R.id.chronological);
        functional = findViewById(R.id.functional);
        combinational = findViewById(R.id.combinational);
        infographic = findViewById(R.id.infographic);
        resume = findViewById(R.id.resume);
        call = findViewById(R.id.call);
        mail = findViewById(R.id.mail);
        home_prof_txt = findViewById(R.id.home_prof_txt);
        home_actv = findViewById(R.id.home_actv);
        trending = findViewById(R.id.trending);

        String it = getIntent().getStringExtra("user");
        home_prof_txt.setText("Hello 👋"+it);

        String[] search = {"Create Resume","View Most popular resume","View Profile","Log out"};
        ArrayAdapter <String> adp=new ArrayAdapter<>(this, android.R.layout.select_dialog_item,search);
        home_actv.setAdapter(adp);
        home_actv.setThreshold(1);
        home_actv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String selected = (String) adapterView.getItemAtPosition(i);
                if(selected == search[0]){
                    Intent intent = new Intent(homepage.this, temp_themes.class);
                    startActivity(intent);
                }
                if(selected == search[1]){
                    Intent intent = new Intent(homepage.this, chrono.class);
                    startActivity(intent);
                }
                if(selected == search[2]){
                    Intent intent = new Intent(homepage.this,profile.class);
                    intent.putExtra("uspas",it);
                    startActivity(intent);
                }
                if(selected == search[3]){
                    finishAffinity();
                    Intent intent = new Intent(homepage.this,MainActivity.class);
                    startActivity(intent);
                }
            }
        });

        trending.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(homepage.this, chrono.class);
                startActivity(intent);
            }
        });

        create_resume_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent3 = new Intent(homepage.this,temp_themes.class);
                intent3.putExtra("user",it);
                startActivity(intent3);
            }
        });

        pfpbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent4 = new Intent(homepage.this, profile.class);
                intent4.putExtra("uspas",it);
                startActivity(intent4);
            }
        });

        collapse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                gallery_table.setColumnCollapsed(2,false);
                collapse.setVisibility(View.GONE);
            }
        });

        chronological.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent5 = new Intent(homepage.this, chrono.class);
                startActivity(intent5);
            }
        });

        functional.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent5 = new Intent(homepage.this, functional.class);
                startActivity(intent5);
            }
        });

        combinational.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent6 = new Intent(homepage.this,combinational.class);
                startActivity(intent6);
            }
        });

        resume.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent7 = new Intent(homepage.this,resume.class);
                startActivity(intent7);
            }
        });

        infographic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent8 = new Intent(homepage.this, infographic.class);
                startActivity(intent8);
            }
        });

        call.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent callintent = new Intent(Intent.ACTION_DIAL,Uri.parse("tel:"+call.getText().toString()));
                    startActivity(callintent);
            }
        });

        mail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent mailintent = new Intent(Intent.ACTION_SENDTO);
                mailintent.setData(Uri.parse("mailto:"+mail.getText().toString()));
                    startActivity(mailintent);
            }
        });

    }
}