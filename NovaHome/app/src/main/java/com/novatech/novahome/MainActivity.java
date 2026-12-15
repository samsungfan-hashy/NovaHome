package com.novatech.novahome;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.WallpaperManager;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MainActivity extends Activity {
    private LinearLayout root;
    private LinearLayout content;
    private boolean drawerOpen = false;
    private int accent = Color.rgb(84, 102, 255);
    private final int ink = Color.rgb(28, 31, 42);
    private final int muted = Color.rgb(105, 111, 130);
    private final int surface = Color.rgb(246, 247, 252);

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(229, 233, 255));
        getWindow().setNavigationBarColor(Color.rgb(229, 233, 255));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        showHome();
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setGravity(Gravity.CENTER_VERTICAL);
        return t;
    }

    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    private LinearLayout row() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }

    private void pad(View v, int l, int t, int r, int b) { v.setPadding(l,t,r,b); }

    private void base(String title) {
        root = column();
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{Color.rgb(232, 237, 255), Color.rgb(250, 241, 255), Color.rgb(239, 247, 255)}));
        setContentView(root);
        LinearLayout header = row();
        pad(header, 22, 14, 22, 8);
        TextView brand = text("✦  NovaHome", 21, ink, true);
        header.addView(brand, new LinearLayout.LayoutParams(0, -2, 1));
        Button settings = button("⚙", Color.WHITE, ink);
        settings.setOnClickListener(v -> showSettings());
        header.addView(settings);
        root.addView(header);
        content = column();
        root.addView(content, new LinearLayout.LayoutParams(-1, 0, 1));
        TextView footer = text("NovaHome  •  A fresh start", 12, muted, false);
        footer.setGravity(Gravity.CENTER);
        pad(footer, 8, 12, 8, 18);
        root.addView(footer);
    }

    private Button button(String label, int bg, int fg) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(fg);
        b.setTextSize(13);
        b.setAllCaps(false);
        b.setBackground(shape(bg, 28));
        b.setPadding(14, 7, 14, 7);
        return b;
    }

    private void showHome() {
        drawerOpen = false;
        base("Home");
        LinearLayout hero = column();
        pad(hero, 24, 16, 24, 8);
        TextView date = text(new SimpleDateFormat("EEEE, MMMM d", Locale.getDefault()).format(new Date()), 15, muted, false);
        date.setGravity(Gravity.CENTER);
        TextView clock = text(new SimpleDateFormat("h:mm", Locale.getDefault()).format(new Date()), 56, ink, false);
        clock.setGravity(Gravity.CENTER);
        TextView hello = text("Your space. Your style.", 16, muted, false);
        hello.setGravity(Gravity.CENTER);
        hero.addView(date);
        hero.addView(clock);
        hero.addView(hello);
        content.addView(hero);

        EditText search = new EditText(this);
        search.setSingleLine(true);
        search.setHint("Search apps on this device");
        search.setTextSize(15);
        search.setCompoundDrawablesWithIntrinsicBounds(android.R.drawable.ic_menu_search, 0, 0, 0);
        search.setBackground(shape(Color.WHITE, 40));
        pad(search, 18, 4, 18, 4);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, 54);
        sp.setMargins(20, 16, 20, 18);
        content.addView(search, sp);
        search.setOnEditorActionListener((v, actionId, event) -> {
            showDrawer(search.getText().toString());
            return true;
        });

        TextView section = text("  FAVORITES", 12, muted, true);
        pad(section, 22, 4, 22, 10);
        content.addView(section);
        GridLayout favorites = new GridLayout(this);
        favorites.setColumnCount(4);
        String[] names = {"Phone", "Messages", "Camera", "Settings"};
        int[] icons = {android.R.drawable.sym_action_call, android.R.drawable.sym_action_email,
                android.R.drawable.ic_menu_camera, android.R.drawable.ic_menu_preferences};
        for (int i=0;i<names.length;i++) favorites.addView(appTile(names[i], icons[i], i));
        pad(favorites, 12, 2, 12, 10);
        content.addView(favorites);

        LinearLayout actions = column();
        pad(actions, 20, 12, 20, 12);
        actions.setBackground(shape(Color.argb(220,255,255,255), 26));
        TextView tip = text("Make it yours", 18, ink, true);
        actions.addView(tip);
        TextView desc = text("Explore your apps or change the look of NovaHome.", 14, muted, false);
        pad(desc, 0, 5, 0, 12);
        actions.addView(desc);
        LinearLayout actionRow = row();
        Button all = button("All apps  →", accent, Color.WHITE);
        all.setOnClickListener(v -> showDrawer(""));
        Button customize = button("Customize", Color.rgb(236,238,255), accent);
        customize.setOnClickListener(v -> showSettings());
        actionRow.addView(all, new LinearLayout.LayoutParams(0, 48, 1));
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(0, 48, 1);
        cp.setMargins(8,0,0,0);
        actionRow.addView(customize, cp);
        actions.addView(actionRow);
        LinearLayout.LayoutParams ap = new LinearLayout.LayoutParams(-1, -2);
        ap.setMargins(20, 10, 20, 12);
        content.addView(actions, ap);
    }

    private View appTile(String name, int icon, int index) {
        LinearLayout tile = column();
        tile.setGravity(Gravity.CENTER);
        pad(tile, 4, 8, 4, 12);
        TextView glyph = text("", 24, accent, true);
        glyph.setGravity(Gravity.CENTER);
        glyph.setBackground(shape(Color.WHITE, 22));
        glyph.setCompoundDrawablesWithIntrinsicBounds(0, icon, 0, 0);
        glyph.setGravity(Gravity.CENTER);
        tile.addView(glyph, new LinearLayout.LayoutParams(56, 56));
        TextView label = text(name, 12, ink, false);
        label.setGravity(Gravity.CENTER);
        pad(label, 0, 7, 0, 0);
        tile.addView(label);
        tile.setOnClickListener(v -> {
            if (index == 3) showSettings();
            else launchSystemApp(index);
        });
        return tile;
    }

    private void launchSystemApp(int index) {
        String[] actions = {Intent.ACTION_DIAL, "android.intent.action.MAIN", "android.media.action.IMAGE_CAPTURE"};
        try {
            if (index == 0) startActivity(new Intent(Intent.ACTION_DIAL));
            else if (index == 1) {
                Intent i = new Intent(Intent.ACTION_MAIN);
                i.addCategory(Intent.CATEGORY_APP_MESSAGING);
                startActivity(i);
            } else if (index == 2) startActivity(new Intent("android.media.action.IMAGE_CAPTURE"));
        } catch (Exception e) {
            Toast.makeText(this, "That app isn't available on this device.", Toast.LENGTH_SHORT).show();
        }
    }

    private void showDrawer(String filter) {
        drawerOpen = true;
        base("Apps");
        LinearLayout top = row();
        pad(top, 20, 12, 20, 10);
        TextView title = text("All apps", 25, ink, true);
        top.addView(title, new LinearLayout.LayoutParams(0, -2, 1));
        Button back = button("Home", Color.WHITE, accent);
        back.setOnClickListener(v -> showHome());
        top.addView(back);
        content.addView(top);
        EditText search = new EditText(this);
        search.setSingleLine(true);
        search.setHint("Find an app");
        search.setText(filter);
        search.setBackground(shape(Color.WHITE, 30));
        pad(search, 16, 3, 16, 3);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, 52);
        p.setMargins(20, 4, 20, 14);
        content.addView(search, p);
        ScrollView scroll = new ScrollView(this);
        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(4);
        grid.setPadding(8, 4, 8, 8);
        scroll.addView(grid);
        content.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));
        populateApps(grid, filter);
        search.addTextChangedListener(new android.text.TextWatcher() {
            public void beforeTextChanged(CharSequence s, int st, int count, int after) {}
            public void onTextChanged(CharSequence s, int st, int before, int count) {
                grid.removeAllViews();
                populateApps(grid, s.toString());
            }
            public void afterTextChanged(android.text.Editable e) {}
        });
    }

    private void populateApps(GridLayout grid, String filter) {
        PackageManager pm = getPackageManager();
        List<ApplicationInfo> apps = pm.getInstalledApplications(PackageManager.GET_META_DATA);
        Collections.sort(apps, (a,b) -> pm.getApplicationLabel(a).toString().compareToIgnoreCase(pm.getApplicationLabel(b).toString()));
        int count = 0;
        for (ApplicationInfo app : apps) {
            Intent launch = pm.getLaunchIntentForPackage(app.packageName);
            if (launch == null) continue;
            String label = pm.getApplicationLabel(app).toString();
            if (filter != null && !label.toLowerCase(Locale.ROOT).contains(filter.toLowerCase(Locale.ROOT))) continue;
            LinearLayout tile = column();
            tile.setGravity(Gravity.CENTER);
            pad(tile, 3, 7, 3, 10);
            TextView icon = text("", 24, accent, true);
            icon.setGravity(Gravity.CENTER);
            icon.setBackground(shape(Color.WHITE, 20));
            try { icon.setCompoundDrawablesWithIntrinsicBounds(null, pm.getApplicationIcon(app), null, null); } catch (Exception ignored) {}
            tile.addView(icon, new LinearLayout.LayoutParams(56, 56));
            TextView name = text(label, 11, ink, false);
            name.setGravity(Gravity.CENTER);
            name.setMaxLines(2);
            tile.addView(name);
            tile.setOnClickListener(v -> {
                try { startActivity(pm.getLaunchIntentForPackage(app.packageName)); }
                catch (Exception e) { Toast.makeText(this, "Couldn't open that app.", Toast.LENGTH_SHORT).show(); }
            });
            grid.addView(tile, new ViewGroup.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT));
            GridLayout.LayoutParams lp = (GridLayout.LayoutParams) tile.getLayoutParams();
            lp.width = getResources().getDisplayMetrics().widthPixels / 4 - 4;
            tile.setLayoutParams(lp);
            count++;
        }
        if (count == 0) {
            TextView empty = text("No matching apps found.", 15, muted, false);
            pad(empty, 24, 20, 24, 20);
            grid.addView(empty);
        }
    }

    private void showSettings() {
        base("Customize");
        LinearLayout panel = column();
        pad(panel, 22, 18, 22, 18);
        panel.setBackground(shape(Color.WHITE, 28));
        TextView title = text("NovaHome settings", 24, ink, true);
        panel.addView(title);
        TextView subtitle = text("Personalize your launcher.", 14, muted, false);
        pad(subtitle, 0, 4, 0, 18);
        panel.addView(subtitle);
        panel.addView(text("Accent color", 16, ink, true));
        LinearLayout colors = row();
        int[] colorsList = {Color.rgb(84,102,255), Color.rgb(0,150,136), Color.rgb(225,75,125), Color.rgb(239,145,45)};
        for (int c : colorsList) {
            View swatch = new View(this);
            swatch.setBackground(shape(c, 24));
            LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(48,48);
            cp.setMargins(0,12,12,18);
            colors.addView(swatch, cp);
            swatch.setOnClickListener(v -> { accent = c; showSettings(); });
        }
        panel.addView(colors);
        Button wallpaper = button("Open wallpaper settings", Color.rgb(236,238,255), accent);
        wallpaper.setOnClickListener(v -> {
            try { startActivity(new Intent(WallpaperManager.ACTION_CHANGE_LIVE_WALLPAPER)); }
            catch (Exception e) {
                try { startActivity(new Intent(Intent.ACTION_SET_WALLPAPER)); }
                catch (Exception ignored) { Toast.makeText(this, "Wallpaper settings aren't available.", Toast.LENGTH_SHORT).show(); }
            }
        });
        panel.addView(wallpaper);
        Button home = button("← Back to home", accent, Color.WHITE);
        LinearLayout.LayoutParams hp = new LinearLayout.LayoutParams(-1, 50);
        hp.setMargins(0,18,0,0);
        panel.addView(home, hp);
        home.setOnClickListener(v -> showHome());
        TextView note = text("Tip: set NovaHome as your Home app in Android Settings to use it as your default launcher.", 13, muted, false);
        pad(note, 2, 18, 2, 2);
        panel.addView(note);
        LinearLayout.LayoutParams pp = new LinearLayout.LayoutParams(-1, -2);
        pp.setMargins(18, 16, 18, 16);
        content.addView(panel, pp);
    }
}
