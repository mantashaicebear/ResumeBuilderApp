package com.example.mad_mp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    public String curuser;
    Button btn1;
    TextView signintxt;
    DatabaseHelper ldb;
    EditText lusername, lpassword;
    CheckBox lcb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn1 = findViewById(R.id.btn1);
        signintxt = findViewById(R.id.signintxt);
        lusername = findViewById(R.id.lusername);
        lpassword = findViewById(R.id.lpassword);
        ldb = new DatabaseHelper(this);
        lcb = findViewById(R.id.lcb);

        lcb.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(b){
                    lpassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                } else{
                    lpassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
            }
        });


        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(lusername.getText().toString().isEmpty()||lpassword.getText().toString().isEmpty()){
                    Toast.makeText(MainActivity.this, "Please fill all the values", Toast.LENGTH_SHORT).show();
                } else{
                    Boolean chk1 = ldb.checkusernamepassword(lusername.getText().toString(),lpassword.getText().toString());
                    {
                        if (chk1) {
                            curuser = lusername.getText().toString();
                            Toast.makeText(MainActivity.this, "Welcome", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(MainActivity.this, homepage.class);
                            intent.putExtra("user",curuser);
                            startActivity(intent);
                        } else {
                            Toast.makeText(MainActivity.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            }
        });

        signintxt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent1 = new Intent(MainActivity.this,sign_up.class);
                startActivity(intent1);
            }
        });
    }
}