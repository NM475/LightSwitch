package com.example.lightswitch;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private boolean on = false;
    private LinearLayout root;
    private View bulb, knob;
    private LinearLayout track;
    private TextView label;

    private int dp(int v) { return Math.round(v * getResources().getDisplayMetrics().density); }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);

        // Light bulb
        bulb = new View(this);
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(dp(180), dp(180));
        bp.bottomMargin = dp(60);
        root.addView(bulb, bp);

        // Red switch: track + knob
        track = new LinearLayout(this);
        track.setPadding(dp(8), dp(8), dp(8), dp(8));
        GradientDrawable t = new GradientDrawable();
        t.setColor(Color.rgb(211, 32, 32));
        t.setCornerRadius(dp(20));
        t.setStroke(dp(3), Color.rgb(120, 10, 10));
        track.setBackground(t);
        knob = new View(this);
        GradientDrawable k = new GradientDrawable();
        k.setColor(Color.WHITE);
        k.setCornerRadius(dp(14));
        knob.setBackground(k);
        track.addView(knob, new LinearLayout.LayoutParams(dp(84), dp(84)));
        root.addView(track, new LinearLayout.LayoutParams(dp(100), dp(200)));

        label = new TextView(this);
        label.setTextSize(24);
        label.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, -2);
        lp.topMargin = dp(24);
        root.addView(label, lp);

        track.setOnClickListener(v -> { on = !on; render(); });
        setContentView(root);
        render();
    }

    private void render() {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.OVAL);
        if (on) {
            g.setColors(new int[]{Color.WHITE, Color.rgb(255, 221, 51), Color.rgb(255, 170, 0)});
            g.setGradientType(GradientDrawable.RADIAL_GRADIENT);
            g.setGradientRadius(dp(90));
            root.setBackgroundColor(Color.rgb(255, 248, 220));
            label.setTextColor(Color.rgb(40, 40, 40));
        } else {
            g.setColor(Color.rgb(70, 70, 70));
            root.setBackgroundColor(Color.rgb(20, 20, 24));
            label.setTextColor(Color.rgb(200, 200, 200));
        }
        g.setStroke(dp(4), Color.rgb(50, 50, 50));
        bulb.setBackground(g);
        track.setGravity(on ? Gravity.TOP : Gravity.BOTTOM);
        label.setText(on ? "ON" : "OFF");
    }
}
