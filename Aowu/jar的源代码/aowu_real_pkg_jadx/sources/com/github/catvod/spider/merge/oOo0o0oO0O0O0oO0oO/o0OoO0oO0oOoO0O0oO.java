package com.github.catvod.spider.merge.oOo0o0oO0O0O0oO0oO;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.OoOo0Oo0Oo0o0o0Oo0;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class o0OoO0oO0oOoO0O0oO {
    public ViewTreeObserver.OnGlobalLayoutListener O0OoO0OoOoOo0oO0oO;
    public View O0o0oOoOo0oOoO0o0O;
    public final Activity o0OoO0oO0oOoO0O0oO;
    public boolean oOo0Oo0oO0Oo0O0Oo0 = false;

    public o0OoO0oO0oOoO0O0oO(Activity activity) {
        this.o0OoO0oO0oOoO0O0oO = activity;
    }

    public static String O0OoO0OoOoOo0oO0oO() {
        OoOo0Oo0Oo0o0o0Oo0.o0o0o0oOoO0oOo0OoO().getClass();
        return OoOo0Oo0Oo0o0o0Oo0.O0O0o0OoOo0oO0oO0o;
    }

    public abstract String O0o0oOoOo0oOoO0o0O();

    public final boolean O0oOoOoO0O0O0O0o0O() {
        Activity activity = this.o0OoO0oO0oOoO0O0oO;
        return activity == null || activity.isFinishing() || activity.isDestroyed();
    }

    public abstract void o0OoO0oO0oOoO0O0oO();

    public final void o0o0o0oOoO0oOo0OoO() {
        if (this.oOo0Oo0oO0Oo0O0Oo0) {
            try {
                oOo0Oo0oO0Oo0O0Oo0();
                this.oOo0Oo0oO0Oo0O0Oo0 = false;
            } catch (Exception unused) {
            }
        }
    }

    public void oOo0Oo0oO0Oo0O0Oo0() {
        View view;
        if (this.O0OoO0OoOoOo0oO0oO != null && (view = this.O0o0oOoOo0oOoO0o0O) != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.O0OoO0OoOoOo0oO0oO);
            this.O0OoO0OoOoOo0oO0oO = null;
        }
        this.O0o0oOoOo0oOoO0o0O = null;
    }
}
