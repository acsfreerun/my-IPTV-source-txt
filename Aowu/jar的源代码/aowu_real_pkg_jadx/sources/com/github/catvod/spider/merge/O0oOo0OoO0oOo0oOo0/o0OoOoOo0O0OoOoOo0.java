package com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0;

import android.app.AlertDialog;
import com.github.catvod.spider.AwInit;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class o0OoOoOo0O0OoOoOo0 implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO = 0;
    public final /* synthetic */ O0oOo0OoOo0o0o0o0o oOo0Oo0oO0Oo0O0Oo0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                AwInit.run(new o0OoOoOo0O0OoOoOo0(this.oOo0Oo0oO0Oo0O0Oo0, oOoO0O0O0o0oOoOoO0.OoO0oOoO0O0Oo0oO0o(Integer.parseInt(oOoO0O0O0o0oOoOoO0.oOoO0O0O0o0oOoOoO0())), oOoO0O0O0o0oOoOoO0.O0OoO0OoOoOo0oO0oO));
                break;
            default:
                O0oOo0OoOo0o0o0o0o o0oOo0OoOo0o0o0o0o = this.oOo0Oo0oO0Oo0O0Oo0;
                OoO0oOoO0O0Oo0oO0o ooO0oOoO0O0Oo0oO0o = o0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO;
                AlertDialog alertDialog = ooO0oOoO0O0Oo0oO0o.o0o0o0oOoO0oOo0OoO;
                if (alertDialog != null && alertDialog.isShowing()) {
                    ooO0oOoO0O0Oo0oO0o.O0oOoOoO0O0O0O0o0O.postDelayed(o0oOo0OoOo0o0o0o0o, 2000L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ o0OoOoOo0O0OoOoOo0(O0oOo0OoOo0o0o0o0o o0oOo0OoOo0o0o0o0o, boolean z, boolean z2) {
        this.oOo0Oo0oO0Oo0O0Oo0 = o0oOo0OoOo0o0o0o0o;
    }
}
