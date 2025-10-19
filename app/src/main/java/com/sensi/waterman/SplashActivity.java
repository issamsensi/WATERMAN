package com.sensi.waterman;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Timer;
import java.util.TimerTask;

public class SplashActivity extends AppCompatActivity {

    private TextView textView;
    private SpannableString spannable;

    private final int[] colors = {
            Color.parseColor("#FFFFFF"),
            Color.parseColor("#FFE082"),
            Color.parseColor("#FFCC80"),
            Color.parseColor("#B2EBF2")
    };

    private int colorIndex = 0;
    private final ArgbEvaluator evaluator = new ArgbEvaluator();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash_screen);

        textView = findViewById(R.id.title);
        spannable = new SpannableString("WATERMAN");
        textView.setText(spannable);

        startColorAnimation();

        new Timer().schedule(new TimerTask() {
            @Override
            public void run() {
                startActivity(new Intent(SplashActivity.this, MainActivity.class));
                finish();
            }
        }, 3000);
    }

    private void startColorAnimation() {
        ValueAnimator animator = ValueAnimator.ofFloat(0, 1);
        animator.setDuration(1500); // مدة الانتقال بين لونين
        animator.setRepeatCount(ValueAnimator.INFINITE);
        animator.setRepeatMode(ValueAnimator.RESTART);

        animator.addUpdateListener(animation -> {
            float fraction = (float) animation.getAnimatedValue();

            int nextColorIndex = (colorIndex + 1) % colors.length;
            int color1 = (int) evaluator.evaluate(fraction, colors[colorIndex], colors[nextColorIndex]);
            int color2 = (int) evaluator.evaluate(fraction, colors[(colorIndex + 1) % colors.length], colors[(colorIndex + 2) % colors.length]);
            int color3 = (int) evaluator.evaluate(fraction, colors[(colorIndex + 2) % colors.length], colors[(colorIndex + 3) % colors.length]);
            int color4 = (int) evaluator.evaluate(fraction, colors[(colorIndex + 3) % colors.length], colors[(colorIndex + 0) % colors.length]);

            applyColorSpan(color1, color2, color3, color4);

            if (fraction >= 1f) {
                colorIndex = nextColorIndex;
            }
        });

        animator.start();
    }

    private void applyColorSpan(int c1, int c2, int c3, int c4) {
        spannable.setSpan(new ForegroundColorSpan(c1), 0, 2, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        spannable.setSpan(new ForegroundColorSpan(c2), 2, 4, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        spannable.setSpan(new ForegroundColorSpan(c3), 4, 6, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        spannable.setSpan(new ForegroundColorSpan(c4), 6, 8, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        textView.setText(spannable);
    }
}
