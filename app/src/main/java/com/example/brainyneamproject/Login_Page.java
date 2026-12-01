package com.example.brainyneamproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login_Page extends AppCompatActivity {

    EditText email, password;
    Button btnSignIn;
    TextView forgotPassword, createAccount;
    SQLiteDatabase db;
    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sp = getSharedPreferences(Constaint.PREF, MODE_PRIVATE);

        // pehle se login hai to seedha MainActivity pe jayega login screen nahi dikhegi
        if (sp.getString(Constaint.USER_EMAIL, null) != null) {
            Intent home = new Intent(Login_Page.this, MainActivity.class);
            home.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(home);
            finish();
            return;
        }

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_login_page);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // database open/create + table create
        db = openOrCreateDatabase(Constaint.DBNAME, MODE_PRIVATE, null);
        db.execSQL(Constaint.CREATE_USER_TABLE);

        email = findViewById(R.id.email);
        password = findViewById(R.id.password_toggle);
        btnSignIn = findViewById(R.id.btnSignIn);
        forgotPassword = findViewById(R.id.forgotPassword);
        createAccount = findViewById(R.id.createAccount);

        // signup / forget ke baad email display
        String prefillEmail = getIntent().getStringExtra("email");
        if (prefillEmail != null) {
            email.setText(prefillEmail);
            password.requestFocus();
        }

        btnSignIn.setOnClickListener(view -> {
            String email_text = email.getText().toString().trim().toLowerCase();
            String password_text = password.getText().toString();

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
                password.setError("Enter Password");
                password.requestFocus();
                return;
            }
            if (password_text.length() < 6) {
                password.setError("Password must be at least 6 characters");
                password.requestFocus();
                return;
            }

            // email + password database me check
            String checkUser = "SELECT * FROM user WHERE email = ? AND password = ?";
            Cursor cursor = db.rawQuery(checkUser, new String[]{email_text, password_text});

            if (cursor.getCount() > 0) {
                // 1  name  email  contact  password
                while (cursor.moveToNext()) {
                    sp.edit().putString(Constaint.USER_ID, cursor.getString(0)).commit();
                    sp.edit().putString(Constaint.USER_NAME, cursor.getString(1)).commit();
                    sp.edit().putString(Constaint.USER_EMAIL, cursor.getString(2)).commit();
                    sp.edit().putString(Constaint.USER_CONTACT, cursor.getString(3)).commit();
                    sp.edit().putString(Constaint.USER_PASSWORD, cursor.getString(4)).commit();
                }
                cursor.close();



                Intent intent = new Intent(Login_Page.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            } else {
                cursor.close();
                Toast.makeText(Login_Page.this, "Invalid Email or Password!", Toast.LENGTH_SHORT).show();
            }
        });

        forgotPassword.setOnClickListener(view -> {
            Intent i = new Intent(Login_Page.this, Forget_Page.class);
            i.putExtra("email", email.getText().toString().trim());
            startActivity(i);
        });

        createAccount.setOnClickListener(view ->
                startActivity(new Intent(Login_Page.this, Signup_Page.class)));
    }
}