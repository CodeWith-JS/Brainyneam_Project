package com.example.brainyneamproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class Splash extends AppCompatActivity {

    private static final String APP_NAME = "Breanybeam";
    private static final int ACCENT_FROM = 5;           // letters from this index use the accent color
    private static final long LETTER_DELAY = 90;        // stagger between letters (ms)
    private static final long LETTER_DURATION = 550;    // animation per letter (ms)
    private static final long SPLASH_TOTAL = 3200;      // total time before navigating (ms)

    private SharedPreferences sp;
    private LinearLayout letterContainer;
    private View underline;
    private TextView tagline;
    private final Handler handler = new Handler(Looper.getMainLooper());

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
        letterContainer = findViewById(R.id.letter_container);
        underline = findViewById(R.id.underline);
        tagline = findViewById(R.id.tagline);

        buildLetters();
        playAnimation();

        handler.postDelayed(this::navigateNext, SPLASH_TOTAL);
    }

    /** Creates one TextView per letter so each can be animated separately. */
    private void buildLetters() {
        float offset = dp(60);
        for (int i = 0; i < APP_NAME.length(); i++) {
            TextView tv = new TextView(this);
            tv.setLayoutParams(new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT));
            tv.setText(String.valueOf(APP_NAME.charAt(i)));
            tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 38);
            tv.setTypeface(Typeface.DEFAULT_BOLD);
            tv.setTextColor(i >= ACCENT_FROM ? Color.parseColor("#00E5FF") : Color.WHITE);
            tv.setShadowLayer(18f, 0f, 0f, i >= ACCENT_FROM ? Color.parseColor("#6600E5FF") : Color.parseColor("#44FFFFFF"));

            // starting state: invisible, pushed down, small, slightly rotated
            tv.setAlpha(0f);
            tv.setTranslationY(offset);
            tv.setScaleX(0.3f);
            tv.setScaleY(0.3f);
            tv.setRotation(-20f);

            letterContainer.addView(tv);
        }
    }

    private void playAnimation() {
        int count = letterContainer.getChildCount();

        //  letters pop in one after another
        for (int i = 0; i < count; i++) {
            letterContainer.getChildAt(i).animate()
                    .alpha(1f)
                    .translationY(0f)
                    .scaleX(1f)
                    .scaleY(1f)
                    .rotation(0f)
                    .setStartDelay(300 + i * LETTER_DELAY)
                    .setDuration(LETTER_DURATION)
                    .setInterpolator(new OvershootInterpolator(2f))
                    .start();
        }

        long lettersDone = 300 + (count - 1) * LETTER_DELAY + LETTER_DURATION;

        //  underline grows from the center
        underline.setPivotX(0f);
        underline.setScaleX(0f);
        underline.animate()
                .scaleX(1f)
                .setStartDelay(lettersDone - 150)
                .setDuration(500)
                .start();

        //  tagline fades in
        tagline.animate()
                .alpha(1f)
                .setStartDelay(lettersDone + 150)
                .setDuration(500)
                .start();
    }

    private void navigateNext() {
        Intent intent;
        if (sp.getString(Constaint.USER_ID, "").equals("")) {
            intent = new Intent(Splash.this, Login_Page.class);
        } else {
            intent = new Intent(Splash.this, Dashboard.class);
        }
        startActivity(intent);
        finish();
    }

    private float dp(float value) {
        return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, value,
                getResources().getDisplayMetrics());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null); // avoid leaks / double navigation
    }
}