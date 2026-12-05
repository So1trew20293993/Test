
package com.so1trew.game;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    LinearLayout layout;
    int pink = Color.rgb(255, 45, 145);
    int black = Color.rgb(12, 12, 18);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showMenu();
    }

    private TextView text(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(Color.WHITE);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    private void setup() {
        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(24, 20, 24, 20);
        layout.setBackgroundColor(black);
        setContentView(layout);
    }

    private void addButton(String name, Runnable action) {
        Button b = new Button(this);
        b.setText(name);
        b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(pink)
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(280, 65);
        params.setMargins(0, 9, 0, 9);

        layout.addView(b, params);
        b.setOnClickListener(v -> action.run());
    }

    private void showMenu() {
        setup();

        TextView logo = text("SO1TREW", 42);
        logo.setTextColor(pink);
        layout.addView(logo);

        layout.addView(text("SHADOW STRIKE", 17));
        layout.addView(text("ANDROID EDITION", 12));

        addButton("ИГРАТЬ", this::showArena);
        addButton("ИНВЕНТАРЬ", this::showInventory);
        addButton("НАСТРОЙКИ", this::showSettings);
    }

    private void showArena() {
        setup();
        layout.addView(text("SO1TREW ARENA", 32));
        layout.addView(text("Игровая арена — первая версия", 18));
        layout.addView(text("Подготовка к матчу...", 16));
        addButton("НАЗАД", this::showMenu);
    }

    private void showInventory() {
        setup();
        layout.addView(text("ИНВЕНТАРЬ", 32));
        layout.addView(text("AKR | Куроми", 20));
        layout.addView(text("AWM | Куроми", 20));
        layout.addView(text("M9 | Pink Edition", 20));
        addButton("НАЗАД", this::showMenu);
    }

    private void showSettings() {
        setup();
        layout.addView(text("НАСТРОЙКИ", 32));
        layout.addView(text("So1trew v1.0", 18));
        layout.addView(text("Android Edition", 16));
        addButton("НАЗАД", this::showMenu);
    }
}
