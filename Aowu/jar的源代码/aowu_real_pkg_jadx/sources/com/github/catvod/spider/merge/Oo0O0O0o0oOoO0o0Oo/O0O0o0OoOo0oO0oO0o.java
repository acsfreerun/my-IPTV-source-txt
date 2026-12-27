package com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.oOo0Oo0oO0Oo0O0Oo0;
import com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0o0oOoOo0oOoO0o0O;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class O0O0o0OoOo0oO0oO0o {
    public final LinearLayout O0OoO0OoOoOo0oO0oO;
    public final Context o0OoO0oO0oOoO0O0oO;
    public com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o o0o0oO0o0O0O0OoOo0;
    public final int oO0o0O0O0o0o0oOo0o;
    public final HorizontalScrollView oOo0Oo0oO0Oo0O0Oo0;
    public final ArrayList O0o0oOoOo0oOoO0o0O = new ArrayList();
    public final Handler O0oOoOoO0O0O0O0o0O = new Handler(Looper.getMainLooper());
    public float o0o0o0oOoO0oOo0OoO = 0.0f;
    public boolean O0O0o0OoOo0oO0oO0o = false;

    public O0O0o0OoOo0oO0oO0o(Activity activity) {
        this.o0OoO0oO0oOoO0O0oO = activity;
        this.oO0o0O0O0o0o0oOo0o = ViewConfiguration.get(activity).getScaledTouchSlop();
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(activity);
        horizontalScrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setSmoothScrollingEnabled(true);
        this.oOo0Oo0oO0Oo0O0Oo0 = horizontalScrollView;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.O0OoO0OoOoOo0oO0oO = linearLayout;
        horizontalScrollView.addView(linearLayout);
        horizontalScrollView.setOnTouchListener(new O0oOoOoO0O0O0O0o0O(1, this));
        horizontalScrollView.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = this.o0OoO0oO0oOoO0O0oO;
                ArrayList arrayList = o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O;
                int scrollX = o0O0o0OoOo0oO0oO0o.oOo0Oo0oO0Oo0O0Oo0.getScrollX();
                int iO0o0oOoOo0oOoO0o0O = o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O();
                if (iO0o0oOoOo0oOoO0o0O <= 0 || arrayList.isEmpty()) {
                    return;
                }
                float f = scrollX / iO0o0oOoOo0oOoO0o0O;
                Math.max(0, Math.min(Math.max(0, Math.min((int) f, arrayList.size() - 1)) + 1, arrayList.size() - 1));
                com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o2 = o0O0o0OoOo0oO0oO0o.o0o0oO0o0O0O0OoOo0;
                if (o0O0o0OoOo0oO0oO0o2 != null) {
                    ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) o0O0o0OoOo0oO0oO0o2.o0OoO0oO0oOoO0O0oO).o0Oo0oO0o0oO0OoO0o(new O0o0oOoOo0oOoO0o0O(f));
                }
            }
        });
    }

    public final void O0O0o0OoOo0oO0oO0o(int i, List list, Boolean bool) {
        if (i >= 0) {
            ArrayList arrayList = this.O0o0oOoOo0oOoO0o0O;
            if (i < arrayList.size()) {
                if (bool == null) {
                    ((oOo0Oo0oO0Oo0O0Oo0) arrayList.get(i)).O0o0oOoOo0oOoO0o0O(list);
                    return;
                }
                oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = new oOo0Oo0oO0Oo0O0Oo0(this.o0OoO0oO0oOoO0O0oO, bool.booleanValue());
                ooo0oo0oo0oo0o0oo0.oO0o0O0O0o0o0oOo0o = this.o0o0oO0o0O0O0OoOo0;
                ooo0oo0oo0oo0o0oo0.o0o0oO0o0O0O0OoOo0 = i;
                arrayList.set(i, ooo0oo0oo0oo0o0oo0);
                FrameLayout frameLayout = (FrameLayout) this.O0OoO0OoOoOo0oO0oO.getChildAt(i);
                frameLayout.removeAllViews();
                frameLayout.addView(ooo0oo0oo0oo0o0oo0.O0OoO0OoOoOo0oO0oO);
                ooo0oo0oo0oo0o0oo0.O0o0oOoOo0oOoO0o0O(list);
            }
        }
    }

    public final int O0OoO0OoOoOo0oO0oO() {
        int scrollX = this.oOo0Oo0oO0Oo0O0Oo0.getScrollX();
        int iO0o0oOoOo0oOoO0o0O = O0o0oOoOo0oOoO0o0O();
        if (iO0o0oOoOo0oOoO0o0O > 0) {
            return ((iO0o0oOoOo0oOoO0o0O / 2) + scrollX) / iO0o0oOoOo0oOoO0o0O;
        }
        return 0;
    }

    public final int O0o0oOoOo0oOoO0o0O() {
        Context context = this.o0OoO0oO0oOoO0O0oO;
        int i = context.getResources().getDisplayMetrics().widthPixels;
        int i2 = context.getResources().getDisplayMetrics().heightPixels;
        return new com.github.catvod.spider.merge.o0O0oO0O0oO0O0o0Oo.oOo0Oo0oO0Oo0O0Oo0(i, i2, Math.min(i, i2), i > i2).O0OoO0OoOoOo0oO0oO;
    }

    public final boolean O0oOoOoO0O0O0O0o0O(int i) {
        if (i < 0) {
            return false;
        }
        ArrayList arrayList = this.O0o0oOoOo0oOoO0o0O;
        if (i < arrayList.size()) {
            return ((oOo0Oo0oO0Oo0O0Oo0) arrayList.get(i)).oOo0Oo0oO0Oo0O0Oo0;
        }
        return false;
    }

    public final int o0OoO0oO0oOoO0O0oO(boolean z) {
        Context context = this.o0OoO0oO0oOoO0O0oO;
        oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = new oOo0Oo0oO0Oo0O0Oo0(context, z);
        ArrayList arrayList = this.O0o0oOoOo0oOoO0o0O;
        int size = arrayList.size();
        ooo0oo0oo0oo0o0oo0.oO0o0O0O0o0o0oOo0o = this.o0o0oO0o0O0O0OoOo0;
        ooo0oo0oo0oo0o0oo0.o0o0oO0o0O0O0OoOo0 = size;
        arrayList.add(ooo0oo0oo0oo0o0oo0);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(O0o0oOoOo0oOoO0o0O(), -1));
        frameLayout.addView(ooo0oo0oo0oo0o0oo0.O0OoO0OoOoOo0oO0oO);
        this.O0OoO0OoOoOo0oO0oO.addView(frameLayout);
        return arrayList.size() - 1;
    }

    public final boolean o0o0o0oOoO0oOo0OoO() {
        ArrayList arrayList = this.O0o0oOoOo0oOoO0o0O;
        try {
            boolean zIsEmpty = arrayList.isEmpty();
            HorizontalScrollView horizontalScrollView = this.oOo0Oo0oO0Oo0O0Oo0;
            if (zIsEmpty) {
                return horizontalScrollView.requestFocus();
            }
            int scrollX = horizontalScrollView.getScrollX();
            int iO0o0oOoOo0oOoO0o0O = O0o0oOoOo0oOoO0o0O();
            int i = iO0o0oOoOo0oOoO0o0O > 0 ? ((iO0o0oOoOo0oOoO0o0O / 2) + scrollX) / iO0o0oOoOo0oOoO0o0O : 0;
            return i < arrayList.size() ? ((oOo0Oo0oO0Oo0O0Oo0) arrayList.get(i)).O0OoO0OoOoOo0oO0oO() : horizontalScrollView.requestFocus();
        } catch (Exception unused) {
            return false;
        }
    }

    public final void oOo0Oo0oO0Oo0O0Oo0() {
        ArrayList arrayList = this.O0o0oOoOo0oOoO0o0O;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oOo0Oo0oO0Oo0O0Oo0 ooo0oo0oo0oo0o0oo0 = (oOo0Oo0oO0Oo0O0Oo0) obj;
            ooo0oo0oo0oo0o0oo0.O0oOoOoO0O0O0O0o0O.removeAllViews();
            ooo0oo0oo0oo0o0oo0.oOoO0O0O0o0oOoOoO0.clear();
            ooo0oo0oo0oo0o0oo0.oO0O0O0O0oOoO0O0Oo = -1;
        }
        arrayList.clear();
        this.O0OoO0OoOoOo0oO0oO.removeAllViews();
        this.oOo0Oo0oO0Oo0O0Oo0.scrollTo(0, 0);
    }
}
