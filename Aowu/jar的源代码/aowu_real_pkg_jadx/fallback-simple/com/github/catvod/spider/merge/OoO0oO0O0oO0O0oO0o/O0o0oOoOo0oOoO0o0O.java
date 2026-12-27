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
import android.view.Window;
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

    public O0o0oOoOo0oOoO0o0O(String r2) {
        this.o0OoO0oO0oOoO0O0oO = 1;
        this.O0OoO0OoOoOo0oO0oO = 0;
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(r2);
        this.oOo0Oo0oO0Oo0O0Oo0 = r2;
    }

    public static String oO0oO0oO0O0Oo0OoO0(String r6) {
        StringBuilder r0 = com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0();
        char[] r62 = r6.toCharArray();
        int r1 = r62.length;
        int r2 = 0;
        char r3 = 0;
    L3:
        if (r2 >= r1) goto L11;
        char r4 = r62[r2];
        if (r4 != '\\') goto L8;
        if (r3 != '\\') goto L9;
        r0.append(r4);
    L9:
        r2 = r2 + 1;
        r3 = r4;
        goto L3
    L8:
        r0.append(r4);
        goto L9
    L11:
        return com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(r0);
    }

    public String O0O0o0OoOo0oO0oO0o(char r12, char r13) {
        char r2 = 0;
        boolean r3 = false;
        boolean r4 = false;
        int r5 = -1;
        int r6 = -1;
        int r7 = 0;
        boolean r8 = false;
    L4:
        if (oO0o0O0oOoOoO0OoOo() == true) goto L38;
        char r9 = o0o0oO0o0O0O0OoOo0();
        if (r2 == '\\') goto L29;
        if (r9 != '\'') goto L14;
        if (r9 == r12) goto L14;
        if (r3 == true) goto L14;
        r4 = !r4;
    L18:
        if (r4 == true) goto L37;
        if (r3 == true) goto L37;
        if (r8 == true) goto L37;
        if (r9 != r12) goto L26;
        r7 = r7 + 1;
        if (r5 != (-1)) goto L34;
        r5 = this.O0OoO0OoOoOo0oO0oO;
    L34:
        if (r7 <= 0) goto L37;
        if (r2 == 0) goto L37;
        r6 = this.O0OoO0OoOoOo0oO0oO;
        goto L37
    L26:
        if (r9 != r13) goto L34;
        r7 = r7 - 1;
    L37:
        if (r7 <= 0) goto L38;
        r2 = r9;
    L14:
        if (r9 != '\"') goto L18;
        if (r9 == r12) goto L18;
        if (r4 == true) goto L18;
        r3 = !r3;
        goto L18
    L29:
        if (r9 != 'Q') goto L32;
        r8 = true;
        goto L34
    L32:
        if (r9 != 'E') goto L34;
        r8 = false;
    L38:
        if (r6 < 0) goto L40;
        String r122 = ((String) this.oOo0Oo0oO0Oo0O0Oo0).substring(r5, r6);
    L41:
        if (r7 > 0) goto L44;
        return r122;
    L44:
        throw new com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO.o0OoOoOo0O0OoOoOo0("Did not find balanced marker at '", r122, "'"));
    L40:
        r122 = "";
        goto L41
    }

    public TextView O0OoO0OoOoOo0oO0oO() {
        TextView r0 = new TextView((Activity) this.oOo0Oo0oO0Oo0O0Oo0);
        r0.setTextSize(2, 16.0f);
        r0.setTypeface(Typeface.DEFAULT_BOLD);
        r0.setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_focused}, new int[]{R.attr.state_selected}, new int[0]}, new int[]{-1, -1, -14540254}));
        r0.setGravity(17);
        r0.setMinWidth(oO0oO0oOo0oO0oO0Oo(64));
        r0.setMinHeight(oO0oO0oOo0oO0oO0Oo(30));
        r0.setPadding(oO0oO0oOo0oO0oO0Oo(10), 0, oO0oO0oOo0oO0oO0Oo(10), 0);
        r0.setBackground(o0O0oO0O0oO0O0o0Oo(0, this.O0OoO0OoOoOo0oO0oO, 6));
        r0.setFocusable(true);
        r0.setClickable(true);
        return r0;
    }

    public boolean O0OoO0o0o0oOo0oO0O(String r8) {
        return ((String) this.oOo0Oo0oO0Oo0O0Oo0).regionMatches(true, this.O0OoO0OoOoOo0oO0oO, r8, 0, r8.length());
    }

    public TextView O0o0oOoOo0oOoO0o0O(String r6, int r7, View.OnClickListener r8) {
        TextView r0 = new TextView((Activity) this.oOo0Oo0oO0Oo0O0Oo0);
        r0.setText(r6);
        r0.setTextColor(-1);
        r0.setTextSize(2, 16.0f);
        r0.setGravity(17);
        r0.setPadding(0, oO0oO0oOo0oO0oO0Oo(14), 0, oO0oO0oOo0oO0oO0Oo(14));
        r0.setBackground(o0O0oO0O0oO0O0o0Oo(r7, -14737633, 14));
        r0.setOnClickListener(r8);
        r0.setFocusable(true);
        r0.setClickable(true);
        r0.setOnFocusChangeListener(new com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.o0OoO0oO0oOoO0O0oO(0));
        LinearLayout.LayoutParams r72 = new LinearLayout.LayoutParams(-1, -2);
        r72.bottomMargin = oO0oO0oOo0oO0oO0Oo(14);
        r0.setLayoutParams(r72);
        return r0;
    }

    public LinearLayout O0oOo0OoOo0o0o0o0o(TextView r8, TextView r9) {
        Activity r1 = (Activity) this.oOo0Oo0oO0Oo0O0Oo0;
        LinearLayout r0 = new LinearLayout(r1);
        r0.setOrientation(0);
        r0.setGravity(16);
        r0.setPadding(oO0oO0oOo0oO0oO0Oo(9), oO0oO0oOo0oO0oO0Oo(9), oO0oO0oOo0oO0oO0Oo(9), oO0oO0oOo0oO0oO0Oo(9));
        View r3 = new View(r1);
        if (r8 == null) goto L5;
        r0.addView(r8, new LinearLayout.LayoutParams(-2, -2));
    L5:
        r0.addView(r3, new LinearLayout.LayoutParams(0, 0, 1.0f));
        if (r9 == null) goto L8;
        r9.setGravity(17);
        r0.addView(r9, new LinearLayout.LayoutParams(-2, -2));
    L8:
        return r0;
    }

    public GradientDrawable O0oOoO0O0Oo0OoOo0o(int r2, int r3) {
        GradientDrawable r0 = new GradientDrawable();
        r0.setColor(r2);
        r0.setCornerRadius(oO0oO0oOo0oO0oO0Oo(r3));
        return r0;
    }

    public TextView O0oOoOoO0O0O0O0o0O(String r4, boolean r5) {
        TextView r0 = o0OoO0oO0oOoO0O0oO();
        r0.setText(r4);
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14220;
        if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{-102, 4, -108, 41, -78, -100}).equals(r4) == false) goto L5;
    L4:
        int r42 = OoO0oO0O0oO0O0oO0o(r4);
    L7:
        r0.setBackground(O0oOoO0O0Oo0OoOo0o(r42, 999));
        return r0;
    L5:
        if (r5 == false) goto L4;
        r42 = -11225255;
        goto L7
    }

    public boolean Oo0O0o0oO0o0oOoOo0() {
        if (oO0o0O0oOoOoO0OoOo() == false) goto L5;
        return false;
    L5:
        if (Character.isLetterOrDigit(((String) this.oOo0Oo0oO0Oo0O0Oo0).charAt(this.O0OoO0OoOoOo0oO0oO)) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean Oo0Oo0o0O0Oo0O0O0o(String... r5) {
        int r0 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (O0OoO0o0o0oOo0oO0O(r5[r2]) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public int OoO0oO0O0oO0O0oO0o(String r4) {
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15264;
        if (com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{63, -71, 20, 48, 61, 30}).equals(r4) == false) goto L6;
        return -11225255;
    L6:
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 7594;
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{45, 104, 60, 56, 21, 21}).equals(r4) == false) goto L10;
        return -4868683;
    L10:
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31229;
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{-24, 29, -19, -105, -50, -14}).equals(r4) == false) goto L14;
        return -12940289;
    L14:
        int r13 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16410;
        if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r13, new byte[]{2, -118, 118, -115, -14, -106}).equals(r4) == false) goto L19;
        return -22208;
    L19:
        return this.O0OoO0OoOoOo0oO0oO;
    }

    public LinearLayout OoO0oOoO0O0Oo0oO0o(TextView r7, TextView r8, TextView r9) {
        Activity r1 = (Activity) this.oOo0Oo0oO0Oo0O0Oo0;
        LinearLayout r0 = new LinearLayout(r1);
        r0.setOrientation(0);
        int r3 = oO0oO0oOo0oO0oO0Oo(9);
        r0.setPadding(r3, r3, r3, r3);
        r0.setBackground(O0oOoO0O0Oo0OoOo0o(-526344, 18));
        LinearLayout r32 = new LinearLayout(r1);
        r32.setOrientation(1);
        r7.setTextColor(-14540254);
        r7.setTextSize(2, 16.0f);
        r7.setTypeface(Typeface.DEFAULT_BOLD);
        r8.setTextColor(this.O0OoO0OoOoOo0oO0oO);
        r8.setTextSize(2, 12.0f);
        LinearLayout.LayoutParams r12 = new LinearLayout.LayoutParams(-2, -2);
        r12.topMargin = oO0oO0oOo0oO0oO0Oo(2);
        r32.addView(r7);
        r32.addView(r8, r12);
        r0.addView(r32, new LinearLayout.LayoutParams(0, -2, 1.0f));
        if (r9 == null) goto L5;
        r0.addView(r9);
    L5:
        LinearLayout.LayoutParams r72 = new LinearLayout.LayoutParams(-1, -2);
        r72.bottomMargin = oO0oO0oOo0oO0oO0Oo(6);
        r0.setLayoutParams(r72);
        return r0;
    }

    public StateListDrawable o0O0oO0O0oO0O0o0Oo(int r4, int r5, int r6) {
        StateListDrawable r0 = new StateListDrawable();
        r0.addState(new int[]{R.attr.state_focused}, O0oOoO0O0Oo0OoOo0o(r5, r6));
        r0.addState(new int[]{R.attr.state_selected}, O0oOoO0O0Oo0OoOo0o(r5, r6));
        r0.addState(new int[0], O0oOoO0O0Oo0OoOo0o(r4, r6));
        return r0;
    }

    public LinearLayout o0Oo0o0O0o0o0o0O0o() {
        LinearLayout r0 = new LinearLayout((Activity) this.oOo0Oo0oO0Oo0O0Oo0);
        r0.setOrientation(1);
        r0.setPadding(oO0oO0oOo0oO0oO0Oo(10), oO0oO0oOo0oO0oO0Oo(10), oO0oO0oOo0oO0oO0Oo(10), oO0oO0oOo0oO0oO0Oo(10));
        r0.setBackground(O0oOoO0O0Oo0OoOo0o(-789516, 18));
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(-1, -2);
        r1.bottomMargin = oO0oO0oOo0oO0oO0Oo(4);
        r0.setLayoutParams(r1);
        return r0;
    }

    public boolean o0OoO0o0Oo0o0o0OoO() {
        boolean r0 = false;
    L4:
        if (oO0o0O0oOoOoO0OoOo() == true) goto L8;
        if (com.github.catvod.spider.merge.OoOo0oO0O0oO0O0O0O.oOo0Oo0oO0Oo0O0Oo0.O0oOoOoO0O0O0O0o0O(((String) this.oOo0Oo0oO0Oo0O0Oo0).charAt(this.O0OoO0OoOoOo0oO0oO)) == false) goto L8;
        this.O0OoO0OoOoOo0oO0oO++;
        r0 = true;
    L8:
        return r0;
    }

    public TextView o0OoO0oO0oOoO0O0oO() {
        TextView r0 = new TextView((Activity) this.oOo0Oo0oO0Oo0O0Oo0);
        r0.setTextColor(-1);
        r0.setTextSize(2, 13.0f);
        r0.setGravity(17);
        r0.setPadding(oO0oO0oOo0oO0oO0Oo(14), oO0oO0oOo0oO0oO0Oo(8), oO0oO0oOo0oO0oO0Oo(14), oO0oO0oOo0oO0oO0Oo(8));
        r0.setBackground(O0oOoO0O0Oo0OoOo0o(-4868683, 999));
        return r0;
    }

    public StateListDrawable o0OoOoOo0O0OoOoOo0(int r6, int r7, int r8, int r9) {
        StateListDrawable r0 = new StateListDrawable();
        int[] r1 = {R.attr.state_focused};
        GradientDrawable r2 = O0oOoO0O0Oo0OoOo0o(r6, r7);
        r2.setStroke(oO0oO0oOo0oO0oO0Oo(1), r9);
        r0.addState(r1, r2);
        int[] r12 = {R.attr.state_selected};
        GradientDrawable r62 = O0oOoO0O0Oo0OoOo0o(r6, r7);
        r62.setStroke(oO0oO0oOo0oO0oO0Oo(1), r9);
        r0.addState(r12, r62);
        GradientDrawable r72 = O0oOoO0O0Oo0OoOo0o(-1, r7);
        r72.setStroke(oO0oO0oOo0oO0oO0Oo(1), r8);
        r0.addState(new int[0], r72);
        return r0;
    }

    public boolean o0o0o0O0O0OoO0oOo0(String r2) {
        if (O0OoO0o0o0oOo0oO0O(r2) == false) goto L6;
        int r0 = this.O0OoO0OoOoOo0oO0oO;
        this.O0OoO0OoOoOo0oO0oO = r2.length() + r0;
        return true;
    L6:
        return false;
    }

    public AlertDialog o0o0o0OoOo0o0oO0oO(com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.oOo0Oo0oO0Oo0O0Oo0 r4, DialogInterface.OnDismissListener r5, boolean r6) {
        AlertDialog r42 = new AlertDialog.Builder((Activity) this.oOo0Oo0oO0Oo0O0Oo0).setView(r4).setCancelable(true).create();
        if (r5 == null) goto L5;
        r42.setOnDismissListener(r5);
    L5:
        r42.show();
        if (r42.getWindow() == null) goto L14;
        if (r6 == false) goto L9;
        r42.getWindow().clearFlags(131072);
    L9:
        r42.getWindow().setBackgroundDrawable(O0oOoO0O0Oo0OoOo0o(0, 24));
        Window r52 = r42.getWindow();
        if (r6 == false) goto L12;
        int r62 = 20;
    L13:
        r52.setSoftInputMode(r62);
        r42.getWindow().setLayout((int) (r1.getResources().getDisplayMetrics().widthPixels * 0.8f), -2);
        goto L14
    L12:
        r62 = 16;
    L14:
        return r42;
    }

    public Switch o0o0o0oOoO0oOo0OoO(boolean r3) {
        Switch r0 = new Switch((Activity) this.oOo0Oo0oO0Oo0O0Oo0);
        r0.setChecked(r3);
        r0.setShowText(false);
        r0.setClickable(false);
        r0.setFocusable(false);
        r0.setPadding(oO0oO0oOo0oO0oO0Oo(6), 0, 0, 0);
        return r0;
    }

    public char o0o0oO0o0O0O0OoOo0() {
        String r0 = (String) this.oOo0Oo0oO0Oo0O0Oo0;
        int r1 = this.O0OoO0OoOoOo0oO0oO;
        this.O0OoO0OoOoOo0oO0oO = r1 + 1;
        return r0.charAt(r1);
    }

    public String o0oO0oO0O0oO0O0O0o() {
        String r0 = (String) this.oOo0Oo0oO0Oo0O0Oo0;
        String r1 = r0.substring(this.O0OoO0OoOoOo0oO0oO);
        this.O0OoO0OoOoOo0oO0oO = r0.length();
        return r1;
    }

    public String oO0O0O0O0oOoO0O0Oo() {
        String r0 = (String) this.oOo0Oo0oO0Oo0O0Oo0;
        int r1 = this.O0OoO0OoOoOo0oO0oO;
    L4:
        if (oO0o0O0oOoOoO0OoOo() == true) goto L18;
        if (Oo0O0o0oO0o0oOoOo0() == true) goto L16;
        char[] r3 = {'-', '_'};
        if (oO0o0O0oOoOoO0OoOo() == true) goto L18;
        int r4 = 0;
    L11:
        if (r4 >= 2) goto L18;
        if (r0.charAt(this.O0OoO0OoOoOo0oO0oO) == r3[r4]) goto L16;
        r4 = r4 + 1;
    L16:
        this.O0OoO0OoOoOo0oO0oO++;
    L18:
        return r0.substring(r1, this.O0OoO0OoOoOo0oO0oO);
    }

    public com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.oOo0Oo0oO0Oo0O0Oo0 oO0OoOoO0o0Oo0Oo0o(LinearLayout r6, LinearLayout r7, LinearLayout r8) {
        Activity r1 = (Activity) this.oOo0Oo0oO0Oo0O0Oo0;
        com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.oOo0Oo0oO0Oo0O0Oo0 r0 = new com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.oOo0Oo0oO0Oo0O0Oo0(r1);
        r0.o0OoO0oO0oOoO0O0oO = (int) (r1.getResources().getDisplayMetrics().heightPixels * 0.82f);
        r0.setOrientation(1);
        int r3 = oO0oO0oOo0oO0oO0Oo(18);
        r0.setPadding(r3, r3, r3, oO0oO0oOo0oO0oO0Oo(6));
        r0.setBackground(O0oOoO0O0Oo0OoOo0o(-1, 24));
        r0.addView(r6);
        ScrollView r62 = new ScrollView(r1);
        r62.setFillViewport(true);
        r62.setOverScrollMode(2);
        r62.addView(r7, new ViewGroup.LayoutParams(-1, -2));
        r0.addView(r62, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        r0.addView(r8, new LinearLayout.LayoutParams(-1, -2));
        return r0;
    }

    public String oO0o0O0O0o0o0oOo0o() {
        String r0 = (String) this.oOo0Oo0oO0Oo0O0Oo0;
        int r1 = r0.indexOf(")", this.O0OoO0OoOoOo0oO0oO);
        if (r1 == (-1)) goto L5;
        String r02 = r0.substring(this.O0OoO0OoOoOo0oO0oO, r1);
        int r12 = this.O0OoO0OoOoOo0oO0oO;
        this.O0OoO0OoOoOo0oO0oO = r02.length() + r12;
    L6:
        o0o0o0O0O0OoO0oOo0(")");
        return r02;
    L5:
        r02 = o0oO0oO0O0oO0O0O0o();
        goto L6
    }

    public boolean oO0o0O0oOoOoO0OoOo() {
        if ((((String) this.oOo0Oo0oO0Oo0O0Oo0).length() - this.O0OoO0OoOoOo0oO0oO) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public LinearLayout oO0o0o0O0O0oOoOo0o(boolean r7, boolean r8) {
        LinearLayout r0 = new LinearLayout((Activity) this.oOo0Oo0oO0Oo0O0Oo0);
        int r1 = 0;
        r0.setOrientation(0);
        r0.setGravity(16);
        int r2 = oO0oO0oOo0oO0oO0Oo(16);
        int r3 = 8;
        if (r8 == false) goto L5;
        int r4 = 8;
    L6:
        int r42 = oO0oO0oOo0oO0oO0Oo(r4);
        r0.setPadding(r2, r42, r2, r42);
        r0.setBackground(o0O0oO0O0oO0O0o0Oo(-328965, -2692609, 14));
        LinearLayout.LayoutParams r22 = new LinearLayout.LayoutParams(-1, -2);
        if (r7 == true) goto L12;
        if (r8 == false) goto L11;
        r3 = 6;
    L11:
        r1 = oO0oO0oOo0oO0oO0Oo(r3);
    L12:
        r22.bottomMargin = r1;
        r0.setLayoutParams(r22);
        r0.setFocusable(true);
        r0.setClickable(true);
        return r0;
    L5:
        r4 = 10;
        goto L6
    }

    public int oO0oO0oOo0oO0oO0Oo(int r3) {
        return (int) TypedValue.applyDimension(1, r3, ((Activity) this.oOo0Oo0oO0Oo0O0Oo0).getResources().getDisplayMetrics());
    }

    public LinearLayout oOo0Oo0oO0Oo0O0Oo0(String r9, boolean r10, com.github.catvod.spider.merge.o0OoOoOo0O0OoOoOo0.o0o0o0oOoO0oOo0OoO r11, CheckBox[] r12) {
        Activity r1 = (Activity) this.oOo0Oo0oO0Oo0O0Oo0;
        LinearLayout r0 = new LinearLayout(r1);
        r0.setOrientation(0);
        r0.setGravity(16);
        r0.setPadding(oO0oO0oOo0oO0oO0Oo(2), oO0oO0oOo0oO0oO0Oo(6), oO0oO0oOo0oO0oO0Oo(2), oO0oO0oOo0oO0oO0Oo(6));
        r0.setBackground(o0O0oO0O0oO0O0o0Oo(0, 337781282, 10));
        int r4 = 1;
        r0.setFocusable(true);
        r0.setClickable(true);
        CheckBox r5 = new CheckBox(r1);
        r5.setChecked(r10);
        r5.setFocusable(false);
        r5.setClickable(false);
        r0.addView(r5, new LinearLayout.LayoutParams(-2, -2));
        TextView r102 = new TextView(r1);
        r102.setText(r9);
        r102.setTextColor(-14540254);
        r102.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams r92 = new LinearLayout.LayoutParams(-2, -2);
        r92.leftMargin = oO0oO0oOo0oO0oO0Oo(4);
        r0.addView(r102, r92);
        if (r12.length <= 0) goto L5;
        r12[0] = r5;
    L5:
        r0.setOnClickListener(new o0O0oO0O0oO0O0o0Oo(r5, r11, r4));
        r0.setOnFocusChangeListener(new com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.o0OoO0oO0oOoO0O0oO(0));
        return r0;
    }

    public void oOoO0O0O0o0oOoOoO0(String r3) {
        if (O0OoO0o0o0oOo0oO0O(r3) == false) goto L10;
        int r32 = r3.length();
        int r0 = ((String) this.oOo0Oo0oO0Oo0O0Oo0).length();
        int r1 = this.O0OoO0OoOoOo0oO0oO;
        if (r32 > (r0 - r1)) goto L8;
        this.O0OoO0OoOoOo0oO0oO = r1 + r32;
        return;
    L8:
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo("Queue not long enough to consume sequence");
        return;
    L10:
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo("Queue did not match expected sequence");
    }

    public String toString() {
        switch(this.o0OoO0oO0oOoO0O0oO) {
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return super.toString();
    L7:
        return ((String) this.oOo0Oo0oO0Oo0O0Oo0).substring(this.O0OoO0OoOoOo0oO0oO);
    }

    public /* synthetic */ O0o0oOoOo0oOoO0o0O(int r1, String r2, int r3) {
        this.o0OoO0oO0oOoO0O0oO = r3;
        this.O0OoO0OoOoOo0oO0oO = r1;
        this.oOo0Oo0oO0Oo0O0Oo0 = r2;
    }

    public O0o0oOoOo0oOoO0o0O(Activity r2, int r3) {
        this.o0OoO0oO0oOoO0O0oO = 3;
        this.oOo0Oo0oO0Oo0O0Oo0 = r2;
        this.O0OoO0OoOoOo0oO0oO = r3;
    }
}
