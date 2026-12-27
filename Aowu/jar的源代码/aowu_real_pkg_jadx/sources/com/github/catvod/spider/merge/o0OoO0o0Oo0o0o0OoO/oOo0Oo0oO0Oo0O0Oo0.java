package com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class oOo0Oo0oO0Oo0O0Oo0 {
    public final com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o O0O0o0OoOo0oO0oO0o;
    public final LinearLayout O0OoO0OoOoOo0oO0oO;
    public final ScrollView O0o0oOoOo0oOoO0o0O;
    public final LinearLayout O0oOoOoO0O0O0O0o0O;
    public final Context o0OoO0oO0oOoO0O0oO;
    public final ProgressBar o0o0o0oOoO0oOo0OoO;
    public int o0o0oO0o0O0O0OoOo0;
    public com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o oO0o0O0O0o0o0oOo0o;
    public final boolean oOo0Oo0oO0Oo0O0Oo0;
    public ArrayList oOoO0O0O0o0oOoOoO0 = new ArrayList();
    public int oO0O0O0O0oOoO0O0Oo = -1;

    public oOo0Oo0oO0Oo0O0Oo0(Context context, boolean z) {
        this.o0OoO0oO0oOoO0O0oO = context;
        this.oOo0Oo0oO0Oo0O0Oo0 = z;
        this.O0O0o0OoOo0oO0oO0o = new com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        int iO0oOoOoO0O0O0O0o0O = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context, 12);
        linearLayout.setPadding(iO0oOoOoO0O0O0O0o0O, iO0oOoOoO0O0O0O0o0O, iO0oOoOoO0O0O0O0o0O, iO0oOoOoO0O0O0O0o0O);
        this.O0OoO0OoOoOo0oO0oO = linearLayout;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        scrollView.setVerticalScrollBarEnabled(true);
        this.O0o0oOoOo0oOoO0o0O = scrollView;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.O0oOoOoO0O0O0O0o0O = linearLayout2;
        ProgressBar progressBar = new ProgressBar(context);
        int iO0oOoOoO0O0O0O0o0O2 = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context, 32);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iO0oOoOoO0O0O0O0o0O2, iO0oOoOoO0O0O0O0o0O2);
        layoutParams.gravity = 17;
        int iO0oOoOoO0O0O0O0o0O3 = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context, 20);
        layoutParams.setMargins(0, iO0oOoOoO0O0O0O0o0O3, 0, iO0oOoOoO0O0O0O0o0O3);
        progressBar.setLayoutParams(layoutParams);
        this.o0o0o0oOoO0oOo0OoO = progressBar;
        scrollView.addView(linearLayout2);
        linearLayout.addView(scrollView);
        linearLayout.addView(progressBar);
        progressBar.setVisibility(8);
        scrollView.setVisibility(0);
    }

    public static View o0OoO0oO0oOoO0O0oO(ViewGroup viewGroup) {
        View viewO0OoO0oO0oOoO0O0oO;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.isFocusable() && childAt.getVisibility() == 0) {
                return childAt;
            }
            if ((childAt instanceof ViewGroup) && (viewO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO((ViewGroup) childAt)) != null) {
                return viewO0OoO0oO0oOoO0O0oO;
            }
        }
        return null;
    }

    public static boolean oOo0Oo0oO0Oo0O0Oo0(View view, ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt == view) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && oOo0Oo0oO0Oo0O0Oo0(view, (ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    public final boolean O0OoO0OoOoOo0oO0oO() {
        LinearLayout linearLayout = this.O0oOoOoO0O0O0O0o0O;
        try {
            if (linearLayout.getChildCount() <= 0) {
                return this.O0o0oOoOo0oOoO0o0O.requestFocus();
            }
            View childAt = linearLayout.getChildAt(0);
            return (!(childAt instanceof ViewGroup) || ((ViewGroup) childAt).getChildCount() <= 0) ? childAt.requestFocus() : ((ViewGroup) childAt).getChildAt(0).requestFocus();
        } catch (Exception unused) {
            return false;
        }
    }

    public final void O0o0oOoOo0oOoO0o0O(List list) {
        int iMin;
        final int i;
        this.oOoO0O0O0o0oOoOoO0 = new ArrayList(list);
        LinearLayout linearLayout = this.O0oOoOoO0O0O0O0o0O;
        linearLayout.removeAllViews();
        this.oO0O0O0O0oOoO0O0Oo = -1;
        if (list.isEmpty()) {
            return;
        }
        boolean z = this.oOo0Oo0oO0Oo0O0Oo0;
        Context context = this.o0OoO0oO0oOoO0O0oO;
        int i2 = 0;
        if (!z) {
            for (final int i3 = 0; i3 < list.size(); i3++) {
                final com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o = (com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0o0O0O0o0o0oOo0o) list.get(i3);
                TextView textView = new TextView(context);
                com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO(textView, context);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                marginLayoutParams.setMargins(0, 0, 0, 0);
                textView.setLayoutParams(marginLayoutParams);
                textView.setBackground(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(context));
                textView.setText(oo0o0o0o0o0o0ooo0o.oOo0Oo0oO0Oo0O0Oo0);
                final int i4 = 1;
                textView.setOnClickListener(new View.OnClickListener(this) { // from class: com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0OoO0oO0oOoO0O0oO
                    public final /* synthetic */ oOo0Oo0oO0Oo0O0Oo0 oOo0Oo0oO0Oo0O0Oo0;

                    {
                        this.oOo0Oo0oO0Oo0O0Oo0 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i5 = i4;
                        com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o2 = oo0o0o0o0o0o0ooo0o;
                        int i6 = i3;
                        oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = this.oOo0Oo0oO0Oo0O0Oo0;
                        switch (i5) {
                            case 0:
                                ooo0oo0oo0oo0o0oo0.oO0O0O0O0oOoO0O0Oo = i6;
                                com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = ooo0oo0oo0oo0o0oo0.oO0o0O0O0o0o0oOo0o;
                                if (o0O0o0OoOo0oO0oO0o != null) {
                                    ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO).o0Oo0oO0o0oO0OoO0o(new com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oOo0Oo0oO0Oo0O0Oo0(oo0o0o0o0o0o0ooo0o2, i6, ooo0oo0oo0oo0o0oo0.o0o0oO0o0O0O0OoOo0));
                                    break;
                                }
                                break;
                            default:
                                ooo0oo0oo0oo0o0oo0.oO0O0O0O0oOoO0O0Oo = i6;
                                com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o2 = ooo0oo0oo0oo0o0oo0.oO0o0O0O0o0o0oOo0o;
                                if (o0O0o0OoOo0oO0oO0o2 != null) {
                                    ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) o0O0o0OoOo0oO0oO0o2.o0OoO0oO0oOoO0O0oO).o0Oo0oO0o0oO0OoO0o(new com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oOo0Oo0oO0Oo0O0Oo0(oo0o0o0o0o0o0ooo0o2, i6, ooo0oo0oo0oo0o0oo0.o0o0oO0o0O0O0OoOo0));
                                    break;
                                }
                                break;
                        }
                    }
                });
                textView.post(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O(11, textView));
                if (i3 < list.size() - 1) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                    marginLayoutParams2.setMargins(0, 0, 0, com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context, 20));
                    textView.setLayoutParams(marginLayoutParams2);
                }
                linearLayout.addView(textView);
            }
            return;
        }
        com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = this.O0O0o0OoOo0oO0oO0o;
        Context context2 = (Context) o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO;
        if (list.isEmpty()) {
            iMin = 1;
        } else {
            int i5 = o0O0o0OoOo0oO0oO0o.OoO0O0O0O0Oo0oO0O0().o0OoO0oO0oOoO0O0oO;
            int iO0oOoOoO0O0O0O0o0O = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context2, 8);
            int iO0oOoOoO0O0O0O0o0O2 = (i5 - (com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context2, 12) * 2)) - (3 * iO0oOoOoO0O0O0O0o0O);
            int iO0oOoOoO0O0O0O0o0O3 = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context2, 16);
            TextView textView2 = new TextView(context2);
            textView2.setTextSize(14.0f);
            int iO0oOoOoO0O0O0O0o0O4 = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context2, 8);
            textView2.setPadding(iO0oOoOoO0O0O0O0o0O4, iO0oOoOoO0O0O0O0o0O4, iO0oOoOoO0O0O0O0o0O4, iO0oOoOoO0O0O0O0o0O4);
            Iterator it = list.iterator();
            int iMax = 1;
            int i6 = 0;
            float f = 0.0f;
            while (it.hasNext()) {
                com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o2 = (com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0o0O0O0o0o0oOo0o) it.next();
                textView2.setText(oo0o0o0o0o0o0ooo0o2.oOo0Oo0oO0Oo0O0Oo0);
                float fMeasureText = textView2.getPaint().measureText(oo0o0o0o0o0o0ooo0o2.oOo0Oo0oO0Oo0O0Oo0) + iO0oOoOoO0O0O0O0o0O3;
                f = f + fMeasureText + (i6 > 0 ? iO0oOoOoO0O0O0O0o0O : 0.0f);
                if (f <= iO0oOoOoO0O0O0O0o0O2) {
                    int i7 = i6 + 1;
                    iMax = Math.max(iMax, i7);
                    i6 = i7;
                } else {
                    f = fMeasureText;
                    i6 = 1;
                }
            }
            iMin = Math.min(iMax, 4);
        }
        Context context3 = (Context) o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO;
        int i8 = iMin - 1;
        int iMin2 = ((Math.min(context3.getResources().getDisplayMetrics().widthPixels, context3.getResources().getDisplayMetrics().heightPixels) - (com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context3, 12) * 2)) - (com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context3, 8) * i8)) / iMin;
        LinearLayout linearLayout2 = null;
        final int i9 = 0;
        int i10 = 0;
        while (i9 < list.size()) {
            final com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o3 = (com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0o0O0O0o0o0oOo0o) list.get(i9);
            if (i10 == 0) {
                linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(i2);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.setMargins(i2, i2, i2, com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context, 20));
                linearLayout2.setLayoutParams(layoutParams);
                linearLayout2.setGravity(8388611);
                linearLayout.addView(linearLayout2);
            }
            boolean z2 = i10 == i8;
            TextView textView3 = new TextView(context);
            com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO(textView3, context);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iMin2, -2);
            if (z2) {
                i = 0;
            } else {
                i = 0;
                layoutParams2.setMargins(0, 0, com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(context, 8), 0);
            }
            textView3.setLayoutParams(layoutParams2);
            textView3.setBackground(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(context));
            textView3.setText(oo0o0o0o0o0o0ooo0o3.oOo0Oo0oO0Oo0O0Oo0);
            textView3.setOnClickListener(new View.OnClickListener(this) { // from class: com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0OoO0oO0oOoO0O0oO
                public final /* synthetic */ oOo0Oo0oO0Oo0O0Oo0 oOo0Oo0oO0Oo0O0Oo0;

                {
                    this.oOo0Oo0oO0Oo0O0Oo0 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i52 = i;
                    com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o22 = oo0o0o0o0o0o0ooo0o3;
                    int i62 = i9;
                    oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = this.oOo0Oo0oO0Oo0O0Oo0;
                    switch (i52) {
                        case 0:
                            ooo0oo0oo0oo0o0oo0.oO0O0O0O0oOoO0O0Oo = i62;
                            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o2 = ooo0oo0oo0oo0o0oo0.oO0o0O0O0o0o0oOo0o;
                            if (o0O0o0OoOo0oO0oO0o2 != null) {
                                ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) o0O0o0OoOo0oO0oO0o2.o0OoO0oO0oOoO0O0oO).o0Oo0oO0o0oO0OoO0o(new com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oOo0Oo0oO0Oo0O0Oo0(oo0o0o0o0o0o0ooo0o22, i62, ooo0oo0oo0oo0o0oo0.o0o0oO0o0O0O0OoOo0));
                                break;
                            }
                            break;
                        default:
                            ooo0oo0oo0oo0o0oo0.oO0O0O0O0oOoO0O0Oo = i62;
                            com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o22 = ooo0oo0oo0oo0o0oo0.oO0o0O0O0o0o0oOo0o;
                            if (o0O0o0OoOo0oO0oO0o22 != null) {
                                ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) o0O0o0OoOo0oO0oO0o22.o0OoO0oO0oOoO0O0oO).o0Oo0oO0o0oO0OoO0o(new com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oOo0Oo0oO0Oo0O0Oo0(oo0o0o0o0o0o0ooo0o22, i62, ooo0oo0oo0oo0o0oo0.o0o0oO0o0O0O0OoOo0));
                                break;
                            }
                            break;
                    }
                }
            });
            textView3.post(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O(11, textView3));
            linearLayout2.addView(textView3);
            i10++;
            if (i10 >= iMin) {
                i10 = 0;
            }
            i9++;
            i2 = 0;
        }
    }
}
