
package com.example.batangasconnectai;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    SharedPreferences prefs;
    String currentEmail = "";

    LinearLayout root, content;

    int navy = Color.rgb(13, 40, 75);
    int blue = Color.rgb(25, 105, 180);
    int teal = Color.rgb(0, 170, 160);
    int white = Color.WHITE;
    int dark = Color.rgb(30, 48, 68);
    int pale = Color.rgb(243, 248, 252);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(navy);
        getWindow().setNavigationBarColor(navy);

        prefs = getSharedPreferences("BatangasUsers", MODE_PRIVATE);
        currentEmail = prefs.getString("loggedIn", "");

        loadingScreen();
    }

    // LOADING SCREEN
    private void loadingScreen() {

        LinearLayout screen = new LinearLayout(this);
        screen.setOrientation(LinearLayout.VERTICAL);
        screen.setGravity(Gravity.CENTER);
        screen.setPadding(dp(30), dp(30), dp(30), dp(30));
        screen.setBackground(gradient(navy, teal, 0));

        TextView logo = text("BC", 55, white, true);
        logo.setGravity(Gravity.CENTER);
        logo.setBackground(bg(Color.argb(45, 255, 255, 255), 35));

        LinearLayout.LayoutParams logoParams =
                new LinearLayout.LayoutParams(dp(125), dp(125));
        logoParams.gravity = Gravity.CENTER;
        screen.addView(logo, logoParams);

        addSpaceTo(screen, 25);

        TextView title = text("BATANGASCONNECT", 26, white, true);
        title.setGravity(Gravity.CENTER);
        screen.addView(title);

        TextView ai = text("A I", 19, white, true);
        ai.setGravity(Gravity.CENTER);
        screen.addView(ai);

        addSpaceTo(screen, 15);

        TextView tagline = text(
                "Discover. Explore. Experience Batangas.",
                14, white, false);
        tagline.setGravity(Gravity.CENTER);
        screen.addView(tagline);

        addSpaceTo(screen, 45);

        ProgressBar progress = new ProgressBar(this);
        progress.setIndeterminate(true);

        LinearLayout.LayoutParams progressParams =
                new LinearLayout.LayoutParams(dp(45), dp(45));
        progressParams.gravity = Gravity.CENTER;
        screen.addView(progress, progressParams);

        addSpaceTo(screen, 15);

        TextView loading = text("Preparing your adventure...",
                13, white, false);
        loading.setGravity(Gravity.CENTER);
        screen.addView(loading);

        setContentView(screen);

        new Handler().postDelayed(() -> {
            if (isFinishing()) return;

            if (currentEmail.isEmpty()) {
                login();
            } else {
                home();
            }
        }, 2200);
    }

    private void addSpaceTo(LinearLayout parent, int height) {
        View space = new View(this);
        parent.addView(space,
                new LinearLayout.LayoutParams(1, dp(height)));
    }

    private int dp(float value) {
        return (int) (value * getResources()
                .getDisplayMetrics().density + 0.5f);
    }

    private GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        return d;
    }

    private GradientDrawable gradient(int first, int second, int radius) {
        GradientDrawable d = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{first, second});
        d.setCornerRadius(dp(radius));
        return d;
    }

    private TextView text(String value, int size,
                          int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);

        if (bold) {
            t.setTypeface(null, Typeface.BOLD);
        }

        return t;
    }

    private void startScreen(String title) {

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(pale);

        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(22), dp(25), dp(22), dp(30));
        content.setBackgroundColor(pale);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(content);

        root.addView(scroll,
                new LinearLayout.LayoutParams(-1, 0, 1));

        setContentView(root);
    }

    private void addSpace(int height) {
        View space = new View(this);
        content.addView(space,
                new LinearLayout.LayoutParams(1, dp(height)));
    }

    private void heading(String title, String subtitle) {

        TextView t = text(title, 25, navy, true);
        content.addView(t);

        TextView s = text(subtitle, 14, Color.GRAY, false);

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = dp(5);
        content.addView(s, p);
    }

    private EditText field(String hint, boolean password) {

        EditText e = new EditText(this);
        e.setHint(hint);
        e.setTextColor(dark);
        e.setHintTextColor(Color.GRAY);
        e.setTextSize(16);
        e.setSingleLine(true);
        e.setPadding(dp(18), dp(10), dp(18), dp(10));

        GradientDrawable border = bg(white, 15);
        border.setStroke(dp(1), Color.rgb(210, 225, 238));
        e.setBackground(border);

        if (password) {
            e.setInputType(InputType.TYPE_CLASS_TEXT |
                    InputType.TYPE_TEXT_VARIATION_PASSWORD);
        } else if (hint.toLowerCase().contains("email")) {
            e.setInputType(InputType.TYPE_CLASS_TEXT |
                    InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        }

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, dp(58));
        p.topMargin = dp(8);
        p.bottomMargin = dp(8);

        content.addView(e, p);
        return e;
    }

    private void addButton(String label, Runnable action) {

        TextView button = text(label, 16, white, true);
        button.setGravity(Gravity.CENTER);
        button.setBackground(gradient(blue, teal, 16));
        button.setElevation(dp(4));

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, dp(58));
        p.topMargin = dp(10);
        p.bottomMargin = dp(10);

        content.addView(button, p);
        button.setOnClickListener(v -> action.run());
    }

    private void addLink(String label, Runnable action) {

        TextView link = text(label, 15, blue, true);
        link.setGravity(Gravity.CENTER);
        link.setPadding(dp(10), dp(15), dp(10), dp(15));

        content.addView(link);
        link.setOnClickListener(v -> action.run());
    }

    private void card(String emoji, String title,
                      String description, int color,
                      Runnable action) {

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(18), dp(17), dp(18), dp(17));
        box.setBackground(gradient(color, navy, 20));
        box.setElevation(dp(4));

        TextView icon = text(emoji, 35, white, false);
        box.addView(icon);

        TextView name = text(title, 20, white, true);
        LinearLayout.LayoutParams np =
                new LinearLayout.LayoutParams(-1, -2);
        np.topMargin = dp(8);
        box.addView(name, np);

        TextView desc = text(description, 14,
                Color.rgb(225, 240, 250), false);
        LinearLayout.LayoutParams dp =
                new LinearLayout.LayoutParams(-1, -2);
        dp.topMargin = dp(5);
        box.addView(desc, dp);

        TextView more = text("Explore destination  →",
                14, white, true);
        LinearLayout.LayoutParams mp =
                new LinearLayout.LayoutParams(-1, -2);
        mp.topMargin = dp(13);
        box.addView(more, mp);

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = dp(10);
        p.bottomMargin = dp(5);

        content.addView(box, p);
        box.setOnClickListener(v -> action.run());
    }

    private void navBar(String selected) {

        LinearLayout nav = new LinearLayout(this);
        nav.setGravity(Gravity.CENTER);
        nav.setBackgroundColor(white);
        nav.setElevation(dp(8));

        String[] labels = {
                "⌂\nHome",
                "⌕\nExplore",
                "♙\nProfile"
        };

        for (String label : labels) {

            TextView item = text(label, 13, Color.GRAY, true);
            item.setGravity(Gravity.CENTER);
            item.setPadding(dp(10), dp(8), dp(10), dp(8));

            String key = label.substring(label.indexOf("\n") + 1);

            item.setTextColor(
                    key.equals(selected) ? teal : Color.GRAY);

            nav.addView(item,
                    new LinearLayout.LayoutParams(0, dp(60), 1));

            item.setOnClickListener(v -> {
                if (key.equals("Home")) home();
                if (key.equals("Explore")) explore();
                if (key.equals("Profile")) profile();
            });
        }

        root.addView(nav);
    }

    // LOGIN
    private void login() {

        startScreen("Login");
        addSpace(40);

        TextView logo = text("BATANGASCONNECT", 27, navy, true);
        logo.setGravity(Gravity.CENTER);
        content.addView(logo);

        TextView ai = text("A  I", 18, teal, true);
        ai.setGravity(Gravity.CENTER);
        content.addView(ai);

        addSpace(35);

        heading("Welcome back!",
                "Log in and discover beautiful Batangas.");

        addSpace(15);

        EditText email = field("Email address", false);
        EditText password = field("Password", true);

        addSpace(10);

        addButton("LOG IN", () -> {

            String e = email.getText().toString()
                    .trim().toLowerCase();
            String p = password.getText().toString();

            if (e.isEmpty() || p.isEmpty()) {
                msg("Please fill in all fields.");
            } else if (prefs.getString("user_" + e, "").equals(p)) {
                currentEmail = e;
                prefs.edit().putString("loggedIn", e).apply();
                home();
            } else {
                msg("Incorrect email or password.");
            }
        });

        addSpace(10);
        addLink("New here? Create an account", this::register);
    }

    // REGISTRATION
    private void register() {

        startScreen("Create Account");
        addSpace(30);

        heading("Join BatangasConnect AI",
                "Create an account to start exploring.");

        addSpace(20);

        EditText name = field("Full name", false);
        EditText email = field("Email address", false);
        EditText password = field("Password (minimum 6 characters)", true);

        addSpace(10);

        addButton("CREATE ACCOUNT", () -> {

            String n = name.getText().toString().trim();
            String e = email.getText().toString()
                    .trim().toLowerCase();
            String p = password.getText().toString();

            if (n.isEmpty() || e.isEmpty() || p.isEmpty()) {
                msg("Please complete all fields.");
                return;
            }

            if (!e.contains("@") || !e.contains(".")) {
                msg("Enter a valid email address.");
                return;
            }

            if (p.length() < 6) {
                msg("Password must be at least 6 characters.");
                return;
            }

            if (prefs.contains("user_" + e)) {
                msg("Account already exists.");
                return;
            }

            prefs.edit()
                    .putString("user_" + e, p)
                    .putString("name_" + e, n)
                    .apply();

            msg("Account created successfully!");
            login();
        });

        addButton("BACK TO LOGIN", this::login);
    }

    // HOME DASHBOARD
    private void home() {

        startScreen("Home");

        String name = prefs.getString(
                "name_" + currentEmail, "Traveler");

        LinearLayout hero = new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setPadding(dp(20), dp(23), dp(20), dp(23));
        hero.setBackground(gradient(navy, teal, 22));

        hero.addView(text("BATANGASCONNECT AI",
                14, Color.WHITE, true));

        TextView welcome = text("Hello, " + name + "! 👋",
                25, white, true);

        LinearLayout.LayoutParams wp =
                new LinearLayout.LayoutParams(-1, -2);
        wp.topMargin = dp(15);
        hero.addView(welcome, wp);

        TextView tagline = text(
                "Your journey to beautiful Batangas starts here.",
                14, white, false);

        LinearLayout.LayoutParams tp =
                new LinearLayout.LayoutParams(-1, -2);
        tp.topMargin = dp(8);
        hero.addView(tagline, tp);

        content.addView(hero);

        addSpace(20);

        heading("Explore Batangas",
                "Discover amazing places to visit.");

        card("🌋", "Taal Volcano",
                "Experience a famous natural landmark.",
                blue, () -> destination("Taal Volcano",
                        "A famous natural landmark in Batangas."));

        card("🏖️", "Anilao Beach",
                "Discover diving spots and beautiful sea views.",
                teal, () -> destination("Anilao Beach",
                        "A popular destination for diving and snorkeling."));

        card("🌊", "Laiya Beach",
                "Enjoy relaxing beaches and coastal resorts.",
                blue, () -> destination("Laiya Beach",
                        "A popular beach destination in San Juan."));

        card("⛵", "Nasugbu",
                "Explore scenic coastlines and seaside attractions.",
                teal, () -> destination("Nasugbu",
                        "Discover the beautiful coast of Nasugbu."));

        card("🏝️", "Fortune Island",
                "See the famous Greek-inspired ruins by the sea.",
                blue, () -> destination("Fortune Island",
                        "An island known for its iconic ruins and clear waters."));

        addButton("ABOUT BATANGAS", this::about);
        addButton("SETTINGS", this::settings);

        navBar("Home");
    }

    // EXPLORE
    private void explore() {

        startScreen("Explore");

        heading("Find your next adventure",
                "Choose a destination in Batangas.");

        card("🌋", "Taal Volcano", "Natural landmark",
                blue, () -> destination("Taal Volcano",
                        "A famous natural landmark in Batangas."));

        card("🏖️", "Anilao Beach", "Diving and snorkeling",
                teal, () -> destination("Anilao Beach",
                        "A popular destination for diving and snorkeling."));

        card("🌊", "Laiya Beach", "Beach and resorts",
                blue, () -> destination("Laiya Beach",
                        "A popular beach destination in San Juan."));

        card("⛵", "Nasugbu", "Coastal attractions",
                teal, () -> destination("Nasugbu",
                        "Discover the beautiful coast of Nasugbu."));

        card("🏝️", "Fortune Island", "Island adventure",
                blue, () -> destination("Fortune Island",
                        "An island known for its iconic ruins and clear waters."));

        navBar("Explore");
    }

    // DESTINATION DETAILS
    private void destination(String title, String description) {

        startScreen(title);

        addSpace(15);
        heading(title, "DISCOVER BATANGAS");

        addSpace(15);
        card("📍", title, description, blue, () -> {});

        addSpace(10);
        heading("Why visit?", "Experience something memorable.");

        TextView details = text(description, 16, dark, false);
        details.setPadding(0, dp(15), 0, dp(15));
        content.addView(details);

        addButton("BACK TO EXPLORE", this::explore);
        addButton("BACK HOME", this::home);
    }

    // PROFILE
    private void profile() {

        startScreen("My Profile");

        String name = prefs.getString(
                "name_" + currentEmail, "Traveler");

        addSpace(20);

        TextView avatar = text("👤", 55, navy, false);
        avatar.setGravity(Gravity.CENTER);
        content.addView(avatar);

        TextView n = text(name, 23, navy, true);
        n.setGravity(Gravity.CENTER);
        content.addView(n);

        TextView e = text(currentEmail, 14, Color.GRAY, false);
        e.setGravity(Gravity.CENTER);
        content.addView(e);

        addSpace(25);

        addButton("ABOUT BATANGAS", this::about);
        addButton("SETTINGS", this::settings);

        addButton("LOG OUT", () -> {
            prefs.edit().remove("loggedIn").apply();
            currentEmail = "";
            login();
        });

        navBar("Profile");
    }

    // ABOUT
    private void about() {

        startScreen("About Batangas");

        heading("Welcome to Batangas!",
                "A province full of culture and adventure.");

        addSpace(15);

        TextView info = text(
                "Batangas is known for its beautiful beaches, " +
                        "mountains, historical places, local food, " +
                        "and rich culture.",
                17, dark, false);

        content.addView(info);

        addButton("BACK HOME", this::home);
    }

    // SETTINGS
    private void settings() {

        startScreen("Settings");

        heading("Application Settings",
                "Manage your app information.");

        addSpace(15);

        TextView info = text(
                "Application: BatangasConnect AI\n\n" +
                        "Version: 1.0\n\n" +
                        "Account: " + currentEmail,
                16, dark, false);

        content.addView(info);

        addButton("BACK TO PROFILE", this::profile);
    }

    private void msg(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
