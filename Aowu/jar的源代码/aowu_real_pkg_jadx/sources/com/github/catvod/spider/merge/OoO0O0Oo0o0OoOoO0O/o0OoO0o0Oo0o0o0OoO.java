package com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.github.catvod.spider.AwInit;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0OoO0o0Oo0o0o0OoO implements DialogInterface.OnDismissListener {
    public LinearLayout O0O0o0OoOo0oO0oO0o;
    public final com.github.catvod.spider.merge.O0OoOoO0OoO0o0O0Oo.O0O0o0OoOo0oO0oO0o O0OoO0OoOoOo0oO0oO;
    public final com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O O0o0oOoOo0oOoO0o0O;
    public EditText O0oOo0OoOo0o0o0o0o;
    public AlertDialog O0oOoOoO0O0O0O0o0O;
    public EditText OoO0oOoO0O0Oo0oO0o;
    public TextView o0O0oO0O0oO0O0o0Oo;
    public TextView o0OoO0o0Oo0o0o0OoO;
    public final WeakReference o0OoO0oO0oOoO0O0oO;
    public EditText o0OoOoOo0O0OoOoOo0;
    public TextView o0o0o0OoOo0o0oO0oO;
    public o0O0oO0O0oO0O0o0Oo o0o0o0oOoO0oOo0OoO;
    public TextView o0o0oO0o0O0O0OoOo0;
    public TextView oO0O0O0O0oOoO0O0Oo;
    public LinearLayout oO0o0O0O0o0o0oOo0o;
    public CheckBox oO0o0o0O0O0oOoOo0o;
    public final int oOo0Oo0oO0Oo0O0Oo0;
    public TextView oOoO0O0O0o0oOoOoO0;

    public o0OoO0o0Oo0o0o0OoO(Activity activity, int i, com.github.catvod.spider.merge.O0OoOoO0OoO0o0O0Oo.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o) {
        this.o0OoO0oO0oOoO0O0oO = new WeakReference(activity);
        this.oOo0Oo0oO0Oo0O0Oo0 = i;
        this.O0OoO0OoOoOo0oO0oO = o0O0o0OoOo0oO0oO0o;
        this.O0o0oOoOo0oOoO0o0O = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O(activity, i);
    }

    public static void o0OoO0oO0oOoO0O0oO(TextView textView, String str, View.OnClickListener onClickListener) {
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(4);
            textView.setOnClickListener(null);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
            textView.setOnClickListener(onClickListener);
            textView.setOnFocusChangeListener(new o0OoO0oO0oOoO0O0oO(2));
        }
    }

    public final void O0O0o0OoOo0oO0oO0o() {
        Activity activity = (Activity) this.o0OoO0oO0oOoO0O0oO.get();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        LinearLayout linearLayout = new LinearLayout(activity);
        this.O0O0o0OoOo0oO0oO0o = linearLayout;
        linearLayout.setOrientation(1);
        this.o0o0oO0o0O0O0OoOo0 = new TextView(activity);
        this.oOoO0O0O0o0oOoOoO0 = new TextView(activity);
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.O0o0oOoOo0oOoO0o0O;
        TextView textViewO0OoO0oO0oOoO0O0oO = o0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO();
        this.oO0O0O0O0oOoO0O0Oo = textViewO0OoO0oO0oOoO0O0oO;
        this.oO0o0O0O0o0o0oOo0o = o0o0oOoOo0oOoO0o0O.OoO0oOoO0O0Oo0oO0o(this.o0o0oO0o0O0O0OoOo0, this.oOoO0O0O0o0oOoOoO0, textViewO0OoO0oO0oOoO0O0oO);
        this.o0OoO0o0Oo0o0o0OoO = o0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO();
        TextView textViewO0OoO0OoOoOo0oO0oO = o0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO();
        this.o0o0o0OoOo0o0oO0oO = textViewO0OoO0OoOoOo0oO0oO;
        this.O0oOoOoO0O0O0O0o0O = o0o0oOoOo0oOoO0o0O.o0o0o0OoOo0o0oO0oO(o0o0oOoOo0oOoO0o0O.oO0OoOoO0o0Oo0Oo0o(this.oO0o0O0O0o0o0oOo0o, this.O0O0o0OoOo0oO0oO0o, o0o0oOoOo0oOoO0o0O.O0oOo0OoOo0o0o0o0o(this.o0OoO0o0Oo0o0o0OoO, textViewO0OoO0OoOoOo0oO0oO)), this, true);
        this.o0o0o0oOoO0oOo0OoO = new o0O0oO0O0oO0O0o0Oo(activity);
        com.github.catvod.spider.merge.O0OoOoO0OoO0o0O0Oo.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = this.O0OoO0OoOoOo0oO0oO;
        o0O0o0OoOo0oO0oO0o.O0O0o0OoOo0oO0oO0o = this;
        o0O0o0OoOo0oO0oO0o.O0O0o0OoOo0oO0oO0o();
    }

    public final void O0OoO0OoOoOo0oO0oO(TextView textView, com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O) {
        if (textView == null) {
            return;
        }
        boolean z = o0o0oOoOo0oOoO0o0O.o0OoOoOo0O0OoOoOo0;
        textView.setText(o0o0oOoOo0oOoO0o0O.o0O0oO0O0oO0O0o0Oo);
        textView.setTextColor(z ? -1 : -7631989);
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O2 = this.O0o0oOoOo0oOoO0o0O;
        textView.setBackground(z ? o0o0oOoOo0oOoO0o0O2.o0O0oO0O0oO0O0o0Oo(this.oOo0Oo0oO0Oo0O0Oo0, -14737633, 14) : o0o0oOoOo0oOoO0o0O2.O0oOoO0O0Oo0OoOo0o(-921103, 14));
        textView.setEnabled(z);
        textView.setOnClickListener(new o0o0oO0o0O0O0OoOo0(this, 3));
    }

    public final EditText O0o0oOoOo0oOoO0o0O(Activity activity, String str, String str2) {
        EditText editText = new EditText(activity);
        editText.setHint(str);
        editText.setText(str2);
        editText.setTextSize(2, 15.0f);
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.O0o0oOoOo0oOoO0o0O;
        editText.setPadding(o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(14), o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(14), o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(14), o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(14));
        editText.setBackground(o0o0oOoOo0oOoO0o0O.o0OoOoOo0O0OoOoOo0(-1, 16, -1710619, this.oOo0Oo0oO0Oo0O0Oo0));
        o0o0oOoOo0oOoO0o0O.getClass();
        editText.setOnFocusChangeListener(new o0OoO0oO0oOoO0O0oO(0));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(12);
        editText.setLayoutParams(layoutParams);
        return editText;
    }

    public final TextView O0oOoOoO0O0O0O0o0O(Activity activity, String str) {
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(-10066330);
        textView.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.O0o0oOoOo0oOoO0o0O;
        layoutParams.bottomMargin = o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(8);
        layoutParams.topMargin = o0o0oOoOo0oOoO0o0O.oO0oO0oOo0oO0oO0Oo(6);
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    public final boolean o0o0o0oOoO0oOo0OoO() {
        AlertDialog alertDialog = this.O0oOoOoO0O0O0O0o0O;
        return alertDialog != null && alertDialog.isShowing();
    }

    public final void oOo0Oo0oO0Oo0O0Oo0(String str, String str2, boolean z) {
        TextView textView;
        o0OoO0oO0oOoO0O0oO(this.o0OoO0o0Oo0o0o0OoO, str, new o0o0oO0o0O0O0OoOo0(this, 1 == true ? 1 : 0));
        o0OoO0oO0oOoO0O0oO(this.o0o0o0OoOo0o0oO0oO, str2, new o0o0oO0o0O0O0OoOo0(this, 2));
        this.o0o0o0OoOo0o0oO0oO.setEnabled(z && !TextUtils.isEmpty(str2));
        this.o0OoO0o0Oo0o0o0OoO.setSelected(false);
        this.o0o0o0OoOo0o0oO0oO.setSelected(false);
        if (z && this.o0o0o0OoOo0o0oO0oO.getVisibility() == 0 && (textView = this.o0o0o0OoOo0o0oO0oO) != null) {
            textView.post(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O(4, textView));
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        AwInit.run(new oO0o0O0O0o0o0oOo0o(this, 0));
        this.O0OoO0OoOoOo0oO0oO.o0o0oO0o0O0O0OoOo0();
        if (com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO == this.O0OoO0OoOoOo0oO0oO) {
            com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO = null;
        }
        this.O0oOoOoO0O0O0O0o0O = null;
    }
}
