package com.pvzeditor;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

/**
 * Native in-game editor panel host.
 * Call PvzEditorOverlay.attach(activity) from an Activity you own or are authorized to modify.
 * This UI is a scaffold: it does not patch game memory or rewrite proprietary asset containers.
 */
public final class PvzEditorOverlay {
    private static final int BG = Color.rgb(24, 35, 29);
    private static final int PANEL = Color.rgb(37, 54, 43);
    private static final int ACCENT = Color.rgb(143, 210, 91);
    private static String selectedPlant = "Peashooter";

    private PvzEditorOverlay() {}

    public static void attach(Activity activity) {
        if (activity == null || activity.isFinishing()) return;
        ViewGroup root = activity.findViewById(android.R.id.content);
        if (root == null || root.findViewWithTag("pvz_editor_fab") != null) return;

        Button fab = new Button(activity);
        fab.setTag("pvz_editor_fab");
        fab.setText("PVZ EDITOR");
        fab.setTextColor(Color.BLACK);
        fab.setTextSize(11);
        fab.setTypeface(Typeface.DEFAULT_BOLD);
        fab.setBackground(background(ACCENT, 48));
        fab.setOnClickListener(v -> showMenu(activity));

        ViewGroup.LayoutParams raw = new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        android.widget.FrameLayout.LayoutParams lp =
                new android.widget.FrameLayout.LayoutParams(raw);
        lp.gravity = Gravity.TOP | Gravity.END;
        lp.topMargin = dp(activity, 28);
        lp.rightMargin = dp(activity, 12);
        root.addView(fab, lp);
    }

    private static void showMenu(Activity activity) {
        LinearLayout panel = new LinearLayout(activity);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(dp(activity, 18), dp(activity, 16),
                dp(activity, 18), dp(activity, 16));
        panel.setBackground(background(BG, 18));

        TextView title = new TextView(activity);
        title.setText("PVZ EDITOR  •  v1.0");
        title.setTextColor(ACCENT);
        title.setTextSize(19);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        panel.addView(title);

        TextView subtitle = new TextView(activity);
        subtitle.setText("Plant Model Workspace");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(12);
        subtitle.setPadding(0, dp(activity, 4), 0, dp(activity, 14));
        panel.addView(subtitle);

        addAction(activity, panel, "Plant Editor", () -> showPlantPicker(activity));
        addAction(activity, panel, "Model Preview", () ->
                toast(activity, "Preview pipeline belum tersambung."));
        addAction(activity, panel, "Import Model", () ->
                toast(activity, "Import akan diaktifkan setelah format aset didukung."));
        addAction(activity, panel, "Apply Changes", () ->
                toast(activity, "Belum ada perubahan aset untuk diterapkan."));
        addAction(activity, panel, "Restore Original", () ->
                toast(activity, "Workspace dikosongkan; aset game tidak diubah."));

        new AlertDialog.Builder(activity)
                .setView(panel)
                .setNegativeButton("Close", (d, w) -> d.dismiss())
                .show();
    }

    private static void showPlantPicker(Activity activity) {
        String[] plants = {"Peashooter", "Sunflower", "Wall-nut", "Cherry Bomb"};
        new AlertDialog.Builder(activity)
                .setTitle("Select Plant")
                .setSingleChoiceItems(plants, 0, (dialog, which) -> {
                    selectedPlant = plants[which];
                    toast(activity, "Selected: " + selectedPlant);
                    dialog.dismiss();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private static void addAction(Activity a, LinearLayout parent,
                                  String label, Runnable action) {
        Button b = new Button(a);
        b.setText(label);
        b.setAllCaps(false);
        b.setTextColor(Color.WHITE);
        b.setTextSize(14);
        b.setBackground(background(PANEL, 12));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(a, 48));
        p.topMargin = dp(a, 7);
        parent.addView(b, p);
        b.setOnClickListener(v -> action.run());
    }

    private static GradientDrawable background(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    private static int dp(Activity a, int value) {
        return (int) (value * a.getResources().getDisplayMetrics().density + 0.5f);
    }

    private static void toast(Activity a, String message) {
        Toast.makeText(a, message, Toast.LENGTH_SHORT).show();
    }
}
