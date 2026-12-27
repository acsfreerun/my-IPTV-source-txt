package com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO;

import android.animation.ObjectAnimator;
import android.view.animation.DecelerateInterpolator;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class O0O0o0OoOo0oO0oO0o implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ o0O0oO0O0oO0O0o0Oo oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ O0O0o0OoOo0oO0oO0o(o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0o0oo0o0oo0o0o0oo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.o0OoO0oO0oOoO0O0oO;
        o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                o0o0oo0o0oo0o0o0oo.O0o0oOoOo0oOoO0o0O();
                break;
            case 1:
                o0o0oo0o0oo0o0o0oo.oOoO0O0O0o0oOoOoO0.o0o0o0oOoO0oOo0OoO();
                break;
            case 2:
                o0o0oo0o0oo0o0o0oo.o0o0oO0o0O0O0OoOo0.O0OoO0OoOoOo0oO0oO(0, false);
                if (o0o0oo0o0oo0o0o0oo.o0OoO0oO0oOoO0O0oO) {
                    o0o0oo0o0oo0o0o0oo.oOoO0O0O0o0oOoOoO0.oOo0Oo0oO0Oo0O0Oo0.requestFocus();
                    break;
                }
                break;
            default:
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6973, new byte[]{-43, -60, -22, -86, -11, 13, -6, -40, 125, 40, 62, -63, 31, 55, -113, -33, -57, -68, 99, -123, 49, -101, -104, -93}), o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O.getHeight(), 0.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16567), new byte[]{-47, -123, -47, -119, -47, -106, -47, -113, -47, -127}), 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat2.setDuration(300L);
                objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
                objectAnimatorOfFloat.addListener(new oO0O0O0O0oOoO0O0Oo(o0o0oo0o0oo0o0o0oo, 3));
                objectAnimatorOfFloat.start();
                objectAnimatorOfFloat2.start();
                break;
        }
    }
}
