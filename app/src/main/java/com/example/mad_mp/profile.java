package com.example.mad_mp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.database.Cursor;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.appbar.AppBarLayout;

public class profile extends AppCompatActivity {
    AppBarLayout abl;
    ListView downloads;
    ArrayAdapter<String> adp;
    Toolbar toolbar;
    DatabaseHelper pdb;
    TextView user_name, user_email, pgender, pmobile, dwn;
    String uspas;
    Button sign_out_btn, log_out_btn,b;
    ImageView profile_pic;
    Integer counter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        user_name = findViewById(R.id.user_name);
        user_email = findViewById(R.id.user_email);
        pmobile = findViewById(R.id.pmobile);
        pgender = findViewById(R.id.pgender);
        sign_out_btn = findViewById(R.id.sign_out_btn);
        log_out_btn = findViewById(R.id.log_out_btn);
        profile_pic = findViewById(R.id.profile_pic);
        counter = 0;
        dwn = findViewById(R.id.dwn);

        uspas = getIntent().getStringExtra("uspas");
        user_name.setText(uspas);
        DatabaseHelper pdb = new DatabaseHelper(this);
        String p = pdb.ViewData(uspas);
        String[] ps = p.split("\n");
        user_email.setText(ps[1]);
        pmobile.setText(ps[2]);
        pgender.setText(ps[3]);
        dwn.setText(ps[4]);

        if(ps[3].length() == 4){
            profile_pic.setImageResource(R.drawable.manicon);
        } else if(ps[3].length() == 6){
            profile_pic.setImageResource(R.drawable.womanicon);
        }

        sign_out_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                pdb.DeleteData(uspas);
                finishAffinity();
                Intent intent = new Intent(profile.this,MainActivity.class);
                startActivity(intent);
            }
        });

        log_out_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finishAffinity();
                Intent intent = new Intent(profile.this,MainActivity.class);
                startActivity(intent);
            }
        });

        abl =(AppBarLayout)findViewById(R.id.appbar);
        abl.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() {
            int scrollRange=-1;
            @Override
            public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset)
            {
                if (scrollRange == -1)
                {
                    scrollRange = appBarLayout.getTotalScrollRange();
                }
                TextView profile_head=(TextView)findViewById(R.id.profile_head);
                if(scrollRange +verticalOffset==0)
                {
                    profile_head.setTextColor(Color.WHITE);
                }
                else
                {
                    profile_head.setTextColor(getResources().getColor(R.color.colorPrimary));
                }
            }
        });
        toolbar=findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setVisibility(View.VISIBLE);
        if(getSupportActionBar()!=null)
        {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        new MenuInflater(this).inflate(R.menu.profile_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemid=item.getItemId();
        if(itemid==android.R.id.home)
            super.onBackPressed();
        return super.onOptionsItemSelected(item);
    }


}