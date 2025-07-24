package com.example.mad_mp;

import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;

public class Input_collection extends AppCompatActivity {

    DatePickerDialog date;
    String fj_sd,fj_ed,oj_sd,oj_ed,rj_sd,rj_ed;
    Intent selected_resume,intent;
    String type;

    String[] job_dates;
    Button f_sd,f_ed,o_sd,o_ed,r_sd,r_ed;
    TextView tv_sd1,tv_ed1,tv_sd2,tv_ed2,tv_sd3,tv_ed3;
    EditText name_value,phno_value,email_value,location_value,Pro_Summary_value,goals_value,year_exp_value,first_job_cmpny_name,other_job_cmpny_name,recent_job_cmpny_name,skills_value1,skills_value2,edu_type_value,certi_value,arv_value1,arv_value2;
    String[] resume_data;
    private static final int CAMERA_PERMISSION_REQUEST_CODE = 100;
    final static int REQUEST_CODE = 1213;
    Bitmap img;
    Toolbar toolbar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_collection);
        selected_resume=getIntent();
        type=selected_resume.getStringExtra("type");
        toolbar=findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setVisibility(View.VISIBLE);
        if(getSupportActionBar()!=null)
        {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        requestPermission();
        job_dates=new String[6];
        Arrays.fill(job_dates, "DD-MM-YY");
        dates_fields();
        f_sd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                open_date_picker("first_sd");
            }
        });
        f_ed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                open_date_picker("first_ed");
            }
        });
        o_sd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                open_date_picker("other_sd");
            }
        });
        o_ed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                open_date_picker("other_ed");
            }
        });
        r_sd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                open_date_picker("recent_sd");
            }
        });
        r_ed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                open_date_picker("recent_ed");
            }
        });

    }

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

    public void validate(View v)
    {
        Boolean valid=empty_chk();
        if(valid) {
            switch (type)
            {
                case "Chronological resume":
                    intent = new Intent(Input_collection.this,Chronological_resume.class);
                    break;
                case "Functional resume":
                    intent = new Intent(Input_collection.this,Functional_resume.class);
                    break;
                case "Combination resume":
                    intent = new Intent(Input_collection.this,Combinational_resume.class);
                    break;
                case "Resume profile":
                    intent = new Intent(Input_collection.this,Profile_resume.class);
                    break;
                case "Infographic resume":
                    intent = new Intent(Input_collection.this,infographic_resume.class);
                    break;
            }
            if (img != null) {
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                img.compress(Bitmap.CompressFormat.PNG, 100, stream);
                byte[] byteArray = stream.toByteArray();
                intent.putExtra("image", byteArray);
            }
            String user = getIntent().getStringExtra("user");
            intent.putExtra("resume_data", resume_data);
            intent.putExtra("job_dates", job_dates);
            intent.putExtra("user",user);
            startActivity(intent);
        }
        else
        {
            LayoutInflater inflater = getLayoutInflater();
            View layout = inflater.inflate(R.layout.resume_custome_toast,
                    findViewById(R.id.toast_layout_root));
            TextView toastTextView =  layout.findViewById(R.id.toastTextView);
            toastTextView.setText("Please fill out all required fields.");
            Toast toast = new Toast(getApplicationContext());
            toast.setDuration(Toast.LENGTH_LONG);
            toast.setView(layout);
            toast.show();
        }
    }
    public void open_date_picker(String which_date)
    {
        date=new DatePickerDialog(Input_collection.this);
        date.setOnDateSetListener(new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker datePicker, int i, int i1, int i2) {
                switch (which_date)
                {
                    case "first_sd":
                        fj_sd= i2+ "/" +i1+ "/" +i;
                        job_dates[0]=fj_sd;
                        tv_sd1.setText(job_dates[0]);
                        break;
                    case "first_ed":
                        fj_ed=i2+ "/" +i1+ "/" +i;
                        job_dates[1]=fj_ed;
                        tv_ed1.setText(job_dates[1]);
                        break;
                    case "other_sd":
                        oj_sd=i2+ "/" +i1+ "/" +i;
                        job_dates[2]=oj_sd;
                        tv_sd2.setText(job_dates[2]);
                        break;
                    case "other_ed":
                        oj_ed=i2+ "/" +i1+ "/" +i;
                        job_dates[3]=oj_ed;
                        tv_ed2.setText(job_dates[3]);
                        break;
                    case "recent_sd":
                        rj_sd=i2+ "/" +i1+ "/" +i;
                        job_dates[4]=rj_sd;
                        tv_sd3.setText(job_dates[4]);
                        break;
                    case "recent_ed":
                        rj_ed=i2+ "/" +i1+ "/" +i;
                        job_dates[5]=rj_ed;
                        tv_ed3.setText(job_dates[5]);
                        break;
                    default:
                        break;
                }
            }
        });
        date.show();
    }
    public void dates_fields()
    {
        f_sd=findViewById(R.id.start_date_btn);
        f_ed=findViewById(R.id.end_date_btn);
        o_sd=findViewById(R.id.start_date_btn1);
        o_ed=findViewById(R.id.end_date_btn1);
        r_sd=findViewById(R.id.start_date_btn2);
        r_ed=findViewById(R.id.end_date_btn2);

        tv_sd1=findViewById(R.id.display_start_date);
        tv_ed1=findViewById(R.id.display_end_date);
        tv_sd2=findViewById(R.id.display_start_date1);
        tv_ed2=findViewById(R.id.display_end_date1);
        tv_sd3=findViewById(R.id.display_start_date2);
        tv_ed3=findViewById(R.id.display_end_date2);

        name_value=findViewById(R.id.name_value);
        phno_value=findViewById(R.id.phno_value);
        email_value=findViewById(R.id.email_value);
        location_value=findViewById(R.id.location_value);

        Pro_Summary_value=findViewById(R.id.Pro_Summary_value);
        goals_value=findViewById(R.id.goals_value);

        year_exp_value=findViewById(R.id.year_exp_value);
        first_job_cmpny_name=findViewById(R.id.first_job_cmpny_name);
        other_job_cmpny_name=findViewById(R.id.other_job_cmpny_name);
        recent_job_cmpny_name=findViewById(R.id.recent_job_cmpny_name);

        skills_value1=findViewById(R.id.skills_value1);
        skills_value2=findViewById(R.id.skills_value2);

        edu_type_value=findViewById(R.id.edu_type_value);
        certi_value=findViewById(R.id.certi_value);
        arv_value1=findViewById(R.id.arv_value1);
        arv_value2=findViewById(R.id.arv_value2);

    }
    public Boolean empty_chk() {
        set_resume_data();
        if (job_dates == null || resume_data == null) {
            return false;
        }
        for (int i = 0; i < job_dates.length; i++) {
            if ("DD-MM-YY".equals(job_dates[i])) {
                return false;
            }
        }

        for (int i = 0; i < resume_data.length; i++) {
            if ("".equals(resume_data[i])) {
                return false;
            }
        }

        return true;
    }
    public void set_resume_data()
    {
        resume_data=new String[16];
        resume_data[0]=name_value.getText().toString();
        resume_data[1]=phno_value.getText().toString();
        resume_data[2]=email_value.getText().toString();
        resume_data[3]=location_value.getText().toString();
        resume_data[4]=Pro_Summary_value.getText().toString();
        resume_data[5]=goals_value.getText().toString();
        resume_data[6]=year_exp_value.getText().toString();
        resume_data[7]=first_job_cmpny_name.getText().toString();
        resume_data[8]=other_job_cmpny_name.getText().toString();
        resume_data[9]=recent_job_cmpny_name.getText().toString();
        resume_data[10]=skills_value1.getText().toString();
        resume_data[11]=skills_value2.getText().toString();
        resume_data[12]=edu_type_value.getText().toString();
        resume_data[13]=certi_value.getText().toString();
        resume_data[14]=arv_value1.getText().toString();
        resume_data[15]=arv_value2.getText().toString();
    }

    public void requestPermission()
    {
        ActivityCompat.requestPermissions(this, new String[]{WRITE_EXTERNAL_STORAGE, READ_EXTERNAL_STORAGE}, REQUEST_CODE);
    }
    public void get_pic(View view)
    {
        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED)
        {
            ActivityCompat.requestPermissions(this,
                    new String[]{android.Manifest.permission.CAMERA}, CAMERA_PERMISSION_REQUEST_CODE);
        }
        else{
            openCamera();
        }
    }

    private void openCamera() {
        Intent intent =new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        startActivityForResult(intent, CAMERA_PERMISSION_REQUEST_CODE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if(requestCode==CAMERA_PERMISSION_REQUEST_CODE) {
            if (resultCode == RESULT_OK) {
                img = (Bitmap) (data != null ? data.getExtras().get("data") : null);
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }
}