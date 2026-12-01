package com.example.studentapp;

import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etRollno, etName, etClass, etContact;
    Button btnInsert, btnDisplay;
    TextView tvResult;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etRollno = findViewById(R.id.etRollno);
        etName = findViewById(R.id.etName);
        etClass = findViewById(R.id.etClass);
        etContact = findViewById(R.id.etContact);
        btnInsert = findViewById(R.id.btnInsert);
        btnDisplay = findViewById(R.id.btnDisplay);
        tvResult = findViewById(R.id.tvResult);

        // 1. Database Create + Table Create
        db = openOrCreateDatabase("CollegeDB", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS Student(Rollno INTEGER, Name VARCHAR, Class VARCHAR, contact VARCHAR)");

        // 2. INSERT Operation
        btnInsert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String rollno = etRollno.getText().toString();
                String name = etName.getText().toString();
                String sclass = etClass.getText().toString();
                String contact = etContact.getText().toString();

                if(rollno.isEmpty() || name.isEmpty()){
                    Toast.makeText(MainActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                db.execSQL("INSERT INTO Student VALUES('"+rollno+"','"+name+"','"+sclass+"','"+contact+"')");
                Toast.makeText(MainActivity.this, "Record Inserted Successfully", Toast.LENGTH_SHORT).show();

                etRollno.setText(""); etName.setText(""); etClass.setText(""); etContact.setText("");
            }
        });

        // 3. DISPLAY Operation
        btnDisplay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Cursor c = db.rawQuery("SELECT * FROM Student", null);
                StringBuffer buffer = new StringBuffer();
                while(c.moveToNext()){
                    buffer.append("Rollno: " + c.getString(0) + "\n");
                    buffer.append("Name: " + c.getString(1) + "\n");
                    buffer.append("Class: " + c.getString(2) + "\n");
                    buffer.append("Contact: " + c.getString(3) + "\n\n");
                }
                if(buffer.length()==0){
                    tvResult.setText("No Records Found");
                } else {
                    tvResult.setText(buffer.toString());
                }
            }
        });
    }
}