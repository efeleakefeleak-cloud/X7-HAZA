package com.x7haza.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.text.InputType;
import java.util.ArrayList;

public class MainActivity extends Activity {

    int bg = Color.rgb(10, 12, 22);
    int panel = Color.rgb(25, 29, 46);
    int neon = Color.rgb(0, 230, 190);

    LinearLayout layout;
    ArrayList<String> rooms = new ArrayList<>();
    String username = "X7 Kullanıcı";

    void setup(String title) {
        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(8, 18, 8, 20);
        layout.setBackgroundColor(bg);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(layout);
        setContentView(scroll);

        addText("X7 HAZA", 32, neon);
        addText(title, 23, Color.WHITE);
    }

    void addText(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setPadding(16, 12, 16, 12);
        layout.addView(t);
    }

    void addButton(String value, Runnable action) {
        Button b = new Button(this);
        b.setText(value);
        b.setTextColor(Color.BLACK);
        b.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(neon)
        );

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(10, 6, 10, 6);
        layout.addView(b, p);

        b.setOnClickListener(v -> action.run());
    }

    void addCard(String title, String detail, Runnable action) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(12, 10, 12, 10);
        card.setBackgroundColor(panel);

        TextView name = new TextView(this);
        name.setText(title);
        name.setTextColor(neon);
        name.setTextSize(19);
        name.setTypeface(null, Typeface.BOLD);

        TextView info = new TextView(this);
        info.setText(detail);
        info.setTextColor(Color.WHITE);
        info.setTextSize(15);
        info.setPadding(0, 8, 0, 8);

        card.addView(name);
        card.addView(info);

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(8, 7, 8, 7);

        layout.addView(card, p);
        card.setOnClickListener(v -> action.run());
    }

    void navigation() {
        addButton("🏠 ANA SAYFA", () -> home());
        addButton("🎙️ SOHBET ODALARI", () -> showRooms());
        addButton("👥 ARKADAŞLAR", () -> showFriends());
        addButton("💬 MESAJLAR", () -> showMessages());
        addButton("👤 PROFİLİM", () -> showProfile());
    }

    void home() {
        setup("Keşfet");

        addText("SESİNİ DUYUR • TOPLULUĞUNU BUL",
            14, Color.LTGRAY);

        addCard("🎙️ Sohbet Odaları",
            "Canlı sesli sohbet odalarını keşfet.",
            () -> showRooms());

        addCard("🔥 Popüler Odalar",
            "Topluluğun odalarını keşfet.",
            () -> showPopular());

        addCard("👥 Arkadaşlar",
            "Arkadaşlarını bul ve takip et.",
            () -> showFriends());

        addCard("💬 Mesajlar",
            "Mesaj ekranını aç.",
            () -> showMessages());

        addCard("👤 Profilim",
            username + " • Profilini düzenle.",
            () -> showProfile());

        addButton("ODA OLUŞTUR", () -> createRoom());
        navigation();
    }

    void createRoom() {
        EditText input = new EditText(this);
        input.setHint("Oda adı");
        input.setSingleLine(true);

        new AlertDialog.Builder(this)
            .setTitle("🎙️ Yeni Sohbet Odası")
            .setView(input)
            .setPositiveButton("OLUŞTUR", (d, w) -> {
                String name = input.getText().toString().trim();

                if (name.isEmpty()) {
                    Toast.makeText(this,
                        "Oda adı gir.", Toast.LENGTH_SHORT).show();
                    return;
                }

                rooms.add(name);

                Toast.makeText(this,
                    "Oda oluşturuldu: " + name,
                    Toast.LENGTH_SHORT).show();

                showRooms();
            })
            .setNegativeButton("İPTAL", null)
            .show();
    }

    void showRooms() {
        setup("🎙️ Sohbet Odaları");

        addButton("+ YENİ ODA OLUŞTUR", () -> createRoom());

        if (rooms.isEmpty()) {
            addText("Henüz oda oluşturulmadı.",
                16, Color.LTGRAY);
        }

        for (String room : rooms) {
            addCard("🎙️ " + room,
                "Oda sahibi: " + username,
                () -> joinRoom(room));
        }

        navigation();
    }

    void joinRoom(String room) {
        new AlertDialog.Builder(this)
            .setTitle("🎙️ " + room)
            .setMessage("Bu oda henüz gerçek zamanlı ses bağlantısına sahip değil.")
            .setPositiveButton("TAMAM", null)
            .show();
    }

    void showPopular() {
        setup("🔥 Popüler Odalar");

        addText("Popüler odalar burada listelenecek.",
            16, Color.LTGRAY);

        for (String room : rooms) {
            addCard("🔥 " + room,
                "X7 HAZA sohbet odası",
                () -> joinRoom(room));
        }

        navigation();
    }

    void showFriends() {
        setup("👥 Arkadaşlar");

        addText("Arkadaş sistemi hazırlanıyor.",
            17, Color.WHITE);

        addText("Yakında kullanıcı arama ve takip özellikleri eklenecek.",
            15, Color.LTGRAY);

        navigation();
    }

    void showMessages() {
        setup("💬 Mesajlar");

        addText("Mesaj sistemi henüz sunucuya bağlanmadı.",
            16, Color.WHITE);

        navigation();
    }

    void showProfile() {
        setup("👤 Profilim");

        addText("Kullanıcı adı: " + username,
            17, Color.WHITE);

        addButton("PROFİLİ DÜZENLE", () -> {
            EditText input = new EditText(this);
            input.setSingleLine(true);
            input.setText(username);

            new AlertDialog.Builder(this)
                .setTitle("Kullanıcı adın")
                .setView(input)
                .setPositiveButton("KAYDET", (d, w) -> {
                    String name = input.getText().toString().trim();

                    if (!name.isEmpty()) {
                        username = name;
                        showProfile();
                    }
                })
                .setNegativeButton("İPTAL", null)
                .show();
        });

        navigation();
    }

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        home();
    }
}
