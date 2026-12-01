package com.example.brainyneamproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class Profile extends AppCompatActivity {

    EditText profileName, profileEmail, profileContact;
    Button btnUpdateProfile;
    TextView btnBackProfile;
    SQLiteDatabase db;
    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sp = getSharedPreferences(Constaint.PREF, MODE_PRIVATE);

        // login nahi hai to seedha Login page pe bhej do
        if (sp.getString(Constaint.USER_EMAIL, null) == null) {
            Intent login = new Intent(Profile.this, Login_Page.class);
            login.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(login);
            finish();
            return;
        }

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // database open/create + table create
        db = openOrCreateDatabase(Constaint.DBNAME, MODE_PRIVATE, null);
        db.execSQL(Constaint.CREATE_USER_TABLE);

        profileName = findViewById(R.id.profileName);
        profileEmail = findViewById(R.id.profileEmail);
        profileContact = findViewById(R.id.profileContact);
        btnUpdateProfile = findViewById(R.id.btnUpdateProfile);
        btnBackProfile = findViewById(R.id.btnBackProfile);

        // login ke time save hua data screen pe dikhao
        profileName.setText(sp.getString(Constaint.USER_NAME, ""));
        profileEmail.setText(sp.getString(Constaint.USER_EMAIL, ""));
        profileContact.setText(sp.getString(Constaint.USER_CONTACT, ""));

        // ---------- UPDATE PROFILE ----------
        btnUpdateProfile.setOnClickListener(view -> {
            String name_text = profileName.getText().toString().trim();
            String number_text = profileContact.getText().toString().trim();
            String email_text = sp.getString(Constaint.USER_EMAIL, "");

            // validation
            if (name_text.isEmpty()) {
                profileName.setError("Enter Name");
                profileName.requestFocus();
                return;
            }
            if (name_text.length() < 3) {
                profileName.setError("Name must be at least 3 characters");
                profileName.requestFocus();
                return;
            }
            if (number_text.isEmpty()) {
                profileContact.setError("Enter Contact Number");
                profileContact.requestFocus();
                return;
            }
            if (!number_text.matches("^[6-9][0-9]{9}$")) {
                profileContact.setError("Enter a valid 10 digit mobile number");
                profileContact.requestFocus();
                return;
            }

            // contect check
            String checkContact = "SELECT * FROM user WHERE contact = ? AND email != ?";
            Cursor cursor = db.rawQuery(checkContact, new String[]{number_text, email_text});

            if (cursor.getCount() > 0) {
                cursor.close();
                profileContact.setError("This contact number is already used");
                profileContact.requestFocus();
            } else {
                cursor.close();

                String updateUser = "UPDATE user SET name = ?, contact = ? WHERE email = ?";
                db.execSQL(updateUser, new Object[]{name_text, number_text, email_text});

                // session me bhi naya data save karo
                sp.edit().putString(Constaint.USER_NAME, name_text).commit();
                sp.edit().putString(Constaint.USER_CONTACT, number_text).commit();

                Toast.makeText(Profile.this, "Profile updated successfully", Toast.LENGTH_SHORT).show();
                finish();   // wapas Dashboard
            }
        });

        btnBackProfile.setOnClickListener(view -> finish());
    }
}