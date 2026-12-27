package com.github.catvod.spider.merge.OoOo0oO0o0OoOoO0oO;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Environment;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.github.catvod.spider.AwInit;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Call;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0o0o0OoOo0o0oO0oO {
    public static final Object O0oOo0OoOo0o0o0o0o = new Object();
    public static WeakReference OoO0oOoO0O0Oo0oO0o = new WeakReference(null);
    public AlertDialog O0O0o0OoOo0oO0oO0o;
    public final String O0OoO0OoOoOo0oO0oO;
    public final HashMap O0o0oOoOo0oOoO0o0O;
    public final File O0oOoOoO0O0O0O0o0O;
    public volatile boolean o0O0oO0O0oO0O0o0Oo;
    public ProgressBar o0OoO0o0Oo0o0o0OoO;
    public final WeakReference o0OoO0oO0oOoO0O0oO;
    public volatile boolean o0OoOoOo0O0OoOoOo0;
    public volatile Call o0o0o0OoOo0o0oO0oO;
    public final File o0o0o0oOoO0oOo0OoO;
    public TextView o0o0oO0o0O0O0OoOo0;
    public TextView oO0O0O0O0oOoO0O0Oo;
    public TextView oO0o0O0O0o0o0oOo0o;
    public final String oOo0Oo0oO0Oo0O0Oo0;
    public TextView oOoO0O0O0o0oOoOoO0;

    public o0o0o0OoOo0o0oO0oO(Activity activity, String str, String str2, Map map) {
        this.o0OoO0oO0oOoO0O0oO = new WeakReference(activity);
        String strOO0o0O0O0o0o0oOo0o = str == null ? com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22941), new byte[0]) : str.trim().replaceAll(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14750, new byte[]{28, 42, 28, 45, 28, 45, 28, 94, 28, 75, 28, 91, 28, 78, 28, 83, 28, 77, 28, 79, 28, 13, 28, 45, 28, 3, 28, 45, 28, 31, 28, 44, 28, 90}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32073), new byte[]{10, 113}));
        strOO0o0O0O0o0o0oOo0o = TextUtils.isEmpty(strOO0o0O0O0o0o0oOo0o) ? com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2180), new byte[]{-23, 106, -23, 97, -23, 121, -23, 96, -23, 98, -23, 97, -23, 111, -23, 106, -23, 32, -23, 104, -23, 103, -23, 98, -23, 107}) : strOO0o0O0O0o0o0oOo0o;
        this.oOo0Oo0oO0Oo0O0Oo0 = strOO0o0O0O0o0o0oOo0o;
        this.O0OoO0OoOoOo0oO0oO = str2;
        this.O0o0oOoOo0oOoO0o0O = map == null ? new HashMap() : new HashMap(map);
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        if (!externalStoragePublicDirectory.exists()) {
            externalStoragePublicDirectory.mkdirs();
        }
        this.O0oOoOoO0O0O0O0o0O = new File(externalStoragePublicDirectory, strOO0o0O0O0o0o0oOo0o);
        this.o0o0o0oOoO0oOo0OoO = new File(externalStoragePublicDirectory, com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{82, -12, 82, -65, 82, -73, 82, -82, 82, -80, 82, -77, 82, -77, 82, -68, 82, -74}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-29679), com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strOO0o0O0O0o0o0oOo0o)));
    }

    public static int O0o0oOoOo0oOoO0o0O(Activity activity, int i) {
        return activity == null ? i : (int) TypedValue.applyDimension(1, i, activity.getResources().getDisplayMetrics());
    }

    public final void O0O0o0OoOo0oO0oO0o() {
        Activity activity = (Activity) this.o0OoO0oO0oOoO0O0oO.get();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        LinearLayout linearLayout = new LinearLayout(activity);
        final int i = 1;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(O0o0oOoOo0oOoO0o0O(activity, 18), O0o0oOoOo0oOoO0o0O(activity, 14), O0o0oOoOo0oOoO0o0O(activity, 18), O0o0oOoOo0oOoO0o0O(activity, 12));
        linearLayout.setBackground(o0o0o0oOoO0oOo0OoO(-1, 24));
        TextView textView = new TextView(activity);
        this.oO0o0O0O0o0o0oOo0o = textView;
        textView.setTextColor(-14540254);
        this.oO0o0O0O0o0o0oOo0o.setTextSize(2, 17.0f);
        this.oO0o0O0O0o0o0oOo0o.setTypeface(Typeface.DEFAULT_BOLD);
        this.oO0o0O0O0o0o0oOo0o.setSingleLine(true);
        this.oO0o0O0O0o0o0oOo0o.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        linearLayout.addView(this.oO0o0O0O0o0o0oOo0o, new LinearLayout.LayoutParams(-1, -2));
        TextView textView2 = new TextView(activity);
        this.o0o0oO0o0O0O0OoOo0 = textView2;
        textView2.setTextColor(-10066330);
        this.o0o0oO0o0O0O0OoOo0.setTextSize(2, 14.0f);
        this.o0o0oO0o0O0O0OoOo0.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = O0o0oOoOo0oOoO0o0O(activity, 12);
        linearLayout.addView(this.o0o0oO0o0O0O0OoOo0, layoutParams);
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleHorizontal);
        this.o0OoO0o0Oo0o0o0OoO = progressBar;
        progressBar.setMax(100);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, O0o0oOoOo0oOoO0o0O(activity, 8));
        layoutParams2.topMargin = O0o0oOoOo0oOoO0o0O(activity, 10);
        layoutParams2.bottomMargin = O0o0oOoOo0oOoO0o0O(activity, 8);
        linearLayout.addView(this.o0OoO0o0Oo0o0o0OoO, layoutParams2);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        final int i2 = 0;
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(0, O0o0oOoOo0oOoO0o0O(activity, 8), 0, 0);
        int i3 = 4;
        this.oOoO0O0O0o0oOoOoO0 = o0OoO0oO0oOoO0O0oO(activity, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14626, new byte[]{45, 85, 19, 10}));
        this.oO0O0O0O0oOoO0O0Oo = o0OoO0oO0oOoO0O0oO(activity, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6306), new byte[]{-59, 16, -8, 66}));
        linearLayout2.addView(this.oOoO0O0O0o0oOoOoO0, new LinearLayout.LayoutParams(-2, -2));
        linearLayout2.addView(new View(activity), new LinearLayout.LayoutParams(0, 0, 1.0f));
        linearLayout2.addView(this.oO0O0O0O0oOoO0O0Oo, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        this.oOoO0O0O0o0oOoOoO0.setOnClickListener(new View.OnClickListener(this) { // from class: com.github.catvod.spider.merge.OoOo0oO0o0OoOoO0oO.oO0O0O0O0oOoO0O0Oo
            public final /* synthetic */ o0o0o0OoOo0o0oO0oO oOo0Oo0oO0Oo0O0Oo0;

            {
                this.oOo0Oo0oO0Oo0O0Oo0 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i2;
                o0o0o0OoOo0o0oO0oO o0o0o0oooo0o0oo0oo = this.oOo0Oo0oO0Oo0O0Oo0;
                switch (i4) {
                    case 0:
                        o0o0o0oooo0o0oo0oo.oOo0Oo0oO0Oo0O0Oo0();
                        break;
                    default:
                        AwInit.run(new oO0o0O0O0o0o0oOo0o(o0o0o0oooo0o0oo0oo, 2));
                        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.OoO0oO0O0oO0O0oO0o(o0o0o0oooo0o0oo0oo.O0oOoOoO0O0O0O0o0O);
                        break;
                }
            }
        });
        this.oO0O0O0O0oOoO0O0Oo.setOnClickListener(new View.OnClickListener(this) { // from class: com.github.catvod.spider.merge.OoOo0oO0o0OoOoO0oO.oO0O0O0O0oOoO0O0Oo
            public final /* synthetic */ o0o0o0OoOo0o0oO0oO oOo0Oo0oO0Oo0O0Oo0;

            {
                this.oOo0Oo0oO0Oo0O0Oo0 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i;
                o0o0o0OoOo0o0oO0oO o0o0o0oooo0o0oo0oo = this.oOo0Oo0oO0Oo0O0Oo0;
                switch (i4) {
                    case 0:
                        o0o0o0oooo0o0oo0oo.oOo0Oo0oO0Oo0O0Oo0();
                        break;
                    default:
                        AwInit.run(new oO0o0O0O0o0o0oOo0o(o0o0o0oooo0o0oo0oo, 2));
                        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.OoO0oO0O0oO0O0oO0o(o0o0o0oooo0o0oo0oo.O0oOoOoO0O0O0O0o0O);
                        break;
                }
            }
        });
        TextView textView3 = this.oOoO0O0O0o0oOoOoO0;
        final oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o = new oO0o0O0O0o0o0oOo0o(this, 3);
        textView3.setOnKeyListener(new View.OnKeyListener() { // from class: com.github.catvod.spider.merge.OoOo0oO0o0OoOoO0oO.o0OoO0o0Oo0o0o0OoO
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                if (i4 != 23 && i4 != 66 && i4 != 160) {
                    return false;
                }
                oo0o0o0o0o0o0ooo0o.run();
                return true;
            }
        });
        TextView textView4 = this.oO0O0O0O0oOoO0O0Oo;
        final oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o2 = new oO0o0O0O0o0o0oOo0o(this, i3);
        textView4.setOnKeyListener(new View.OnKeyListener() { // from class: com.github.catvod.spider.merge.OoOo0oO0o0OoOoO0oO.o0OoO0o0Oo0o0o0OoO
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                if (i4 != 23 && i4 != 66 && i4 != 160) {
                    return false;
                }
                oo0o0o0o0o0o0ooo0o2.run();
                return true;
            }
        });
        AlertDialog alertDialogCreate = builder.setView(linearLayout).create();
        this.O0O0o0OoOo0oO0oO0o = alertDialogCreate;
        alertDialogCreate.setCancelable(false);
        this.O0O0o0OoOo0oO0oO0o.setCanceledOnTouchOutside(false);
        this.O0O0o0OoOo0oO0oO0o.setOnKeyListener(new oOoO0O0O0o0oOoOoO0());
        int i4 = 5;
        this.O0O0o0OoOo0oO0oO0o.setOnDismissListener(new com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.o0OoO0o0Oo0o0o0OoO(i4, this));
        this.O0O0o0OoOo0oO0oO0o.show();
        if (this.O0O0o0OoOo0oO0oO0o.getWindow() != null) {
            this.O0O0o0OoOo0oO0oO0o.getWindow().setBackgroundDrawable(o0o0o0oOoO0oOo0OoO(0, 24));
            this.O0O0o0OoOo0oO0oO0o.getWindow().setSoftInputMode(48);
            this.O0O0o0OoOo0oO0oO0o.getWindow().setLayout((int) (activity.getResources().getDisplayMetrics().widthPixels * 0.8f), -2);
        }
        File file = this.O0oOoOoO0O0O0O0o0O;
        if (file.exists() && file.length() > 0) {
            O0oOoOoO0O0O0O0o0O();
            return;
        }
        this.o0OoOoOo0O0OoOoOo0 = false;
        this.oOoO0O0O0o0oOoOoO0.setText(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5679), new byte[]{-2, 72, -64, 22}));
        this.oO0o0O0O0o0o0oOo0o.setText(this.oOo0Oo0oO0Oo0O0Oo0 + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28655, new byte[]{115, -90, -111, -85, -63, 70}));
        this.o0OoO0o0Oo0o0o0OoO.setVisibility(0);
        this.o0OoO0o0Oo0o0o0OoO.setIndeterminate(false);
        this.oOoO0O0O0o0oOoOoO0.setVisibility(0);
        this.oO0O0O0O0oOoO0O0Oo.setVisibility(8);
        oO0o0O0O0o0o0oOo0o(0);
        TextView textView5 = this.oOoO0O0O0o0oOoOoO0;
        if (textView5 != null) {
            textView5.post(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O(i3, textView5));
        }
        this.o0O0oO0O0oO0O0o0Oo = false;
        this.o0OoOoOo0O0OoOoOo0 = false;
        if (this.o0o0o0oOoO0oOo0OoO.exists()) {
            this.o0o0o0oOoO0oOo0OoO.delete();
        }
        if (this.O0oOoOoO0O0O0O0o0O.exists() && this.O0oOoOoO0O0O0O0o0O.length() <= 0) {
            this.O0oOoOoO0O0O0O0o0O.delete();
        }
        AwInit.execute(new oO0o0O0O0o0o0oOo0o(this, i4));
    }

    public final void O0OoO0OoOoOo0oO0oO() {
        try {
            if (this.o0o0o0oOoO0oOo0OoO.exists()) {
                this.o0o0o0oOoO0oOo0OoO.delete();
            }
            if (this.o0OoOoOo0O0OoOoOo0 || !this.O0oOoOoO0O0O0O0o0O.exists() || this.O0oOoOoO0O0O0O0o0O.length() > 0) {
                return;
            }
            this.O0oOoOoO0O0O0O0o0O.delete();
        } catch (Exception unused) {
        }
    }

    public final void O0oOoOoO0O0O0O0o0O() {
        this.o0OoOoOo0O0OoOoOo0 = true;
        this.oO0o0O0O0o0o0oOo0o.setText(this.oOo0Oo0oO0Oo0O0Oo0 + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-624), new byte[]{58, 11, -75, 125, 70, -116, 108, -112}));
        this.o0o0oO0o0O0O0OoOo0.setText(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15918, new byte[]{-44, 45, 106, 62, 53, 55, 26, -90}));
        this.o0OoO0o0Oo0o0o0OoO.setVisibility(0);
        this.o0OoO0o0Oo0o0o0OoO.setIndeterminate(false);
        this.o0OoO0o0Oo0o0o0OoO.setProgress(100);
        int i = 4;
        this.oOoO0O0O0o0oOoOoO0.setText(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31738, new byte[]{113, 101, 124, -47}));
        this.oOoO0O0O0o0oOoOoO0.setVisibility(0);
        this.oO0O0O0O0oOoO0O0Oo.setVisibility(0);
        TextView textView = this.oO0O0O0O0oOoO0O0Oo;
        if (textView != null) {
            textView.post(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O(i, textView));
        }
    }

    public final TextView o0OoO0oO0oOoO0O0oO(Activity activity, String str) {
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextSize(2, 15.0f);
        textView.setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_focused}, new int[]{R.attr.state_selected}, new int[0]}, new int[]{-1, -1, -14540254}));
        textView.setGravity(17);
        textView.setMinWidth(O0o0oOoOo0oOoO0o0O(activity, 82));
        textView.setPadding(O0o0oOoOo0oOoO0o0O(activity, 16), O0o0oOoOo0oOoO0o0O(activity, 10), O0o0oOoOo0oOoO0o0O(activity, 16), O0o0oOoOo0oOoO0o0O(activity, 10));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_focused}, o0o0o0oOoO0oOo0OoO(-12940289, 14));
        stateListDrawable.addState(new int[]{R.attr.state_selected}, o0o0o0oOoO0oOo0OoO(-12940289, 14));
        stateListDrawable.addState(new int[0], o0o0o0oOoO0oOo0OoO(-1, 14));
        textView.setBackground(stateListDrawable);
        textView.setFocusable(true);
        textView.setClickable(true);
        textView.setOnFocusChangeListener(new com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.o0OoO0oO0oOoO0O0oO(4));
        return textView;
    }

    public final GradientDrawable o0o0o0oOoO0oOo0OoO(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(O0o0oOoOo0oOoO0o0O((Activity) this.o0OoO0oO0oOoO0O0oO.get(), i2));
        return gradientDrawable;
    }

    public final void oO0o0O0O0o0o0oOo0o(int i) {
        this.o0o0oO0o0O0O0OoOo0.setText(i + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5369), new byte[]{3, 104}));
        this.o0OoO0o0Oo0o0o0OoO.setProgress(i);
    }

    public final void oOo0Oo0oO0Oo0O0Oo0() {
        this.o0O0oO0O0oO0O0o0Oo = true;
        Call call = this.o0o0o0OoOo0o0oO0oO;
        if (call != null && !call.isCanceled()) {
            call.cancel();
        }
        O0OoO0OoOoOo0oO0oO();
        AwInit.run(new oO0o0O0O0o0o0oOo0o(this, 2));
    }
}
