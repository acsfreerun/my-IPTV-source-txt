package com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.text.format.Formatter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.github.catvod.spider.AwInit;
import java.io.File;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class OoO0oOoO0O0Oo0oO0o {
    public static WeakReference oO0o0O0O0o0o0oOo0o;
    public final boolean O0OoO0OoOoOo0oO0oO;
    public final boolean O0o0oOoOo0oOoO0o0O;
    public final Activity o0OoO0oO0oOoO0O0oO;
    public AlertDialog o0o0o0oOoO0oOo0OoO;
    public final com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O oOo0Oo0oO0Oo0O0Oo0;
    public final Handler O0oOoOoO0O0O0O0o0O = new Handler(Looper.getMainLooper());
    public final O0oOo0OoOo0o0o0o0o O0O0o0OoOo0oO0oO0o = new O0oOo0OoOo0o0o0o0o(this);

    public OoO0oOoO0O0Oo0oO0o(Activity activity, boolean z, boolean z2) {
        this.o0OoO0oO0oOoO0O0oO = activity;
        this.O0OoO0OoOoOo0oO0oO = z;
        this.O0o0oOoOo0oOoO0o0O = z2;
        this.oOo0Oo0oO0Oo0O0Oo0 = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O(activity, -11890462);
    }

    public static void O0OoO0OoOoOo0oO0oO(Activity activity, boolean z, boolean z2) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        WeakReference weakReference = oO0o0O0O0o0o0oOo0o;
        OoO0oOoO0O0Oo0oO0o ooO0oOoO0O0Oo0oO0o = weakReference == null ? null : (OoO0oOoO0O0Oo0oO0o) weakReference.get();
        if (ooO0oOoO0O0Oo0oO0o != null) {
            ooO0oOoO0O0Oo0oO0o.o0OoO0oO0oOoO0O0oO();
        }
        OoO0oOoO0O0Oo0oO0o ooO0oOoO0O0Oo0oO0o2 = new OoO0oOoO0O0Oo0oO0o(activity, z, z2);
        oO0o0O0O0o0o0oOo0o = new WeakReference(ooO0oOoO0O0Oo0oO0o2);
        Activity activity2 = ooO0oOoO0O0Oo0oO0o2.o0OoO0oO0oOoO0O0oO;
        TextView textView = new TextView(activity2);
        textView.setText(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 198, new byte[]{26, -117, 29, 23, -25, -19, -11, 90}));
        TextView textView2 = new TextView(activity2);
        textView2.setText(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27365, new byte[]{-34, 26, -34, 40, -9, -94, -34, -95, -21, 13}));
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = ooO0oOoO0O0Oo0oO0o2.oOo0Oo0oO0Oo0O0Oo0;
        LinearLayout linearLayoutOoO0oOoO0O0Oo0oO0o = o0o0oOoOo0oOoO0o0O.OoO0oOoO0O0Oo0oO0o(textView, textView2, null);
        LinearLayout linearLayoutO0Oo0o0O0o0o0o0O0o = o0o0oOoOo0oOoO0o0O.o0Oo0o0O0o0o0o0O0o();
        linearLayoutO0Oo0o0O0o0o0o0O0o.addView(ooO0oOoO0O0Oo0oO0o2.oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20560), new byte[]{79, -57, 77, -30, 84, -120, 84, -69}), oOoO0O0O0o0oOoOoO0.oOo0Oo0oO0Oo0O0Oo0(), null));
        linearLayoutO0Oo0o0O0o0o0o0O0o.addView(ooO0oOoO0O0Oo0oO0o2.oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11258), new byte[]{-85, -83, -84, 48, 78, 94, 123, 113}), oOoO0O0O0o0oOoOoO0.O0oOo0OoOo0o0o0o0o() ? com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9110, new byte[]{98, -114, -79, 33}) : com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 5261, new byte[]{-30, 37, -15, 122, 120, -41}), null));
        if (oOoO0O0O0o0oOoOoO0.O0oOo0OoOo0o0o0o0o()) {
            String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5275, new byte[]{70, 108, 115, -63, 83, -43, 65, 99});
            boolean z3 = ooO0oOoO0O0Oo0oO0o2.O0o0oOoOo0oOoO0o0O;
            linearLayoutO0Oo0o0O0o0o0o0O0o.addView(ooO0oOoO0O0Oo0oO0o2.O0o0oOoOo0oOoO0o0O(strO0o0oO0o0O0O0OoOo0, z3 ? com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6095, new byte[]{-112, 51, -112, 50}) : com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-20843), new byte[]{98, 27, 98, 18, 98, 18}), z3 ? -11225255 : -1551281, new com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO(11)));
        } else {
            String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19092), new byte[]{-20, -105, -39, 59, -7, 44, -21, -101});
            boolean z4 = ooO0oOoO0O0Oo0oO0o2.O0OoO0OoOoOo0oO0oO;
            linearLayoutO0Oo0o0O0o0o0o0O0o.addView(ooO0oOoO0O0Oo0oO0o2.O0o0oOoOo0oOoO0o0O(strOO0o0o0O0O0oOoOo0o, z4 ? com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21449, new byte[]{5, -48, 2, -108, -127, 46}) : com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13632, new byte[]{-84, -27, -84, -30, -84, -7, -84, -26}), z4 ? -11225255 : -1551281, new com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO(11)));
        }
        linearLayoutO0Oo0o0O0o0o0o0O0o.addView(ooO0oOoO0O0Oo0oO0o2.oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14343, new byte[]{82, -87, 103, 4, 79, 73, 102, 68}), oOoO0O0O0o0oOoOoO0.oOoO0O0O0o0oOoOoO0(), null));
        linearLayoutO0Oo0o0O0o0o0o0O0o.addView(ooO0oOoO0O0Oo0oO0o2.oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11601, new byte[]{-6, 54, -28, -34, -116, -6, -116, -120, -116, -104, -116, -106}), String.valueOf(AwInit.getTargetSdkVersion()), null));
        linearLayoutO0Oo0o0O0o0o0o0O0o.addView(ooO0oOoO0O0Oo0oO0o2.oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18528), new byte[]{110, -7, 84, -54, 84, 30, 90, 108}), O0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O().oO0o0O0O0o0o0oOo0o() ? com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-16923), new byte[]{-2, 41, 2, -16, 119, 94}) : com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10385, new byte[]{-65, 6, 34, 103, 105, 102}), new com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO(12)));
        File file = new File(AwInit.context().getFilesDir(), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-27504), new byte[]{82, 85, 82, 83, 82, 76, 82, 65, 82, 64, 82, 74, 82, 11, 82, 73, 82, 74, 82, 66}));
        LinearLayout linearLayoutOOo0Oo0oO0Oo0O0Oo0 = ooO0oOoO0O0Oo0oO0o2.oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15899), new byte[]{-8, -29, -72, -120, -126, 36, -84, 55}), file.exists() ? Formatter.formatShortFileSize(activity2, file.length()) : com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30990), new byte[]{-85, -6, -43, -59, -22, -80}), null);
        int i = 0;
        linearLayoutOOo0Oo0oO0Oo0O0Oo0.setOnClickListener(new o0o0o0OoOo0o0oO0oO(i));
        linearLayoutO0Oo0o0O0o0o0o0O0o.addView(linearLayoutOOo0Oo0oO0Oo0O0Oo0);
        TextView textViewO0OoO0OoOoOo0oO0oO = o0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO();
        textViewO0OoO0OoOoOo0oO0oO.setText(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6902), new byte[]{117, 125, 86, -120}));
        textViewO0OoO0OoOoOo0oO0oO.setOnClickListener(new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO(2, ooO0oOoO0O0Oo0oO0o2));
        textViewO0OoO0OoOoOo0oO0oO.setOnFocusChangeListener(new com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.o0OoO0oO0oOoO0O0oO(0));
        ooO0oOoO0O0Oo0oO0o2.o0o0o0oOoO0oOo0OoO = o0o0oOoOo0oOoO0o0O.o0o0o0OoOo0o0oO0oO(o0o0oOoOo0oOoO0o0O.oO0OoOoO0o0Oo0Oo0o(linearLayoutOoO0oOoO0O0Oo0oO0o, linearLayoutO0Oo0o0O0o0o0o0O0o, o0o0oOoOo0oOoO0o0O.O0oOo0OoOo0o0o0o0o(null, textViewO0OoO0OoOoOo0oO0oO)), new o0OoO0o0Oo0o0o0OoO(i, ooO0oOoO0O0Oo0oO0o2), false);
        ooO0oOoO0O0Oo0oO0o2.O0oOoOoO0O0O0O0o0O.post(ooO0oOoO0O0Oo0oO0o2.O0O0o0OoOo0oO0oO0o);
    }

    public final LinearLayout O0o0oOoOo0oOoO0o0O(String str, String str2, int i, com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.oOo0Oo0oO0Oo0O0Oo0;
        TextView textViewO0OoO0oO0oOoO0O0oO = o0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO();
        textViewO0OoO0oO0oOoO0O0oO.setText(str2);
        textViewO0OoO0oO0oOoO0O0oO.setText(str2);
        textViewO0OoO0oO0oOoO0O0oO.setBackground(o0o0oOoOo0oOoO0o0O.O0oOoO0O0Oo0OoOo0o(i, 999));
        LinearLayout linearLayoutOO0o0o0O0O0oOoOo0o = o0o0oOoOo0oOoO0o0O.oO0o0o0O0O0oOoOo0o(true, false);
        TextView textView = new TextView(this.o0OoO0oO0oOoO0O0oO);
        textView.setText(str);
        textView.setTextColor(-7631989);
        textView.setTextSize(2, 14.0f);
        linearLayoutOO0o0o0O0O0oOoOo0o.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayoutOO0o0o0O0O0oOoOo0o.addView(textViewO0OoO0oO0oOoO0O0oO, new LinearLayout.LayoutParams(-2, -2));
        o0ooo0oo0oooo0o0oo.o0OoO0oO0oOoO0O0oO(textViewO0OoO0oO0oOoO0O0oO);
        return linearLayoutOO0o0o0O0O0oOoOo0o;
    }

    public final void o0OoO0oO0oOoO0O0oO() {
        AlertDialog alertDialog = this.o0o0o0oOoO0oOo0OoO;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.o0o0o0oOoO0oOo0OoO.dismiss();
        }
        this.o0o0o0oOoO0oOo0OoO = null;
        this.O0oOoOoO0O0O0O0o0O.removeCallbacks(this.O0O0o0OoOo0oO0oO0o);
        WeakReference weakReference = oO0o0O0O0o0o0oOo0o;
        if (weakReference == null || weakReference.get() != this) {
            return;
        }
        oO0o0O0O0o0o0oOo0o = null;
    }

    public final LinearLayout oOo0Oo0oO0Oo0O0Oo0(String str, String str2, com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo) {
        int i = 0;
        LinearLayout linearLayoutOO0o0o0O0O0oOoOo0o = this.oOo0Oo0oO0Oo0O0Oo0.oO0o0o0O0O0oOoOo0o(true, false);
        Activity activity = this.o0OoO0oO0oOoO0O0oO;
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(-7631989);
        textView.setTextSize(2, 14.0f);
        linearLayoutOO0o0o0O0O0oOoOo0o.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView2 = new TextView(activity);
        textView2.setText(str2);
        textView2.setTextColor(-14540254);
        textView2.setTextSize(2, 14.0f);
        textView2.setTypeface(Typeface.DEFAULT_BOLD);
        linearLayoutOO0o0o0O0O0oOoOo0o.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
        if (o0ooo0oo0oooo0o0oo != null) {
            linearLayoutOO0o0o0O0O0oOoOo0o.setOnClickListener(new o0O0oO0O0oO0O0o0Oo(o0ooo0oo0oooo0o0oo, textView2, i));
        }
        return linearLayoutOO0o0o0O0O0oOoOo0o;
    }
}
