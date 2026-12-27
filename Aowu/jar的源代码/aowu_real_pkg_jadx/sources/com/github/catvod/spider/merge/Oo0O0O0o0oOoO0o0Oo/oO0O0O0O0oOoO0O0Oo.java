package com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO;
import com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O.OoO0oOoO0O0Oo0oO0o;
import com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0oOo0OoOo0o0o0o0o;
import com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0O0oO0O0oO0O0o0Oo;
import com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0OoOoOo0O0OoOoOo0;
import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class oO0O0O0O0oOoO0O0Oo {
    public final Serializable O0O0o0OoOo0oO0oO0o;
    public final Object O0OoO0OoOoOo0oO0oO;
    public final Object O0o0oOoOo0oOoO0o0O;
    public final Object O0oOoOoO0O0O0O0o0O;
    public int o0OoO0oO0oOoO0O0oO;
    public final Serializable o0o0o0oOoO0oOo0OoO;
    public Object oO0o0O0O0o0o0oOo0o;
    public final Object oOo0Oo0oO0Oo0O0Oo0;

    public oO0O0O0O0oOoO0O0Oo(Activity activity) {
        this.o0o0o0oOoO0oOo0OoO = new ArrayList();
        this.O0O0o0OoOo0oO0oO0o = new ArrayList();
        this.o0OoO0oO0oOoO0O0oO = 0;
        this.oOo0Oo0oO0Oo0O0Oo0 = activity;
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(activity);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.O0OoO0OoOoOo0oO0oO = horizontalScrollView;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        linearLayout2.setLayoutParams(layoutParams);
        int iO0oOoOoO0O0O0O0o0O = o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(activity, 16);
        linearLayout2.setPadding(iO0oOoOoO0O0O0O0o0O, 0, iO0oOoOoO0O0O0O0o0O, o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(activity, 8));
        this.O0o0oOoOo0oOoO0o0O = linearLayout2;
        View view = new View(activity);
        view.setLayoutParams(new LinearLayout.LayoutParams(0, o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(activity, 2)));
        view.setBackgroundColor(Color.parseColor(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24074, new byte[]{73, 70, 73, 86, 73, 86, 73, 95, 73, 87, 73, 38, 73, 80})));
        view.setVisibility(4);
        this.O0oOoOoO0O0O0O0o0O = view;
        linearLayout.addView(linearLayout2);
        linearLayout.addView(view);
        horizontalScrollView.addView(linearLayout);
    }

    public void O0OoO0OoOoOo0oO0oO(int i, boolean z) {
        ArrayList arrayList = (ArrayList) this.o0o0o0oOoO0oOo0OoO;
        ArrayList arrayList2 = (ArrayList) this.O0O0o0OoOo0oO0oO0o;
        if (i < 0 || i >= arrayList2.size()) {
            return;
        }
        int i2 = 0;
        int i3 = 0;
        while (i3 < arrayList.size()) {
            O0oOo0OoOo0o0o0o0o o0oOo0OoOo0o0o0o0o = (O0oOo0OoOo0o0o0o0o) arrayList.get(i3);
            arrayList.set(i3, new O0oOo0OoOo0o0o0o0o(o0oOo0OoOo0o0o0o0o.oOo0Oo0oO0Oo0O0Oo0, o0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO, i3 == i));
            i3++;
        }
        this.o0OoO0oO0oOoO0O0oO = i;
        O0oOoOoO0O0O0O0o0O();
        oOo0Oo0oO0Oo0O0Oo0();
        if (!z) {
            ((TextView) arrayList2.get(i)).requestFocus();
            ((TextView) arrayList2.get(i)).getText().toString();
            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = (com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) this.oO0o0O0O0o0o0oOo0o;
            if (o0O0o0OoOo0oO0oO0o != null) {
                ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO).oOo0oO0oOo0Oo0o0oO(new o0OoOoOo0O0OoOoOo0(i, Boolean.FALSE));
                return;
            }
            return;
        }
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((TextView) obj).clearFocus();
        }
        ((TextView) arrayList2.get(i)).getText().toString();
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o2 = (com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) this.oO0o0O0O0o0o0oOo0o;
        if (o0O0o0OoOo0oO0oO0o2 != null) {
            ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) o0O0o0OoOo0oO0oO0o2.o0OoO0oO0oOoO0O0oO).oOo0oO0oOo0Oo0o0oO(new o0OoOoOo0O0OoOoOo0(i, Boolean.TRUE));
        }
    }

    public void O0o0oOoOo0oOoO0o0O(int i, float f) {
        View view = (View) this.O0oOoOoO0O0O0O0o0O;
        ArrayList arrayList = (ArrayList) this.O0O0o0OoOo0oO0oO0o;
        if (arrayList.isEmpty()) {
            return;
        }
        view.setVisibility(0);
        TextView textView = (TextView) arrayList.get(i);
        int iMax = Math.max(0, Math.min(i + 1, arrayList.size() - 1));
        int left = ((LinearLayout) this.O0o0oOoOo0oOoO0o0O).getLeft();
        if (iMax == i || f <= 0.0f) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            int width = textView.getWidth();
            int iMeasureText = (int) textView.getPaint().measureText(textView.getText().toString());
            layoutParams.width = iMeasureText;
            layoutParams.leftMargin = textView.getLeft() + left + ((width - iMeasureText) / 2);
            view.setLayoutParams(layoutParams);
            return;
        }
        TextView textView2 = (TextView) arrayList.get(iMax);
        float left2 = textView.getLeft() + left;
        float width2 = textView.getWidth();
        float fMeasureText = textView.getPaint().measureText(textView.getText().toString());
        float f2 = ((width2 - fMeasureText) / 2.0f) + left2;
        float left3 = textView2.getLeft() + left;
        float width3 = textView2.getWidth();
        float fMeasureText2 = textView2.getPaint().measureText(textView2.getText().toString());
        float f3 = ((width3 - fMeasureText2) / 2.0f) + left3;
        float f4 = ((f3 - f2) * f * 0.8f) + f2;
        float f5 = (((f3 + fMeasureText2) - f2) - fMeasureText) * f * 1.0f;
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams2.width = (int) ((f5 + (f2 + fMeasureText)) - f4);
        layoutParams2.leftMargin = (int) f4;
        view.setLayoutParams(layoutParams2);
    }

    public void O0oOoOoO0O0O0O0o0O() {
        ArrayList arrayList = (ArrayList) this.O0O0o0OoOo0oO0oO0o;
        int i = 0;
        while (i < arrayList.size()) {
            o0OoO0oO0oOoO0O0oO.oO0oO0oOo0oO0oO0Oo((TextView) arrayList.get(i), i == this.o0OoO0oO0oOoO0O0oO);
            i++;
        }
        if (this.o0OoO0oO0oOoO0O0oO < arrayList.size()) {
            O0o0oOoOo0oOoO0o0O(this.o0OoO0oO0oOoO0O0oO, 0.0f);
        }
    }

    public void o0OoO0oO0oOoO0O0oO(String str) {
        ArrayList arrayList = (ArrayList) this.o0o0o0oOoO0oOo0OoO;
        int size = arrayList.size();
        arrayList.add(new O0oOo0OoOo0o0o0o0o(str, size, false));
        Context context = (Context) this.oOo0Oo0oO0Oo0O0Oo0;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(14.0f);
        textView.setTextColor(Color.parseColor(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25209, new byte[]{-83, 72, -42, -116, -21, 99, -11, -108, 122, -17, -67, 82, -34, -116})));
        int iO0oOoOoO0O0O0O0o0O = o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context, 12);
        textView.setPadding(iO0oOoOoO0O0O0O0o0O, o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context, 8), iO0oOoOoO0O0O0O0o0O, o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context, 4));
        textView.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context, 16), 0);
        textView.setLayoutParams(layoutParams);
        textView.setBackgroundResource(o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(context));
        textView.setOnClickListener(new OoO0oOoO0O0Oo0oO0o(this, size, 1));
        ((LinearLayout) this.O0o0oOoOo0oOoO0o0O).addView(textView);
        ((ArrayList) this.O0O0o0OoOo0oO0oO0o).add(textView);
        if (size == 0) {
            O0o0oOoOo0oOoO0o0O(0, 0.0f);
        }
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = (com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) this.oO0o0O0O0o0o0oOo0o;
        if (o0O0o0OoOo0oO0oO0o != null) {
            ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO).oOo0oO0oOo0Oo0o0oO(new o0O0oO0O0oO0O0o0Oo());
        }
    }

    public void oOo0Oo0oO0Oo0O0Oo0() {
        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) this.O0OoO0OoOoOo0oO0oO;
        int i = this.o0OoO0oO0oOoO0O0oO;
        LinearLayout linearLayout = (LinearLayout) this.O0o0oOoOo0oOoO0o0O;
        if (i < linearLayout.getChildCount()) {
            View childAt = linearLayout.getChildAt(this.o0OoO0oO0oOoO0O0oO);
            int width = horizontalScrollView.getWidth();
            horizontalScrollView.smoothScrollTo(Math.max(0, Math.min(((childAt.getWidth() / 2) + childAt.getLeft()) - (width / 2), Math.max(0, linearLayout.getWidth() - width))), 0);
        }
    }

    public oO0O0O0O0oOoO0O0Oo(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.oOo0Oo0oO0Oo0O0Oo0 = str2;
        this.o0OoO0oO0oOoO0O0oO = i;
        this.O0OoO0OoOoOo0oO0oO = str3;
        this.O0o0oOoOo0oOoO0o0O = str4;
        this.oO0o0O0O0o0o0oOo0o = str5;
        this.O0oOoOoO0O0O0O0o0O = str6;
        this.o0o0o0oOoO0oOo0OoO = str7;
        this.O0O0o0OoOo0oO0oO0o = str8;
    }

    public oO0O0O0O0oOoO0O0Oo(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7) {
        this(str, str2, i, str3, str4, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8319), new byte[]{33, -82, 33, -125, 33, -128, 33, -123, 33, -128, 33, -115}), str5, str6, str7);
    }
}
