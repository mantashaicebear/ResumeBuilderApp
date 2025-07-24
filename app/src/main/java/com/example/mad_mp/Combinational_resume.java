package com.example.mad_mp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

    public class Combinational_resume extends AppCompatActivity {
        public String[] resume_data, job_dates;
        TextView name, email, phno, add, psv, yexp, c1, c2, c3, d1, d2, d3, sv, ev, cv, reco_value;
        FloatingActionButton b1, b2;
        ImageView img;
        File filePath;
        public static int counter = 0;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_combinational_resume);
            Intent rdata = getIntent();
            resume_data = rdata.getStringArrayExtra("resume_data");
            job_dates = rdata.getStringArrayExtra("job_dates");
            b1 = findViewById(R.id.download);
            b2 = findViewById(R.id.share);
            b1.setVisibility(View.VISIBLE);
            b2.setVisibility(View.VISIBLE);
            init_tv();
        }

        private void init_tv() {
            name = findViewById(R.id.name);
            email = findViewById(R.id.email);
            phno = findViewById(R.id.phno);
            add = findViewById(R.id.add);
            psv = findViewById(R.id.psv);
            yexp = findViewById(R.id.yexp);
            c1 = findViewById(R.id.c1);
            c2 = findViewById(R.id.c2);
            c3 = findViewById(R.id.c3);
            d1 = findViewById(R.id.d1);
            d2 = findViewById(R.id.d2);
            d3 = findViewById(R.id.d3);
            sv = findViewById(R.id.sv1);
            ev = findViewById(R.id.ev);
            cv = findViewById(R.id.cv);
            img = findViewById(R.id.resume_pic);
            reco_value = findViewById(R.id.reco_value);

            if (resume_data != null && job_dates != null) {
                name.setText(resume_data[0]);
                phno.setText(resume_data[1]);
                email.setText(resume_data[2]);
                add.setText(resume_data[3]);
                psv.setText(resume_data[4]);
                yexp.setText(resume_data[6]);
                c1.setText(resume_data[7]);
                c2.setText(resume_data[8]);
                c3.setText(resume_data[9]);
                d1.setText(String.format("%s To %s", job_dates[0], job_dates[1]));
                d2.setText(String.format("%s To %s", job_dates[2], job_dates[3]));
                d3.setText(String.format("%s To %s", job_dates[4], job_dates[5]));
                sv.setText(String.format("%s %s", resume_data[10], resume_data[11]));
                ev.setText(resume_data[12]);
                cv.setText(resume_data[13]);
                reco_value.setText(String.format("%s %s", resume_data[14], resume_data[15]));
                byte[] byteArray = getIntent().getByteArrayExtra("image");

                if (byteArray != null) {
                    Bitmap bitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                    img.setImageBitmap(bitmap);
                } else {
                    img.setVisibility(View.INVISIBLE);
                }
            }
        }

        public void download(View view) {
            b1.setVisibility(View.GONE);
            b2.setVisibility(View.GONE);
            convertXmlToPdf();
            try {
                Thread.sleep(1000);
                Intent intent = new Intent(Combinational_resume.this, waiting_screen.class);
                startActivity(intent);
                finish();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            DatabaseHelper pdb = new DatabaseHelper(this);
            String user = getIntent().getStringExtra("user");
            String p = pdb.ViewData(user);
            String[] ps = p.split("\n");
            b1.setVisibility(View.GONE);
            b2.setVisibility(View.GONE);
            pdb.updateData(user,Integer.parseInt(ps[4])+1);
        }

        public void share(View view) {
            b1.setVisibility(View.GONE);
            b2.setVisibility(View.GONE);
            convertXmlToPdf();
            share_pdf();
        }

        public void convertXmlToPdf() {
            // Inflate the XML layout file
            View view = findViewById(android.R.id.content);

            // Measure the view
            view.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED);
            int viewWidth = view.getMeasuredWidth();
            int viewHeight = view.getMeasuredHeight();

            // Create a PDF document
            PdfDocument document = new PdfDocument();
            PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(viewWidth, viewHeight, 1).create();
            PdfDocument.Page page = document.startPage(pageInfo);
            Canvas canvas = page.getCanvas();

            // Draw the view on the canvas
            view.draw(canvas);

            // Finish the page and write the document to a file
            document.finishPage(page);
            try {
                counter++;
                File externalFilesDir = getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                String fileName = "Functional" + counter + ".pdf";
                filePath = new File(externalFilesDir, fileName);
                FileOutputStream fos = new FileOutputStream(filePath);
                document.writeTo(fos);
                document.close();
                fos.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        public void share_pdf() {
            if (filePath == null || !filePath.exists()) {
                Log.e("Share PDF", "PDF file does not exist or is null");
                return;
            }

            Uri contentUri = FileProvider.getUriForFile(Combinational_resume.this, getPackageName() + ".provider", filePath);
            if (contentUri == null) {
                Log.e("Share PDF", "Content URI is null");
                return;
            }

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("application/pdf");
            shareIntent.putExtra(Intent.EXTRA_STREAM, contentUri);
            shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

            // Create a chooser to show available applications
            Intent chooserIntent = Intent.createChooser(shareIntent, "Share PDF Using:");
            chooserIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

            // Check if there are apps that can handle this intent
            if (shareIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(chooserIntent);
            } else {
                Log.e("Share PDF", "No apps can handle this intent");
            }
        }
    }