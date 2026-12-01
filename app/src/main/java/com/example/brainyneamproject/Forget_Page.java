package com.example.brainyneamproject;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Forget_Page extends AppCompatActivity {

    EditText email, passwordNew, passwordConfirm;
    Button btnChangePassword;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forget_page);

        // database open/create + table create
        db = openOrCreateDatabase(Constaint.DBNAME, MODE_PRIVATE, null);
        db.execSQL(Constaint.CREATE_USER_TABLE);

        email = findViewById(R.id.email);
        passwordNew = findViewById(R.id.password_new);
        passwordConfirm = findViewById(R.id.password_confirm);
        btnChangePassword = findViewById(R.id.btnchangepassword);

        // login page pe email likha ho to yaha automatic aa jayega
        String prefillEmail = getIntent().getStringExtra("email");
        if (prefillEmail != null && !prefillEmail.isEmpty()) {
            email.setText(prefillEmail);
        }

        btnChangePassword.setOnClickListener(view -> {
            String email_text = email.getText().toString().trim().toLowerCase();
            String password_text = passwordNew.getText().toString();
            String confirm_password_text = passwordConfirm.getText().toString();

            // validation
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
                passwordNew.setError("Enter New Password");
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

            // email database me hai ya nahi
            String checkUser = "SELECT * FROM user WHERE email = ?";
            Cursor cursor = db.rawQuery(checkUser, new String[]{email_text});

            if (cursor.getCount() > 0) {
                cursor.close();
                String updateUser = "UPDATE user SET password = ? WHERE email = ?";
                db.execSQL(updateUser, new Object[]{password_text, email_text});

                Toast.makeText(Forget_Page.this, "Password changed successfully. Please login.", Toast.LENGTH_LONG).show();

                // update ke baad login page pe jayega
                Intent intent = new Intent(Forget_Page.this, Login_Page.class);
                intent.putExtra("email", email_text);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            } else {
                cursor.close();
                email.setError("No account found with this email");
                email.requestFocus();
            }
        });
    }
}