package com.mostafa.percentcalc;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.Gravity;
import android.widget.*;
import java.util.Locale;

public class MainActivity extends Activity {
    final boolean ar = Locale.getDefault().getLanguage().equals("ar");
    EditText[] f = new EditText[6];
    TextView[] r = new TextView[3];

    String t(String en, String a) { return ar ? a : en; }
    int dp(int v) { return (int) (v * getResources().getDisplayMetrics().density + 0.5f); }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setTitle(t("Percentage Calculator", "حاسبة النسبة المئوية"));
        ScrollView sv = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(16), dp(20), dp(16));
        sv.addView(root);
        section(root, 0, t("1) What is X% of Y?", "١) كام X% من Y؟"), t("X (%)", "X (%)"), t("Y", "Y"));
        section(root, 1, t("2) X is what % of Y?", "٢) X يمثل كام % من Y؟"), t("X", "X"), t("Y", "Y"));
        section(root, 2, t("3) Percent change", "٣) نسبة التغيير"), t("From", "من"), t("To", "إلى"));
        setContentView(sv);
    }

    void section(LinearLayout root, final int k, String title, String h1, String h2) {
        TextView tt = new TextView(this);
        tt.setText(title);
        tt.setTextSize(18);
        tt.setPadding(0, dp(16), 0, 0);
        root.addView(tt);
        LinearLayout row = new LinearLayout(this);
        TextWatcher w = new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int c, int d) { }
            public void onTextChanged(CharSequence s, int a, int c, int d) { }
            public void afterTextChanged(Editable s) { calc(); }
        };
        for (int i = 0; i < 2; i++) {
            EditText e = new EditText(this);
            e.setHint(i == 0 ? h1 : h2);
            e.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL | InputType.TYPE_NUMBER_FLAG_SIGNED);
            e.addTextChangedListener(w);
            f[k * 2 + i] = e;
            row.addView(e, new LinearLayout.LayoutParams(0, -2, 1));
        }
        root.addView(row);
        r[k] = new TextView(this);
        r[k].setTextSize(22);
        r[k].setGravity(Gravity.CENTER);
        root.addView(r[k]);
    }

    Double val(EditText e) {
        try { return Double.valueOf(e.getText().toString().trim()); } catch (Exception ex) { return null; }
    }

    String n(double v) {
        String s = String.format(Locale.US, "%.4f", v);
        s = s.replaceAll("0+$", "").replaceAll("\\.$", "");
        return s;
    }

    void calc() {
        for (int i = 0; i < 6; i++) if (f[i] == null) return;
        Double x = val(f[0]), y = val(f[1]);
        r[0].setText(x != null && y != null ? n(x * y / 100.0) : "");
        x = val(f[2]); y = val(f[3]);
        if (x != null && y != null) r[1].setText(y == 0 ? t("Y cannot be 0", "Y مينفعش تكون ٠") : n(x / y * 100.0) + "%");
        else r[1].setText("");
        x = val(f[4]); y = val(f[5]);
        if (x != null && y != null) {
            if (x == 0) r[2].setText(t("'From' cannot be 0", "'من' مينفعش تكون ٠"));
            else {
                double c = (y - x) / Math.abs(x) * 100.0;
                r[2].setText((c >= 0 ? t("Increase: +", "زيادة: +") : t("Decrease: ", "نقص: ")) + n(c) + "%");
            }
        } else r[2].setText("");
    }
}
