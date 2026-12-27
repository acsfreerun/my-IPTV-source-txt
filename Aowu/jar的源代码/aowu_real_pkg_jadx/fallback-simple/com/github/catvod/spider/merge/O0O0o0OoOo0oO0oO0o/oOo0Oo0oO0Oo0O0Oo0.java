package com.github.catvod.spider.merge.O0O0o0OoOo0oO0oO0o;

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
public final /* synthetic */ class oOo0Oo0oO0Oo0O0Oo0 implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ O0oOoOoO0O0O0O0o0O oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ oOo0Oo0oO0Oo0O0Oo0(O0oOoOoO0O0O0O0o0O r1, int r2) {
        this.o0OoO0oO0oOoO0O0oO = r2;
        this.oOo0Oo0oO0Oo0O0Oo0 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int r0 = this.o0OoO0oO0oOoO0O0oO;
        O0oOoOoO0O0O0O0o0O r1 = this.oOo0Oo0oO0Oo0O0Oo0;
        switch(r0) {
            case 0: goto L9;
            default: goto L40;
        };
    L9:
        ViewGroup r02 = (ViewGroup) r1.O0O0o0OoOo0oO0oO0o;
        if (r1.O0oOoOoO0O0O0O0o0O() == false) goto L13;
        return;
    L13:
        if (r02.findViewWithTag(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3815, new byte[]{-61, 72, -61, 95, -61, 116, -61, 78, -61, 76, -61, 66, -61, 66, -61, 91, -61, 126, -61, 83, -61, 70, -61, 67, -61, 87, -61, 71, -61, 79, -61, 121, -61, 91, -61, 77, -61, 79, -61, 78, -61, 82, -61, 82})) != null) goto L45;
        Activity r3 = r1.o0OoO0oO0oOoO0O0oO;
        int r5 = 0;
        TextView r7 = null;
        if (r1.O0oOoOoO0O0O0O0o0O() == true) goto L37;
        TextView r4 = new TextView(r3);
        int r8 = r02.getChildCount();
        if (r8 <= 2) goto L23;
        View r82 = r02.getChildAt(r8 - 2);
        if ((r82 instanceof TextView) == false) goto L23;
        TextView r83 = (TextView) r82;
    L24:
        if (r83 == null) goto L37;
        ViewGroup.LayoutParams r72 = r83.getLayoutParams();
        if (r72 != null) goto L29;
    L33:
        r4.setTextColor(r83.getCurrentTextColor());
        r4.setTextSize(r83.getTextSize() / r3.getResources().getDisplayMetrics().scaledDensity);
        r4.setGravity(r83.getGravity());
        r4.setPadding(r83.getPaddingLeft(), r83.getPaddingTop(), r83.getPaddingRight(), r83.getPaddingBottom());
        Drawable r32 = r83.getBackground();
        if (r32 == null) goto L36;
        Drawable.ConstantState r33 = r32.getConstantState();
        Objects.requireNonNull(r33);
        r4.setBackground(r33.newDrawable());
    L36:
        r4.setFocusable(r83.isFocusable());
        r4.setFocusableInTouchMode(r83.isFocusableInTouchMode());
        r4.setText(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15000, new byte[]{-75, -76, -92, 125, 39, 41, 98, 93}));
        r4.setTextColor(Color.parseColor(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 30239, new byte[]{81, 76, 81, 41, 81, 41, 81, 41, 81, 41, 81, 42, 81, 45, 81, 92, 81, 45})));
        r4.setOnClickListener(new O0OoO0OoOoOo0oO0oO(r5, r1));
        r4.setOnLongClickListener(new O0o0oOoOo0oOoO0o0O(r5, r1));
        r4.setTag(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32554), new byte[]{-48, 101, -48, 114, -48, 89, -48, 99, -48, 97, -48, 111, -48, 111, -48, 118, -48, 83, -48, 126, -48, 107, -48, 110, -48, 122, -48, 106, -48, 98, -48, 84, -48, 118, -48, 96, -48, 98, -48, 99, -48, 127, -48, 127}));
        r7 = r4;
        goto L37
    L29:
        if ((r72 instanceof LinearLayout.LayoutParams) == false) goto L31;
        ViewGroup.LayoutParams r9 = new LinearLayout.LayoutParams((LinearLayout.LayoutParams) r72);
    L32:
        r4.setLayoutParams(r9);
        goto L33
    L31:
        r9 = new ViewGroup.LayoutParams(r72);
    L23:
        r83 = null;
    L37:
        if (r7 == null) goto L43;
        r02.addView(r7, Math.max(0, r02.getChildCount() - 2));
        return;
    L43:
        return;
    L45:
        return;
    L40:
        o0O0oO0O0oO0O0o0Oo.o0o0o0OoOo0o0oO0oO(r1.O0o0oOoOo0oOoO0o0O(), true);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }
}
