package com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO;

import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class O0oOoOoO0O0O0O0o0O implements View.OnTouchListener {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ Object oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ O0oOoOoO0O0O0O0o0O(int r1, Object r2) {
        this.o0OoO0oO0oOoO0O0oO = r1;
        this.oOo0Oo0oO0Oo0O0Oo0 = r2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r12, MotionEvent r13) {
        int r0 = this.o0OoO0oO0oOoO0O0oO;
        Object r1 = this.oOo0Oo0oO0Oo0O0Oo0;
        int r2 = 10;
        switch(r0) {
            case 0: goto L17;
            default: goto L4;
        };
    L4:
        com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o r14 = (com.github.catvod.spider.merge.oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o) r1;
        int r122 = r13.getAction();
        if (r122 == 0) goto L15;
        if (r122 == 1) goto L13;
        if (r122 == 2) goto L10;
    L16:
        return false;
    L10:
        if (Math.abs(r13.getRawX() - r14.o0o0o0oOoO0oOo0OoO) <= r14.oO0o0O0O0o0o0oOo0o) goto L16;
        r14.O0O0o0OoOo0oO0oO0o = true;
        goto L16
    L13:
        if (r14.O0O0o0OoOo0oO0oO0o == false) goto L16;
        r14.O0oOoOoO0O0O0O0o0O.postDelayed(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O(r2, r14), 150);
        goto L16
    L15:
        r14.o0o0o0oOoO0oOo0OoO = r13.getRawX();
        r14.O0O0o0OoOo0oO0oO0o = false;
        goto L16
    L17:
        o0O0oO0O0oO0O0o0Oo r15 = (o0O0oO0O0oO0O0o0Oo) r1;
        int r02 = r13.getAction();
        if (r02 == 0) goto L47;
        if (r02 == 1) goto L35;
        if (r02 != 2) goto L22;
        float r132 = r13.getRawY();
        r15.o0o0o0OoOo0o0oO0oO = r132;
        float r133 = r132 - r15.o0OoO0o0Oo0o0o0OoO;
        if (r133 <= r15.o0OoOoOo0O0OoOoOo0) goto L30;
        if (r15.O0oOo0OoOo0o0o0o0o == true) goto L30;
        r15.o0O0oO0O0oO0O0o0Oo = true;
        r12.setTranslationY(r133);
    L30:
        if (r15.o0O0oO0O0oO0O0o0Oo == false) goto L32;
    L33:
        return true;
    L32:
        if (r133 > r15.o0OoOoOo0O0OoOoOo0) goto L33;
        return false;
    L22:
        if (r02 == 3) goto L35;
        return false;
    L35:
        if (r15.o0O0oO0O0oO0O0o0Oo == false) goto L46;
        boolean r123 = r15.O0oOo0OoOo0o0o0o0o;
        if (r123 == true) goto L46;
        if ((r15.o0o0o0OoOo0o0oO0oO - r15.o0OoO0o0Oo0o0o0OoO) <= 200.0f) goto L43;
        if (r123 == true) goto L46;
        r15.O0oOo0OoOo0o0o0o0o = true;
        float r124 = r15.O0oOoOoO0O0O0O0o0O.getTranslationY();
        ObjectAnimator r125 = ObjectAnimator.ofFloat(r15.O0oOoOoO0O0O0O0o0O, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7678), new byte[]{105, -94, -76, -103, -38, 20, -19, 84, 118, -18, -69, 34, 93, -58, -82, -89, -41, 0, -21, -37, 117, -76, -70, -76}), new float[]{r124, r15.O0oOoOoO0O0O0O0o0O.getHeight() + r124});
        ObjectAnimator r134 = ObjectAnimator.ofFloat(r15.O0oOoOoO0O0O0O0o0O, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17139, new byte[]{-89, -60, -89, -56, -89, -41, -89, -50, -89, -64}), new float[]{r15.O0oOoOoO0O0O0O0o0O.getAlpha(), 0.0f});
        r125.setDuration(200);
        r134.setDuration(200);
        r125.addListener(new oO0O0O0O0oOoO0O0Oo(r15, 1));
        r125.start();
        r134.start();
        goto L46
    L43:
        if (r123 == true) goto L46;
        r15.O0oOo0OoOo0o0o0o0o = true;
        ObjectAnimator r126 = ObjectAnimator.ofFloat(r15.O0oOoOoO0O0O0O0o0O, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12190), new byte[]{-112, -96, -56, 24, 100, 84, -78, 116, -39, 126, -20, -22, -10, 34, -5, 85, 125, -7, 62, -89, -97, 10, 79, -21}), new float[]{r15.O0oOoOoO0O0O0O0o0O.getTranslationY(), 0.0f});
        ObjectAnimator r135 = ObjectAnimator.ofFloat(r15.O0oOoOoO0O0O0O0o0O, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-7056), new byte[]{-104, -120, -52, 24, 102, 74, 51, 117, -103, -17}), new float[]{r15.O0oOoOoO0O0O0O0o0O.getAlpha(), 1.0f});
        r126.setDuration(200);
        r135.setDuration(200);
        r126.setInterpolator(new DecelerateInterpolator());
        r135.setInterpolator(new DecelerateInterpolator());
        r126.addListener(new oO0O0O0O0oOoO0O0Oo(r15, 2));
        r126.start();
        r135.start();
    L46:
        r15.o0O0oO0O0oO0O0o0Oo = false;
        goto L33
    L47:
        float r127 = r13.getRawY();
        r15.o0OoO0o0Oo0o0o0OoO = r127;
        r15.o0o0o0OoOo0o0oO0oO = r127;
        r15.o0O0oO0O0oO0O0o0Oo = false;
        goto L33
    }
}
