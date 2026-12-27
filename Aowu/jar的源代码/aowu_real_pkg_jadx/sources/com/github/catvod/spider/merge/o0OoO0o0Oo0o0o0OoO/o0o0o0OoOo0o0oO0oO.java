package com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO;

import android.animation.ObjectAnimator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class o0o0o0OoOo0o0oO0oO implements OnBackAnimationCallback {
    public final /* synthetic */ o0O0oO0O0oO0O0o0Oo o0OoO0oO0oOoO0O0oO;

    public o0o0o0OoOo0o0oO0oO(o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo) {
        this.o0OoO0oO0oOoO0O0oO = o0o0oo0o0oo0o0o0oo;
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackCancelled() {
        o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo = this.o0OoO0oO0oOoO0O0oO;
        o0o0oo0o0oo0o0o0oo.O0oOo0OoOo0o0o0o0o = true;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31650, new byte[]{38, -70, 38, -86, 38, -88, 38, -91, 38, -84, 38, -111}), o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O.getScaleX(), 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29959, new byte[]{-40, -80, -20, 2, 118, 81, -69, 116, -35, -23, 110, -97}), o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O.getScaleY(), 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat2.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new oO0O0O0O0oOoO0O0Oo(o0o0oo0o0oo0o0o0oo, 4));
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat2.start();
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo = this.o0OoO0oO0oOoO0O0oO;
        o0o0oo0o0oo0o0o0oo.O0oOo0OoOo0o0o0o0o = true;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-32437), new byte[]{-111, 101, -56, -6, -28, 37, -14, 76, -7, 98, -4, -28, -2, 37, -1, 86, -1, -8, -1, -89, -1, -118, 127, -85}), 0.0f, o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O.getHeight());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18100), new byte[]{10, 89, 5, 118, 2, -21, -127, 41, 64, -57, -96, 9}), o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O.getScaleX(), o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O.getScaleX());
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6155), new byte[]{-21, -43, -21, -59, -21, -57, -21, -54, -21, -61, -21, -1}), o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O.getScaleY(), o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O.getScaleY());
        com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0OoO0oO0oOoO0O0oO[] o0ooo0oo0oooo0o0ooArr = com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO;
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat2.setDuration(300L);
        objectAnimatorOfFloat3.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat.addListener(new oO0O0O0O0oOoO0O0Oo(o0o0oo0o0oo0o0o0oo, 5));
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat2.start();
        objectAnimatorOfFloat3.start();
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackProgressed(BackEvent backEvent) {
        if (this.o0OoO0oO0oOoO0O0oO.O0oOo0OoOo0o0o0o0o) {
            float progress = 1.0f - (backEvent.getProgress() * 0.1f);
            this.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O.setScaleX(progress);
            this.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O.setScaleY(progress);
        }
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackStarted(BackEvent backEvent) {
        o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo = this.o0OoO0oO0oOoO0O0oO;
        o0o0oo0o0oo0o0o0oo.O0oOo0OoOo0o0o0o0o = true;
        o0o0oo0o0oo0o0o0oo.O0oOoOoO0O0O0O0o0O.setPivotX(r3.getWidth() / 2.0f);
        this.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O.setPivotY(r3.getHeight());
    }
}
