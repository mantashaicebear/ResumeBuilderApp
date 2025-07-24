package com.example.mad_mp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

public class sign_up extends AppCompatActivity {

    DatabaseHelper mydb;
    EditText susername,semail,smobile,spassword;
    Button register_btn;
    String emailAddress;
    RadioGroup gendergrp;
    RadioButton rd;
    CheckBox scb;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        register_btn = findViewById(R.id.register_btn);
        susername = findViewById(R.id.susername);
        semail = findViewById(R.id.semail);
        smobile = findViewById(R.id.smobile);
        spassword = findViewById(R.id.spassword);
        mydb = new DatabaseHelper(this);
        gendergrp = findViewById(R.id.gendergrp);
        scb = findViewById(R.id.scb);

        scb.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(b){
                    spassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                } else{
                    spassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
            }
        });

        register_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (susername.getText().toString().isEmpty() || semail.getText().toString().isEmpty() || smobile.getText().toString().isEmpty() || spassword.getText().toString().isEmpty()) {
                    Toast.makeText(sign_up.this, "PLz fill all the values", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (smobile.getText().toString().length() != 10) {
                    Toast.makeText(sign_up.this, "Enter valid phone number", Toast.LENGTH_SHORT).show();
                    return;
                }
                int selectedid = gendergrp.getCheckedRadioButtonId();
                rd = findViewById(selectedid);

                    Boolean chk = mydb.checkuser(susername.getText().toString());
                    if (!chk) {
                        Boolean insert = mydb.insertData(susername.getText().toString(), semail.getText().toString(), smobile.getText().toString(), spassword.getText().toString(),rd.getText().toString(),0);
                        if (insert) {
                            Toast.makeText(sign_up.this, "Ready to sign in", Toast.LENGTH_SHORT).show();
                            Intent intent6 = new Intent(sign_up.this, MainActivity.class);
                            startActivity(intent6);
                        } else {
                            Toast.makeText(sign_up.this, "Registration failed", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(sign_up.this, "Username not available", Toast.LENGTH_SHORT).show();
                    }
                }
        });
    }
}