package com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.o0O0oO0O0oO0O0o0Oo;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0o0oOoOo0oOoO0o0O {
    public int O0OoO0OoOoOo0oO0oO;
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final Object oOo0Oo0oO0Oo0O0Oo0;

    public O0o0oOoOo0oOoO0o0O(String str) {
        this.o0OoO0oO0oOoO0O0oO = 1;
        this.O0OoO0OoOoOo0oO0oO = 0;
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(str);
        this.oOo0Oo0oO0Oo0O0Oo0 = str;
    }

    public static String oO0oO0oO0O0Oo0OoO0(String str) {
        StringBuilder sbOOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0();
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i = 0;
        char c = 0;
        while (i < length) {
            char c2 = charArray[i];
            if (c2 != '\\') {
                sbOOo0Oo0oO0Oo0O0Oo0.append(c2);
            } else if (c == '\\') {
                sbOOo0Oo0oO0Oo0O0Oo0.append(c2);
            }
            i++;
            c = c2;
        }
        return com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(sbOOo0Oo0oO0Oo0O0Oo0);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0073 A[LOOP:0: B:3:0x0009->B:45:0x0073, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0055 A[EDGE_INSN: B:47:0x0055->B:38:0x0055 BREAK  A[LOOP:0: B:3:0x0009->B:45:0x0073], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String O0O0o0OoOo0oO0oO0o(char r12, char r13) {
        /*
            r11 = this;
            r0 = -1
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = -1
            r6 = -1
            r7 = 0
            r8 = 0
        L9:
            boolean r9 = r11.oO0o0O0oOoOoO0OoOo()
            if (r9 == 0) goto L10
            goto L55
        L10:
            char r9 = r11.o0o0oO0o0O0O0OoOo0()
            r10 = 92
            if (r2 == r10) goto L42
            r10 = 39
            if (r9 != r10) goto L23
            if (r9 == r12) goto L23
            if (r3 != 0) goto L23
            r4 = r4 ^ 1
            goto L2d
        L23:
            r10 = 34
            if (r9 != r10) goto L2d
            if (r9 == r12) goto L2d
            if (r4 != 0) goto L2d
            r3 = r3 ^ 1
        L2d:
            if (r4 != 0) goto L53
            if (r3 != 0) goto L53
            if (r8 == 0) goto L34
            goto L53
        L34:
            if (r9 != r12) goto L3d
            int r7 = r7 + 1
            if (r5 != r0) goto L4d
            int r5 = r11.O0OoO0OoOoOo0oO0oO
            goto L4d
        L3d:
            if (r9 != r13) goto L4d
            int r7 = r7 + (-1)
            goto L4d
        L42:
            r10 = 81
            if (r9 != r10) goto L48
            r8 = 1
            goto L4d
        L48:
            r10 = 69
            if (r9 != r10) goto L4d
            r8 = 0
        L4d:
            if (r7 <= 0) goto L53
            if (r2 == 0) goto L53
            int r6 = r11.O0OoO0OoOoOo0oO0oO
        L53:
            if (r7 > 0) goto L73
        L55:
            if (r6 < 0) goto L60
            java.lang.Object r12 = r11.oOo0Oo0oO0Oo0O0Oo0
            java.lang.String r12 = (java.lang.String) r12
            java.lang.String r12 = r12.substring(r5, r6)
            goto L62
        L60:
            java.lang.String r12 = ""
        L62:
            if (r7 > 0) goto L65
            return r12
        L65:
            java.lang.String r13 = "Did not find balanced marker at '"
            java.lang.String r0 = "'"
            java.lang.String r12 = com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoOoOo0O0OoOoOo0(r13, r12, r0)
            com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.O0OoO0OoOoOo0oO0oO r13 = new com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.O0OoO0OoOoOo0oO0oO
            r13.<init>(r12)
            throw r13
        L73:
            r2 = r9
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O.O0O0o0OoOo0oO0oO0o(char, char):java.lang.String");
    }

    public TextView O0OoO0OoOoOo0oO0oO() {
        TextView textView = new TextView((Activity) this.oOo0Oo0oO0Oo0O0Oo0);
        textView.setTextSize(2, 16.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_focused}, new int[]{R.attr.state_selected}, new int[0]}, new int[]{-1, -1, -14540254}));
        textView.setGravity(17);
        textView.setMinWidth(oO0oO0oOo0oO0oO0Oo(64));
        textView.setMinHeight(oO0oO0oOo0oO0oO0Oo(30));
        textView.setPadding(oO0oO0oOo0oO0oO0Oo(10), 0, oO0oO0oOo0oO0oO0Oo(10), 0);
        textView.setBackground(o0O0oO0O0oO0O0o0Oo(0, this.O0OoO0OoOoOo0oO0oO, 6));
        textView.setFocusable(true);
        textView.setClickable(true);
        return textView;
    }

    public boolean O0OoO0o0o0oOo0oO0O(String str) {
        return ((String) this.oOo0Oo0oO0Oo0O0Oo0).regionMatches(true, this.O0OoO0OoOoOo0oO0oO, str, 0, str.length());
    }

    public TextView O0o0oOoOo0oOoO0o0O(String str, int i, View.OnClickListener onClickListener) {
        TextView textView = new TextView((Activity) this.oOo0Oo0oO0Oo0O0Oo0);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(2, 16.0f);
        textView.setGravity(17);
        textView.setPadding(0, oO0oO0oOo0oO0oO0Oo(14), 0, oO0oO0oOo0oO0oO0Oo(14));
        textView.setBackground(o0O0oO0O0oO0O0o0Oo(i, -14737633, 14));
        textView.setOnClickListener(onClickListener);
        textView.setFocusable(true);
        textView.setClickable(true);
        textView.setOnFocusChangeListener(new com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.o0OoO0oO0oOoO0O0oO(0));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = oO0oO0oOo0oO0oO0Oo(14);
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    public LinearLayout O0oOo0OoOo0o0o0o0o(TextView textView, TextView textView2) {
        Activity activity = (Activity) this.oOo0Oo0oO0Oo0O0Oo0;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(oO0oO0oOo0oO0oO0Oo(9), oO0oO0oOo0oO0oO0Oo(9), oO0oO0oOo0oO0oO0Oo(9), oO0oO0oOo0oO0oO0Oo(9));
        View view = new View(activity);
        if (textView != null) {
            linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        linearLayout.addView(view, new LinearLayout.LayoutParams(0, 0, 1.0f));
        if (textView2 != null) {
            textView2.setGravity(17);
            linearLayout.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
        }
        return linearLayout;
    }

    public GradientDrawable O0oOoO0O0Oo0OoOo0o(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(oO0oO0oOo0oO0oO0Oo(i2));
        return gradientDrawable;
    }

    public TextView O0oOoOoO0O0O0O0o0O(String str, boolean z) {
        TextView textViewO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO();
        textViewO0OoO0oO0oOoO0O0oO.setText(str);
        textViewO0OoO0oO0oOoO0O0oO.setBackground(O0oOoO0O0Oo0OoOo0o((!com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14220, new byte[]{-102, 4, -108, 41, -78, -100}).equals(str) && z) ? -11225255 : OoO0oO0O0oO0O0oO0o(str), 999));
        return textViewO0OoO0oO0oOoO0O0oO;
    }

    public boolean Oo0O0o0oO0o0oOoOo0() {
        return !oO0o0O0oOoOoO0OoOo() && Character.isLetterOrDigit(((String) this.oOo0Oo0oO0Oo0O0Oo0).charAt(this.O0OoO0OoOoOo0oO0oO));
    }

    public boolean Oo0Oo0o0O0Oo0O0O0o(String... strArr) {
        for (String str : strArr) {
            if (O0OoO0o0o0oOo0oO0O(str)) {
                return true;
            }
        }
        return false;
    }

    public int OoO0oO0O0oO0O0oO0o(String str) {
        if (com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15264, new byte[]{63, -71, 20, 48, 61, 30}).equals(str)) {
            return -11225255;
        }
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7594, new byte[]{45, 104, 60, 56, 21, 21}).equals(str)) {
            return -4868683;
        }
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31229, new byte[]{-24, 29, -19, -105, -50, -14}).equals(str)) {
            return -12940289;
        }
        if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16410, new byte[]{2, -118, 118, -115, -14, -106}).equals(str)) {
            return -22208;
        }
        return this.O0OoO0OoOoOo0oO0oO;
    }

    public LinearLayout OoO0oOoO0O0Oo0oO0o(TextView textView, TextView textView2, TextView textView3) {
        Activity activity = (Activity) this.oOo0Oo0oO0Oo0O0Oo0;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        int iOO0oO0oOo0oO0oO0Oo = oO0oO0oOo0oO0oO0Oo(9);
        linearLayout.setPadding(iOO0oO0oOo0oO0oO0Oo, iOO0oO0oOo0oO0oO0Oo, iOO0oO0oOo0oO0oO0Oo, iOO0oO0oOo0oO0oO0Oo);
        linearLayout.setBackground(O0oOoO0O0Oo0OoOo0o(-526344, 18));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        textView.setTextColor(-14540254);
        textView.setTextSize(2, 16.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView2.setTextColor(this.O0OoO0OoOoOo0oO0oO);
        textView2.setTextSize(2, 12.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = oO0oO0oOo0oO0oO0Oo(2);
        linearLayout2.addView(textView);
        linearLayout2.addView(textView2, layoutParams);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        if (textView3 != null) {
            linearLayout.addView(textView3);
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.bottomMargin = oO0oO0oOo0oO0oO0Oo(6);
        linearLayout.setLayoutParams(layoutParams2);
        return linearLayout;
    }

    public StateListDrawable o0O0oO0O0oO0O0o0Oo(int i, int i2, int i3) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_focused}, O0oOoO0O0Oo0OoOo0o(i2, i3));
        stateListDrawable.addState(new int[]{R.attr.state_selected}, O0oOoO0O0Oo0OoOo0o(i2, i3));
        stateListDrawable.addState(new int[0], O0oOoO0O0Oo0OoOo0o(i, i3));
        return stateListDrawable;
    }

    public LinearLayout o0Oo0o0O0o0o0o0O0o() {
        LinearLayout linearLayout = new LinearLayout((Activity) this.oOo0Oo0oO0Oo0O0Oo0);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(oO0oO0oOo0oO0oO0Oo(10), oO0oO0oOo0oO0oO0Oo(10), oO0oO0oOo0oO0oO0Oo(10), oO0oO0oOo0oO0oO0Oo(10));
        linearLayout.setBackground(O0oOoO0O0Oo0OoOo0o(-789516, 18));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = oO0oO0oOo0oO0oO0Oo(4);
        linearLayout.setLayoutParams(layoutParams);
        return linearLayout;
    }

    public boolean o0OoO0o0Oo0o0o0OoO() {
        boolean z = false;
        while (!oO0o0O0oOoOoO0OoOo() && com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0oOoOoO0O0O0O0o0O(((String) this.oOo0Oo0oO0Oo0O0Oo0).charAt(this.O0OoO0OoOoOo0oO0oO))) {
            this.O0OoO0OoOoOo0oO0oO++;
            z = true;
        }
        return z;
    }

    public TextView o0OoO0oO0oOoO0O0oO() {
        TextView textView = new TextView((Activity) this.oOo0Oo0oO0Oo0O0Oo0);
        textView.setTextColor(-1);
        textView.setTextSize(2, 13.0f);
        textView.setGravity(17);
        textView.setPadding(oO0oO0oOo0oO0oO0Oo(14), oO0oO0oOo0oO0oO0Oo(8), oO0oO0oOo0oO0oO0Oo(14), oO0oO0oOo0oO0oO0Oo(8));
        textView.setBackground(O0oOoO0O0Oo0OoOo0o(-4868683, 999));
        return textView;
    }

    public StateListDrawable o0OoOoOo0O0OoOoOo0(int i, int i2, int i3, int i4) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        int[] iArr = {R.attr.state_focused};
        GradientDrawable gradientDrawableO0oOoO0O0Oo0OoOo0o = O0oOoO0O0Oo0OoOo0o(i, i2);
        gradientDrawableO0oOoO0O0Oo0OoOo0o.setStroke(oO0oO0oOo0oO0oO0Oo(1), i4);
        stateListDrawable.addState(iArr, gradientDrawableO0oOoO0O0Oo0OoOo0o);
        int[] iArr2 = {R.attr.state_selected};
        GradientDrawable gradientDrawableO0oOoO0O0Oo0OoOo0o2 = O0oOoO0O0Oo0OoOo0o(i, i2);
        gradientDrawableO0oOoO0O0Oo0OoOo0o2.setStroke(oO0oO0oOo0oO0oO0Oo(1), i4);
        stateListDrawable.addState(iArr2, gradientDrawableO0oOoO0O0Oo0OoOo0o2);
        GradientDrawable gradientDrawableO0oOoO0O0Oo0OoOo0o3 = O0oOoO0O0Oo0OoOo0o(-1, i2);
        gradientDrawableO0oOoO0O0Oo0OoOo0o3.setStroke(oO0oO0oOo0oO0oO0Oo(1), i3);
        stateListDrawable.addState(new int[0], gradientDrawableO0oOoO0O0Oo0OoOo0o3);
        return stateListDrawable;
    }

    public boolean o0o0o0O0O0OoO0oOo0(String str) {
        if (!O0OoO0o0o0oOo0oO0O(str)) {
            return false;
        }
        this.O0OoO0OoOoOo0oO0oO = str.length() + this.O0OoO0OoOoOo0oO0oO;
        return true;
    }

    public AlertDialog o0o0o0OoOo0o0oO0oO(com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0, DialogInterface.OnDismissListener onDismissListener, boolean z) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder((Activity) this.oOo0Oo0oO0Oo0O0Oo0).setView(ooo0oo0oo0oo0o0oo0).setCancelable(true).create();
        if (onDismissListener != null) {
            alertDialogCreate.setOnDismissListener(onDismissListener);
        }
        alertDialogCreate.show();
        if (alertDialogCreate.getWindow() != null) {
            if (z) {
                alertDialogCreate.getWindow().clearFlags(131072);
            }
            alertDialogCreate.getWindow().setBackgroundDrawable(O0oOoO0O0Oo0OoOo0o(0, 24));
            alertDialogCreate.getWindow().setSoftInputMode(z ? 20 : 16);
            alertDialogCreate.getWindow().setLayout((int) (r1.getResources().getDisplayMetrics().widthPixels * 0.8f), -2);
        }
        return alertDialogCreate;
    }

    public Switch o0o0o0oOoO0oOo0OoO(boolean z) {
        Switch r0 = new Switch((Activity) this.oOo0Oo0oO0Oo0O0Oo0);
        r0.setChecked(z);
        r0.setShowText(false);
        r0.setClickable(false);
        r0.setFocusable(false);
        r0.setPadding(oO0oO0oOo0oO0oO0Oo(6), 0, 0, 0);
        return r0;
    }

    public char o0o0oO0o0O0O0OoOo0() {
        String str = (String) this.oOo0Oo0oO0Oo0O0Oo0;
        int i = this.O0OoO0OoOoOo0oO0oO;
        this.O0OoO0OoOoOo0oO0oO = i + 1;
        return str.charAt(i);
    }

    public String o0oO0oO0O0oO0O0O0o() {
        String str = (String) this.oOo0Oo0oO0Oo0O0Oo0;
        String strSubstring = str.substring(this.O0OoO0OoOoOo0oO0oO);
        this.O0OoO0OoOoOo0oO0oO = str.length();
        return strSubstring;
    }

    public String oO0O0O0O0oOoO0O0Oo() {
        String str = (String) this.oOo0Oo0oO0Oo0O0Oo0;
        int i = this.O0OoO0OoOoOo0oO0oO;
        loop0: while (!oO0o0O0oOoOoO0OoOo()) {
            if (!Oo0O0o0oO0o0oOoOo0()) {
                char[] cArr = {'-', '_'};
                if (!oO0o0O0oOoOoO0OoOo()) {
                    for (int i2 = 0; i2 < 2; i2++) {
                        if (str.charAt(this.O0OoO0OoOoOo0oO0oO) == cArr[i2]) {
                            break;
                        }
                    }
                    break loop0;
                }
                break;
            }
            this.O0OoO0OoOoOo0oO0oO++;
        }
        return str.substring(i, this.O0OoO0OoOoOo0oO0oO);
    }

    public com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.oOo0Oo0oO0Oo0O0Oo0 oO0OoOoO0o0Oo0Oo0o(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3) {
        Activity activity = (Activity) this.oOo0Oo0oO0Oo0O0Oo0;
        com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = new com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.oOo0Oo0oO0Oo0O0Oo0(activity);
        ooo0oo0oo0oo0o0oo0.o0OoO0oO0oOoO0O0oO = (int) (activity.getResources().getDisplayMetrics().heightPixels * 0.82f);
        ooo0oo0oo0oo0o0oo0.setOrientation(1);
        int iOO0oO0oOo0oO0oO0Oo = oO0oO0oOo0oO0oO0Oo(18);
        ooo0oo0oo0oo0o0oo0.setPadding(iOO0oO0oOo0oO0oO0Oo, iOO0oO0oOo0oO0oO0Oo, iOO0oO0oOo0oO0oO0Oo, oO0oO0oOo0oO0oO0Oo(6));
        ooo0oo0oo0oo0o0oo0.setBackground(O0oOoO0O0Oo0OoOo0o(-1, 24));
        ooo0oo0oo0oo0o0oo0.addView(linearLayout);
        ScrollView scrollView = new ScrollView(activity);
        scrollView.setFillViewport(true);
        scrollView.setOverScrollMode(2);
        scrollView.addView(linearLayout2, new ViewGroup.LayoutParams(-1, -2));
        ooo0oo0oo0oo0o0oo0.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        ooo0oo0oo0oo0o0oo0.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
        return ooo0oo0oo0oo0o0oo0;
    }

    public String oO0o0O0O0o0o0oOo0o() {
        String strO0oO0oO0O0oO0O0O0o;
        String str = (String) this.oOo0Oo0oO0Oo0O0Oo0;
        int iIndexOf = str.indexOf(")", this.O0OoO0OoOoOo0oO0oO);
        if (iIndexOf != -1) {
            strO0oO0oO0O0oO0O0O0o = str.substring(this.O0OoO0OoOoOo0oO0oO, iIndexOf);
            this.O0OoO0OoOoOo0oO0oO = strO0oO0oO0O0oO0O0O0o.length() + this.O0OoO0OoOoOo0oO0oO;
        } else {
            strO0oO0oO0O0oO0O0O0o = o0oO0oO0O0oO0O0O0o();
        }
        o0o0o0O0O0OoO0oOo0(")");
        return strO0oO0oO0O0oO0O0O0o;
    }

    public boolean oO0o0O0oOoOoO0OoOo() {
        return ((String) this.oOo0Oo0oO0Oo0O0Oo0).length() - this.O0OoO0OoOoOo0oO0oO == 0;
    }

    public LinearLayout oO0o0o0O0O0oOoOo0o(boolean z, boolean z2) {
        LinearLayout linearLayout = new LinearLayout((Activity) this.oOo0Oo0oO0Oo0O0Oo0);
        int iOO0oO0oOo0oO0oO0Oo = 0;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        int iOO0oO0oOo0oO0oO0Oo2 = oO0oO0oOo0oO0oO0Oo(16);
        int iOO0oO0oOo0oO0oO0Oo3 = oO0oO0oOo0oO0oO0Oo(z2 ? 8 : 10);
        linearLayout.setPadding(iOO0oO0oOo0oO0oO0Oo2, iOO0oO0oOo0oO0oO0Oo3, iOO0oO0oOo0oO0oO0Oo2, iOO0oO0oOo0oO0oO0Oo3);
        linearLayout.setBackground(o0O0oO0O0oO0O0o0Oo(-328965, -2692609, 14));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (!z) {
            iOO0oO0oOo0oO0oO0Oo = oO0oO0oOo0oO0oO0Oo(z2 ? 6 : 8);
        }
        layoutParams.bottomMargin = iOO0oO0oOo0oO0oO0Oo;
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setFocusable(true);
        linearLayout.setClickable(true);
        return linearLayout;
    }

    public int oO0oO0oOo0oO0oO0Oo(int i) {
        return (int) TypedValue.applyDimension(1, i, ((Activity) this.oOo0Oo0oO0Oo0O0Oo0).getResources().getDisplayMetrics());
    }

    public LinearLayout oOo0Oo0oO0Oo0O0Oo0(String str, boolean z, com.github.catvod.spider.merge.o0OoOoOo0O0OoOoOo0.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0ooo, CheckBox[] checkBoxArr) {
        Activity activity = (Activity) this.oOo0Oo0oO0Oo0O0Oo0;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(oO0oO0oOo0oO0oO0Oo(2), oO0oO0oOo0oO0oO0Oo(6), oO0oO0oOo0oO0oO0Oo(2), oO0oO0oOo0oO0oO0Oo(6));
        linearLayout.setBackground(o0O0oO0O0oO0O0o0Oo(0, 337781282, 10));
        int i = 1;
        linearLayout.setFocusable(true);
        linearLayout.setClickable(true);
        CheckBox checkBox = new CheckBox(activity);
        checkBox.setChecked(z);
        checkBox.setFocusable(false);
        checkBox.setClickable(false);
        linearLayout.addView(checkBox, new LinearLayout.LayoutParams(-2, -2));
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(-14540254);
        textView.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = oO0oO0oOo0oO0oO0Oo(4);
        linearLayout.addView(textView, layoutParams);
        if (checkBoxArr.length > 0) {
            checkBoxArr[0] = checkBox;
        }
        linearLayout.setOnClickListener(new o0O0oO0O0oO0O0o0Oo(checkBox, o0o0o0oooo0ooo0ooo, i));
        linearLayout.setOnFocusChangeListener(new com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.o0OoO0oO0oOoO0O0oO(0));
        return linearLayout;
    }

    public void oOoO0O0O0o0oOoOoO0(String str) {
        if (!O0OoO0o0o0oOo0oO0O(str)) {
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo("Queue did not match expected sequence");
            return;
        }
        int length = str.length();
        int length2 = ((String) this.oOo0Oo0oO0Oo0O0Oo0).length();
        int i = this.O0OoO0OoOoOo0oO0oO;
        if (length <= length2 - i) {
            this.O0OoO0OoOoOo0oO0oO = i + length;
        } else {
            com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo("Queue not long enough to consume sequence");
        }
    }

    public String toString() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 1:
                return ((String) this.oOo0Oo0oO0Oo0O0Oo0).substring(this.O0OoO0OoOoOo0oO0oO);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ O0o0oOoOo0oOoO0o0O(int i, String str, int i2) {
        this.o0OoO0oO0oOoO0O0oO = i2;
        this.O0OoO0OoOoOo0oO0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = str;
    }

    public O0o0oOoOo0oOoO0o0O(Activity activity, int i) {
        this.o0OoO0oO0oOoO0O0oO = 3;
        this.oOo0Oo0oO0Oo0O0Oo0 = activity;
        this.O0OoO0OoOoOo0oO0oO = i;
    }
}
