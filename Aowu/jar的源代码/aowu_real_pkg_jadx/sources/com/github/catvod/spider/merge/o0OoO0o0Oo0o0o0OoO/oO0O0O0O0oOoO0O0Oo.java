package com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final class oO0O0O0O0oOoO0O0Oo extends AnimatorListenerAdapter {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ o0O0oO0O0oO0O0o0Oo oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ oO0O0O0O0oOoO0O0Oo(o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0o0oo0o0oo0o0o0oo;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i = this.o0OoO0oO0oOoO0O0oO;
        o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                o0o0oo0o0oo0o0o0oo.O0oOo0OoOo0o0o0o0o = false;
                o0o0oo0o0oo0o0o0oo.O0OoO0OoOoOo0oO0oO();
                break;
            case 5:
                o0o0oo0o0oo0o0o0oo.O0oOo0OoOo0o0o0o0o = false;
                o0o0oo0o0oo0o0o0oo.O0OoO0OoOoOo0oO0oO();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.o0OoO0oO0oOoO0O0oO;
        o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                o0o0oo0o0oo0o0o0oo.O0oOo0OoOo0o0o0o0o = false;
                o0o0oo0o0oo0o0o0oo.O0OoO0OoOoOo0oO0oO();
                break;
            case 1:
                o0o0oo0o0oo0o0o0oo.O0oOo0OoOo0o0o0o0o = false;
                o0o0oo0o0oo0o0o0oo.O0OoO0OoOoOo0oO0oO();
                break;
            case 2:
                o0o0oo0o0oo0o0o0oo.O0oOo0OoOo0o0o0o0o = false;
                break;
            case 3:
                o0o0oo0o0oo0o0o0oo.O0oOo0OoOo0o0o0o0o = false;
                break;
            case 4:
                o0o0oo0o0oo0o0o0oo.O0oOo0OoOo0o0o0o0o = false;
                break;
            default:
                o0o0oo0o0oo0o0o0oo.O0oOo0OoOo0o0o0o0o = false;
                o0o0oo0o0oo0o0o0oo.O0OoO0OoOoOo0oO0oO();
                break;
        }
    }
}
