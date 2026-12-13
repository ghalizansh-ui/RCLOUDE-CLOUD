package com.rcloude.app;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.*;
import android.widget.*;

public class MainActivity extends Activity {

    int bg = Color.rgb(12, 16, 29);
    int card = Color.rgb(25, 32, 49);
    int blue = Color.rgb(65, 130, 255);

    LinearLayout root;

    TextView text(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextColor(Color.WHITE);
        t.setTextSize(size);
        t.setPadding(0, 8, 0, 8);
        return t;
    }

    TextView button(String value) {
        TextView b = text(value, 15);
        b.setGravity(Gravity.CENTER);
        b.setTypeface(null, Typeface.BOLD);
        b.setBackgroundColor(blue);
        b.setPadding(18, 15, 18, 15);
        return b;
    }

    void space(int height) {
        View v = new View(this);
        root.addView(v, new LinearLayout.LayoutParams(1, height));
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 35, 22, 25);
        root.setBackgroundColor(bg);

        scroll.addView(root);
        setContentView(scroll);

        TextView logo = text("RCLOUDE", 30);
        logo.setTypeface(null, Typeface.BOLD);
        root.addView(logo);

        root.addView(text("YOUR CLOUD PHONE", 12));
        space(25);

        TextView title = text("Cloud Dashboard", 23);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title);

        space(15);

        LinearLayout device = new LinearLayout(this);
        device.setOrientation(LinearLayout.VERTICAL);
        device.setPadding(20, 20, 20, 20);
        device.setBackgroundColor(card);
        root.addView(device);

        TextView name = text("Android Device 01", 19);
        name.setTypeface(null, Typeface.BOLD);
        device.addView(name);

        device.addView(text("Status: Not connected", 14));
        device.addView(text("Cloud Android: Not configured", 13));

        space(18);

        TextView create = button("+ Create Cloud Phone");
        root.addView(create);

        space(12);

        TextView connect = button("Connect");
        root.addView(connect);

        space(12);

        TextView settings = text("Settings", 16);
        root.addView(settings);

        space(25);

        root.addView(text(
            "RCLOUDE v1.0\nCloud infrastructure is not connected yet.",
            12
        ));
    }
}
