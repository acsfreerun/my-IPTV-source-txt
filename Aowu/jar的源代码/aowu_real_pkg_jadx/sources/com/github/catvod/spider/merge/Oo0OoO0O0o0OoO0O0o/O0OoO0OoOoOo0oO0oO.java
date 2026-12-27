package com.github.catvod.spider.merge.Oo0OoO0O0o0OoO0O0o;

import android.text.TextUtils;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class O0OoO0OoOoOo0oO0oO implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ O0o0oOoOo0oOoO0o0O oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ O0OoO0OoOoOo0oO0oO(O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0o0oOoOo0oOoO0o0O;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        int i = this.o0OoO0oO0oOoO0O0oO;
        O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(), o0o0oOoOo0oOoO0o0O.toString());
                break;
            default:
                File fileOOo0Oo0oO0Oo0O0Oo0 = O0o0oOoOo0oOoO0o0O.oOo0Oo0oO0Oo0O0Oo0();
                String strOO0o0O0O0o0o0oOo0o = o0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO;
                if (strOO0o0O0O0o0o0oOo0o == null) {
                    strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24810), new byte[0]);
                }
                if (!TextUtils.isEmpty(strOO0o0O0O0o0o0oOo0o)) {
                    com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oOo0OoO0O0oO0o0oOo(fileOOo0Oo0oO0Oo0O0Oo0, strOO0o0O0O0o0o0oOo0o.getBytes());
                    break;
                } else if (fileOOo0Oo0oO0Oo0O0Oo0.exists()) {
                    com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(fileOOo0Oo0oO0Oo0O0Oo0);
                    break;
                }
                break;
        }
    }
}
