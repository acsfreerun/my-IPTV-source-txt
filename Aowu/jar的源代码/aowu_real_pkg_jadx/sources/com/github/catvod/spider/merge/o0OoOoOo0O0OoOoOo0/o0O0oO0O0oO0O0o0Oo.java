package com.github.catvod.spider.merge.o0OoOoOo0O0OoOoOo0;

import android.app.Activity;
import android.app.AlertDialog;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.AwInit;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0O0oO0O0oO0O0o0Oo {
    public static volatile o0O0oO0O0oO0O0o0Oo o0o0oO0o0O0O0OoOo0;
    public EditText O0O0o0OoOo0oO0oO0o;
    public final o0o0o0OoOo0o0oO0oO O0OoO0OoOoOo0oO0oO;
    public AlertDialog O0o0oOoOo0oOoO0o0O;
    public EditText O0oOoOoO0O0O0O0o0O;
    public final Activity o0OoO0oO0oOoO0O0oO;
    public EditText o0o0o0oOoO0oOo0OoO;
    public CheckBox oO0o0O0O0o0o0oOo0o;
    public final com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O oOo0Oo0oO0Oo0O0Oo0;

    public o0O0oO0O0oO0O0o0Oo(Activity activity, o0o0o0OoOo0o0oO0oO o0o0o0oooo0o0oo0oo) {
        this.o0OoO0oO0oOoO0O0oO = activity;
        this.O0OoO0OoOoOo0oO0oO = o0o0o0oooo0o0oo0oo;
        this.oOo0Oo0oO0Oo0O0Oo0 = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O(activity, -12940289);
    }

    public static void O0o0oOoOo0oOoO0o0O(EditText editText, String str) {
        if (editText == null) {
            return;
        }
        if (str == null) {
            str = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32595, new byte[0]);
        }
        editText.setText(str);
        editText.setSelection(editText.getText() != null ? editText.getText().length() : 0);
    }

    public static void O0oOoOoO0O0O0O0o0O(o0o0o0OoOo0o0oO0oO o0o0o0oooo0o0oo0oo) {
        try {
            Activity activity = AwInit.getActivity();
            if (activity != null && !activity.isFinishing()) {
                AwInit.run(new o0o0oO0o0O0O0OoOo0(activity, o0o0o0oooo0o0oo0oo, 0));
            }
        } catch (Exception e) {
            SpiderDebug.log(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9768, new byte[]{13, -85, 48, -8, 54, -1, 33, 5, 15, -102, 54, -11, 48, -63, 21, 111, 48, -6, 49, -64}) + e);
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.o0Oo0oOo0o0o0oOo0O(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24756), new byte[]{-125, -67, -66, -18, -72, -23, -81, 19, -127, -116, -72, -29, -66, -41, -101, 121, -66, -20, -65, -42}));
        }
    }

    public static String o0o0o0oOoO0oOo0OoO(EditText editText) {
        if (editText != null && editText.getText() != null) {
            return editText.getText().toString().trim();
        }
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24698), new byte[0]);
    }

    public final TextView O0OoO0OoOoOo0oO0oO(String str) {
        TextView textView = new TextView(this.o0OoO0oO0oOoO0O0oO);
        textView.setText(str);
        textView.setTextColor(-10066330);
        textView.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.oOo0Oo0oO0Oo0O0Oo0;
        layoutParams.bottomMargin = o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(8);
        layoutParams.topMargin = o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(6);
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    public final void o0OoO0oO0oOoO0O0oO() {
        AlertDialog alertDialog = this.O0o0oOoOo0oOoO0o0O;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.O0o0oOoOo0oOoO0o0O.dismiss();
        }
        this.O0oOoOoO0O0O0O0o0O = null;
        this.o0o0o0oOoO0oOo0OoO = null;
        this.O0O0o0OoOo0oO0oO0o = null;
        this.oO0o0O0O0o0o0oOo0o = null;
        this.O0o0oOoOo0oOoO0o0O = null;
        if (o0o0oO0o0O0O0OoOo0 == this) {
            o0o0oO0o0O0O0OoOo0 = null;
        }
    }

    public final EditText oOo0Oo0oO0Oo0O0Oo0(String str, String str2) {
        EditText editText = new EditText(this.o0OoO0oO0oOoO0O0oO);
        editText.setHint(str);
        editText.setText(str2);
        editText.setTextSize(2, 15.0f);
        editText.setSingleLine(true);
        editText.setInputType(1);
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.oOo0Oo0oO0Oo0O0Oo0;
        editText.setPadding(o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(14), o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(14), o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(14), o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(14));
        editText.setBackground(o0o0oOoOo0oOoO0o0O.o0OoOoOo0O0OoOoOo0(-1, 16, -1710619, -12940289));
        editText.setOnFocusChangeListener(new com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.o0OoO0oO0oOoO0O0oO(0));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(12);
        editText.setLayoutParams(layoutParams);
        return editText;
    }
}
