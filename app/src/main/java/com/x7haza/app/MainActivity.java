package com.x7haza.app;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.*;
import android.text.InputType;
import java.util.*;

public class MainActivity extends Activity {

    int bg = Color.rgb(9,10,18);
    int panel = Color.rgb(22,24,38);
    int purple = Color.rgb(153,91,255);
    int cyan = Color.rgb(0,220,210);
    int white = Color.WHITE;
    int muted = Color.rgb(155,160,180);

    LinearLayout root, content, bottom;
    ArrayList<String> rooms = new ArrayList<>();
    ArrayList<String> messages = new ArrayList<>();
    String username = "X7 Kullanıcı";
    String currentPage = "home";
    EditText chatInput;

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView text(String value,int size,int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setPadding(15,10,15,10);
        return t;
    }

    void init(String title) {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(bg);

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(14,12,14,12);
        header.setBackgroundColor(Color.rgb(15,16,28));

        TextView logo = text("X7",27,purple);
        logo.setTypeface(null,Typeface.BOLD);
        header.addView(logo);

        TextView brand = text("HAZA",22,white);
        brand.setTypeface(null,Typeface.BOLD);
        header.addView(brand);

        View space = new View(this);
        header.addView(space,new LinearLayout.LayoutParams(0,1,1));

        TextView online = text("● ONLINE",12,cyan);
        header.addView(online);
        root.addView(header);

        ScrollView scroll = new ScrollView(this);
        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(12,12,12,20);
        scroll.addView(content);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));

        bottom = new LinearLayout(this);
        bottom.setGravity(Gravity.CENTER);
        bottom.setBackgroundColor(Color.rgb(15,16,28));
        bottom.setPadding(2,8,2,8);

        navButton("⌂","Ana Sayfa","home");
        navButton("◉","Odalar","rooms");
        navButton("✉","Mesajlar","messages");
        navButton("♙","Profil","profile");

        root.addView(bottom);
        setContentView(root);

        content.addView(text(title,25,white));
    }

    void navButton(String icon,String label,String page) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setGravity(Gravity.CENTER);
        TextView a = text(icon,22,page.equals(currentPage)?purple:muted);
        a.setGravity(Gravity.CENTER);
        TextView b = text(label,10,page.equals(currentPage)?purple:muted);
        b.setGravity(Gravity.CENTER);
        item.addView(a);
        item.addView(b);
        bottom.addView(item,new LinearLayout.LayoutParams(0,-2,1));
        item.setOnClickListener(v -> {
            if(page.equals("home")) home();
            if(page.equals("rooms")) showRooms();
            if(page.equals("messages")) showMessages();
            if(page.equals("profile")) showProfile();
        });
    }

    void heading(String s) {
        TextView t=text(s,18,white);
        t.setTypeface(null,Typeface.BOLD);
        content.addView(t);
    }

    void card(String title,String detail,String button,Runnable action) {
        LinearLayout box=new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(16,14,16,14);
        box.setBackground(shape(panel,24));

        TextView a=text(title,18,cyan);
        a.setTypeface(null,Typeface.BOLD);
        box.addView(a);
        box.addView(text(detail,14,muted));

        if(button!=null) {
            Button b=new Button(this);
            b.setText(button);
            b.setTextColor(white);
            b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(purple));
            box.addView(b);
            b.setOnClickListener(v -> action.run());
        } else box.setOnClickListener(v -> action.run());

        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);
        p.setMargins(4,7,4,7);
        content.addView(box,p);
    }

    void button(String label,Runnable action) {
        Button b=new Button(this);
        b.setText(label);
        b.setTextColor(white);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(purple));
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);
        p.setMargins(5,5,5,5);
        content.addView(b,p);
        b.setOnClickListener(v -> action.run());
    }

    void home() {
        currentPage="home";
        init("Ana Sayfa");

        TextView welcome=text("MERHABA, "+username.toUpperCase(),14,cyan);
        content.addView(welcome);

        TextView hero=text("Sesinle bağlan.\nTopluluğunu keşfet.",29,white);
        hero.setTypeface(null,Typeface.BOLD);
        content.addView(hero);

        content.addView(text("X7 HAZA • SOSYAL SES PLATFORMU",12,muted));

        card("🎙 SESLİ SOHBET","Sohbet odalarını keşfet ve katıl.",
                "ODALARI AÇ",() -> showRooms());

        card("💬 MESAJLAR","Mesaj ekranına git.",
                "MESAJLARI AÇ",() -> showMessages());

        card("✨ AI ASİSTAN","Yapay zekâ sohbet ekranı.",
                "SOHBETİ AÇ",() -> showAI());

        card("👥 ARKADAŞLAR","Arkadaş alanını görüntüle.",
                "ARKADAŞLAR",() -> showFriends());

        button("+ YENİ ODA OLUŞTUR",() -> createRoom());
    }

    void createRoom() {
        EditText input=new EditText(this);
        input.setHint("Oda adı");
        new AlertDialog.Builder(this)
            .setTitle("Yeni sohbet odası")
            .setView(input)
            .setPositiveButton("OLUŞTUR",(d,w)->{
                String name=input.getText().toString().trim();
                if(!name.isEmpty()) {
                    rooms.add(name);
                    showRooms();
                }
            })
            .setNegativeButton("İPTAL",null).show();
    }

    void showRooms() {
        currentPage="rooms";
        init("🎙 Sohbet Odaları");
        button("+ ODA OLUŞTUR",() -> createRoom());

        if(rooms.isEmpty())
            content.addView(text("Henüz oda yok. İlk odayı sen oluştur!",15,muted));

        for(String room:new ArrayList<>(rooms))
            card("🎙 "+room,"Oda sahibi: "+username,
                    "ODAYA GİR",() -> joinRoom(room));
    }

    void joinRoom(String room) {
        currentPage="room";
        init(room);
        content.addView(text("🎙 SESLİ SOHBET ODASI",15,cyan));
        TextView status=text("Oda hazır. Gerçek zamanlı ses sunucusu bağlı değil.",15,muted);
        content.addView(status);
        button("MİKROFON",() ->
            Toast.makeText(this,"Ses sunucusu bağlantısı henüz kurulmadı.",Toast.LENGTH_LONG).show());
        button("ODADAN AYRIL",() -> showRooms());
    }

    void showAI() {
        currentPage="ai";
        init("✨ X7 AI");
        content.addView(text("X7 CAN AI ASİSTANI",13,cyan));
        content.addView(text("Merhaba "+username+"! Sana nasıl yardımcı olabilirim?",17,white));

        TextView history=text("",15,white);
        for(String m:messages) history.append(m+"\n\n");
        content.addView(history);

        chatInput=new EditText(this);
        chatInput.setHint("Mesajını yaz...");
        chatInput.setTextColor(white);
        chatInput.setHintTextColor(muted);
        chatInput.setBackground(shape(panel,18));
        content.addView(chatInput);

        button("MESAJI GÖNDER",() -> {
            String msg=chatInput.getText().toString().trim();
            if(msg.isEmpty()) return;
            messages.add("Sen: "+msg);
            messages.add("X7 AI: Henüz yapay zekâ sunucusuna bağlanmadım.");
            showAI();
        });

        button("🎙 SESLİ SOHBET",() ->
            new AlertDialog.Builder(this)
            .setTitle("Sesli sohbet")
            .setMessage("Sesli AI bağlantısı henüz yapılandırılmadı.")
            .setPositiveButton("TAMAM",null).show());
    }

    void showMessages() {
        currentPage="messages";
        init("💬 Mesajlar");
        content.addView(text("Mesaj kutun",17,cyan));
        content.addView(text("Mesajlaşma sunucusu henüz bağlı değil.",14,muted));
        button("AI SOHBETİNE GİT",() -> showAI());
    }

    void showFriends() {
        currentPage="friends";
        init("👥 Arkadaşlar");
        content.addView(text("Arkadaşlarını burada görebileceksin.",15,muted));
        content.addView(text("Kullanıcı arama sistemi henüz sunucuya bağlı değil.",14,muted));
    }

    void showProfile() {
        currentPage="profile";
        init("👤 Profilim");
        content.addView(text("X7 HAZA PROFİLİ",13,cyan));
        content.addView(text("Kullanıcı adı: "+username,19,white));
        button("PROFİLİ DÜZENLE",() -> {
            EditText input=new EditText(this);
            input.setText(username);
            new AlertDialog.Builder(this)
                .setTitle("Kullanıcı adını değiştir")
                .setView(input)
                .setPositiveButton("KAYDET",(d,w)->{
                    String n=input.getText().toString().trim();
                    if(!n.isEmpty()) username=n;
                    showProfile();
                }).setNegativeButton("İPTAL",null).show();
        });
        button("ANA SAYFA",() -> home());
    }

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        home();
    }
}
