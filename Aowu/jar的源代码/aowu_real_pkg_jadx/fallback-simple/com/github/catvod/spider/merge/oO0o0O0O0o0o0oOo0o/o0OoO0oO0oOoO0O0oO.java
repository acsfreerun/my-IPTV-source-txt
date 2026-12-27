package com.github.catvod.spider.merge.oO0o0O0O0o0o0oOo0o;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO.o0O0oO0O0oO0O0o0Oo;
import java.util.Objects;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class o0OoO0oO0oOoO0O0oO implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ oOo0Oo0oO0Oo0O0Oo0 oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ o0OoO0oO0oOoO0O0oO(oOo0Oo0oO0Oo0O0Oo0 r1, int r2) {
        this.o0OoO0oO0oOoO0O0oO = r2;
        this.oOo0Oo0oO0Oo0O0Oo0 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int r0 = this.o0OoO0oO0oOoO0O0oO;
        oOo0Oo0oO0Oo0O0Oo0 r1 = this.oOo0Oo0oO0Oo0O0Oo0;
        switch(r0) {
            case 0: goto L9;
            default: goto L42;
        };
    L9:
        ViewGroup r02 = r1.O0O0o0OoOo0oO0oO0o;
        if (r02 != null) goto L12;
        return;
    L12:
        if (r1.O0oOoOoO0O0O0O0o0O() == false) goto L15;
        return;
    L15:
        if (r02.findViewWithTag(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10207, new byte[]{-102, 34, -102, 53, -102, 30, -102, 36, -102, 38, -102, 40, -102, 40, -102, 49, -102, 20, -102, 57, -102, 44, -102, 41, -102, 61, -102, 45, -102, 37, -102, 19, -102, 49, -102, 39, -102, 37, -102, 36, -102, 56, -102, 56})) != null) goto L48;
        Activity r2 = r1.o0OoO0oO0oOoO0O0oO;
        TextView r6 = null;
        if (r1.O0oOoOoO0O0O0O0o0O() == true) goto L39;
        TextView r4 = new TextView(r2);
        int r7 = r02.getChildCount();
        if (r7 <= 2) goto L25;
        View r72 = r02.getChildAt(r7 - 2);
        if ((r72 instanceof TextView) == false) goto L25;
        TextView r73 = (TextView) r72;
    L26:
        if (r73 == null) goto L39;
        ViewGroup.LayoutParams r62 = r73.getLayoutParams();
        if (r62 != null) goto L31;
    L35:
        r4.setTextColor(r73.getCurrentTextColor());
        r4.setTextSize(r73.getTextSize() / r2.getResources().getDisplayMetrics().scaledDensity);
        r4.setGravity(r73.getGravity());
        r4.setPadding(r73.getPaddingLeft(), r73.getPaddingTop(), r73.getPaddingRight(), r73.getPaddingBottom());
        Drawable r22 = r73.getBackground();
        if (r22 == null) goto L38;
        Drawable.ConstantState r23 = r22.getConstantState();
        Objects.requireNonNull(r23);
        r4.setBackground(r23.newDrawable());
    L38:
        r4.setFocusable(r73.isFocusable());
        r4.setFocusableInTouchMode(r73.isFocusableInTouchMode());
        r4.setText(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24534), new byte[]{71, 1, 70, -86, 77, -49, 76, -93}));
        r4.setTextColor(Color.parseColor(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9428), new byte[]{127, 106, 127, 14, 127, 13, 127, 12, 127, 11, 127, 9, 127, 13, 127, 125, 127, 3})));
        r4.setOnClickListener(new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.O0OoO0OoOoOo0oO0oO(6, r1));
        r4.setOnLongClickListener(new com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O(5, r1));
        r4.setTag(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26141), new byte[]{-71, 45, -71, 59, -71, 19, -71, 40, -71, 45, -71, 34, -71, 33, -71, 57, -71, 19, -71, 63, -71, 41, -71, 45, -71, 62, -71, 47, -71, 36, -71, 19, -71, 46, -71, 57, -71, 56, -71, 56, -71, 35, -71, 34}));
        r6 = r4;
        goto L39
    L31:
        if ((r62 instanceof LinearLayout.LayoutParams) == false) goto L33;
        ViewGroup.LayoutParams r8 = new LinearLayout.LayoutParams((LinearLayout.LayoutParams) r62);
    L34:
        r4.setLayoutParams(r8);
        goto L35
    L33:
        r8 = new ViewGroup.LayoutParams(r62);
    L25:
        r73 = null;
    L39:
        if (r6 == null) goto L46;
        r02.addView(r6, Math.max(0, r02.getChildCount() - 2));
        return;
    L46:
        return;
    L48:
        return;
    L42:
        o0O0oO0O0oO0O0o0Oo.o0o0o0OoOo0o0oO0oO(r1.O0o0oOoOo0oOoO0o0O(), true);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }
}
