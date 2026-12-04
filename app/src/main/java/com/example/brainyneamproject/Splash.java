package com.example.brainyneamproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class Splash extends AppCompatActivity {

    SharedPreferences sp;
    ImageView image;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_splash);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        sp = getSharedPreferences(Constaint.PREF, MODE_PRIVATE);
        image = findViewById(R.id.splash_image);


        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

                if (sp.getString(Constaint.USER_ID, "").equals("")) {

                    Intent intent = new Intent(Splash.this, Login_Page.class);
                    startActivity(intent);
                    finish();
                } else {

                    Intent intent = new Intent(Splash.this, Dashboard.class);
                    startActivity(intent);
                    finish();
                }
            }
        }, 3000);
    }
}