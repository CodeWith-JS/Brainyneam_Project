package com.example.brainyneamproject;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Signup_Page extends AppCompatActivity {

    EditText name, contact, email, passwordNew, passwordConfirm;
    Button btnSignup;
    TextView btnSignIn;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup_page);

        // database open/create + table create
        db = openOrCreateDatabase(Constaint.DBNAME, MODE_PRIVATE, null);
        db.execSQL(Constaint.CREATE_USER_TABLE);

        name = findViewById(R.id.Name);
        contact = findViewById(R.id.Contact);
        email = findViewById(R.id.email);
        passwordNew = findViewById(R.id.password_new);
        passwordConfirm = findViewById(R.id.password_confirm);
        btnSignup = findViewById(R.id.btnSignup);
        btnSignIn = findViewById(R.id.btnSignIn);

        btnSignup.setOnClickListener(view -> {
            String name_text = name.getText().toString().trim();
            String number_text = contact.getText().toString().trim();
            String email_text = email.getText().toString().trim().toLowerCase();
            String password_text = passwordNew.getText().toString();
            String confirm_password_text = passwordConfirm.getText().toString();

            //  validation
            if (name_text.isEmpty()) {
                name.setError("Enter Name");
                name.requestFocus();
                return;
            }
            if (name_text.length() < 3) {
                name.setError("Name must be at least 3 characters");
                name.requestFocus();
                return;
            }
            if (number_text.isEmpty()) {
                contact.setError("Enter Contact Number");
                contact.requestFocus();
                return;
            }
            if (!number_text.matches("^[6-9][0-9]{9}$")) {
                contact.setError("Enter a valid 10 digit mobile number");
                contact.requestFocus();
                return;
            }
            if (email_text.isEmpty()) {
                email.setError("Enter Email");
                email.requestFocus();
                return;
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(email_text).matches()) {
                email.setError("Enter a valid email address");
                email.requestFocus();
                return;
            }
            if (password_text.isEmpty()) {
                passwordNew.setError("Enter Password");
                passwordNew.requestFocus();
                return;
            }
            if (password_text.length() < 6) {
                passwordNew.setError("Password must be 6 characters long");
                passwordNew.requestFocus();
                return;
            }
            if (!password_text.matches(".*[A-Za-z].*") || !password_text.matches(".*[0-9].*")) {
                passwordNew.setError("Password must contain letters and numbers");
                passwordNew.requestFocus();
                return;
            }
            if (confirm_password_text.isEmpty()) {
                passwordConfirm.setError("Enter Confirm Password");
                passwordConfirm.requestFocus();
                return;
            }
            if (!confirm_password_text.equals(password_text)) {
                passwordConfirm.setError("Password does not match");
                passwordConfirm.requestFocus();
                return;
            }

            // email ya contact pehle se hai ya nahi
            String checkUser = "SELECT * FROM user WHERE email = ? OR contact = ?";
            Cursor cursor = db.rawQuery(checkUser, new String[]{email_text, number_text});


            if (cursor.getCount() > 0) {
                cursor.close();
                Toast.makeText(Signup_Page.this, "User Already Exists!", Toast.LENGTH_LONG).show();
            } else {
                cursor.close();
                String insertUser = "INSERT INTO user VALUES(NULL, ?, ?, ?, ?)";
                db.execSQL(insertUser, new Object[]{name_text, email_text, number_text, password_text});

                Toast.makeText(Signup_Page.this, "Account created successfully. Please login.", Toast.LENGTH_LONG).show();

                // signup ke baad login page, email automatic fill hoga
                Intent intent = new Intent(Signup_Page.this, Login_Page.class);
                intent.putExtra("email", email_text);
                startActivity(intent);
                finish();
            }
        });

        btnSignIn.setOnClickListener(view -> {
            startActivity(new Intent(Signup_Page.this, Login_Page.class));
            finish();
        });
    }
}