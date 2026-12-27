package com.github.catvod.spider.merge.OoO0O0Oo0o0OoOoO0O;

import android.app.AlertDialog;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class oO0o0O0O0o0o0oOo0o implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ o0OoO0o0Oo0o0o0OoO oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ oO0o0O0O0o0o0oOo0o(o0OoO0o0Oo0o0o0OoO o0ooo0o0oo0o0o0ooo, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0ooo0o0oo0o0o0ooo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.o0OoO0oO0oOoO0O0oO;
        o0OoO0o0Oo0o0o0OoO o0ooo0o0oo0o0o0ooo = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo = o0ooo0o0oo0o0o0ooo.o0o0o0oOoO0oOo0OoO;
                if (o0o0oo0o0oo0o0o0oo != null) {
                    AlertDialog alertDialog = (AlertDialog) o0o0oo0o0oo0o0o0oo.O0OoO0OoOoOo0oO0oO;
                    o0o0oo0o0oo0o0o0oo.O0OoO0OoOoOo0oO0oO = null;
                    o0o0oo0o0oo0o0o0oo.o0OoO0oO0oOoO0O0oO = false;
                    if (alertDialog != null && alertDialog.isShowing()) {
                        alertDialog.dismiss();
                        break;
                    }
                }
                break;
            default:
                AlertDialog alertDialog2 = o0ooo0o0oo0o0o0ooo.O0oOoOoO0O0O0O0o0O;
                if (alertDialog2 != null && alertDialog2.isShowing()) {
                    o0ooo0o0oo0o0o0ooo.O0oOoOoO0O0O0O0o0O.dismiss();
                    break;
                }
                break;
        }
    }
}
