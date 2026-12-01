package com.example.brainyneamproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class Dashboard extends AppCompatActivity {

    Button btnDeleteProfile, btnLogout, btnProfile, btnCategory, btnWishlist;
    SQLiteDatabase db;
    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sp = getSharedPreferences(Constaint.PREF, MODE_PRIVATE);

        // login nahi hai to seedha Login page pe bhej do
        if (sp.getString(Constaint.USER_EMAIL, null) == null) {
            goToLogin();
            return;
        }

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dashboard);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // database open/create + table create
        db = openOrCreateDatabase(Constaint.DBNAME, MODE_PRIVATE, null);
        db.execSQL(Constaint.CREATE_USER_TABLE);

        btnDeleteProfile = findViewById(R.id.btndeleteprofile);
        btnLogout = findViewById(R.id.btnlogoutprofile);
        btnProfile = findViewById(R.id.btnprofile);
        btnCategory = findViewById(R.id.btncategory);
        btnWishlist = findViewById(R.id.btnwishlist);



        // ---------- LOGOUT ----------
        btnLogout.setOnClickListener(view -> {
            sp.edit().clear().commit();   // saved session hata do
            Toast.makeText(Dashboard.this, "Logged out successfully", Toast.LENGTH_SHORT).show();
            goToLogin();
        });

        // ---------- DELETE PROFILE ----------
        btnDeleteProfile.setOnClickListener(view ->
                new AlertDialog.Builder(Dashboard.this)
                        .setTitle("Delete Profile")
                        .setMessage("Are you sure you want to delete your account? This cannot be undone.")
                        .setPositiveButton("Delete", (dialog, which) -> deleteProfile())
                        .setNegativeButton("Cancel", null)
                        .show());

        // abhi in teen buttons ka kaam baad me add karenge
        btnProfile.setOnClickListener(view ->
                Toast.makeText(Dashboard.this, "Profile - coming soon", Toast.LENGTH_SHORT).show());
        btnCategory.setOnClickListener(view ->
                Toast.makeText(Dashboard.this, "Category - coming soon", Toast.LENGTH_SHORT).show());
        btnWishlist.setOnClickListener(view ->
                Toast.makeText(Dashboard.this, "Wishlist - coming soon", Toast.LENGTH_SHORT).show());
    }

    // user ko database se delete karke session clear karta hai
    private void deleteProfile() {
        String email_text = sp.getString(Constaint.USER_EMAIL, "");

        String deleteUser = "DELETE FROM user WHERE email = ?";
        db.execSQL(deleteUser, new Object[]{email_text});

        sp.edit().clear().commit();   // session bhi hata do

        Toast.makeText(Dashboard.this, "Profile deleted successfully", Toast.LENGTH_LONG).show();
        goToLogin();
    }

    // Login page pe jao aur back dabane pe wapas Dashboard na aaye
    private void goToLogin() {
        Intent intent = new Intent(Dashboard.this, Login_Page.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}