package com.x7haza.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    int bg = Color.rgb(10, 12, 22);
    int panel = Color.rgb(23, 27, 44);
    int neon = Color.rgb(0, 230, 190);

    LinearLayout layout;

    void addText(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setPadding(18, 14, 18, 14);
        layout.addView(t);
    }

    void addCard(String title, String detail) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(12, 8, 12, 8);
        card.setBackgroundColor(panel);

        TextView name = new TextView(this);
        name.setText(title);
        name.setTextColor(neon);
        name.setTextSize(18);
        name.setTypeface(null, Typeface.BOLD);

        TextView info = new TextView(this);
        info.setText(detail);
        info.setTextColor(Color.WHITE);
        info.setTextSize(14);
        info.setPadding(0, 8, 0, 8);

        card.addView(name);
        card.addView(info);

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(12, 8, 12, 8);
        layout.addView(card, p);
    }

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);

        ScrollView scroll = new ScrollView(this);
        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(8, 20, 8, 20);
        layout.setBackgroundColor(bg);

        addText("X7 HAZA", 32, neon);
        addText("SESİNİ DUYUR • TOPLULUĞUNU BUL", 13, Color.LTGRAY);

        addText("Keşfet", 23, Color.WHITE);
        addCard("🎙️ Sohbet Odaları", "Canlı sesli sohbet odalarını keşfet.");
        addCard("🔥 Popüler Odalar", "Topluluğun en aktif odaları burada.");
        addCard("👥 Arkadaşlar", "Arkadaşlarını bul ve takip et.");
        addCard("💬 Mesajlar", "Özel mesaj ekranı yakında.");
        addCard("👤 Profilim", "X7 HAZA profilini oluştur.");

        Button button = new Button(this);
        button.setText("ODA OLUŞTUR");
        button.setTextColor(Color.BLACK);
        button.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(neon)
        );
        layout.addView(button);

        button.setOnClickListener(v ->
            Toast.makeText(this,
                "Sesli oda sistemi sonraki aşamada bağlanacak.",
                Toast.LENGTH_SHORT).show()
        );

        scroll.addView(layout);
        setContentView(scroll);
    }
}
