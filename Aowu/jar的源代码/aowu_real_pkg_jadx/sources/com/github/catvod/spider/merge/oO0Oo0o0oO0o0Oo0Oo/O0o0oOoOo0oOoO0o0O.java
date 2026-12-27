package com.github.catvod.spider.merge.oO0Oo0o0oO0o0Oo0Oo;

import android.text.TextUtils;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class O0o0oOoOo0oOoO0o0O implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ O0oOoOoO0O0O0O0o0O oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ O0o0oOoOo0oOoO0o0O(O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0oOoOoO0O0O0O0o0O;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        int i = this.o0OoO0oO0oOoO0O0oO;
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO(), o0oOoOoO0O0O0O0o0O.toString());
                break;
            case 1:
                File fileO0OoO0OoOoOo0oO0oO = O0oOoOoO0O0O0O0o0O.O0OoO0OoOoOo0oO0oO();
                String strO0o0o0oOoO0oOo0OoO = o0oOoOoO0O0O0O0o0O.o0o0o0oOoO0oOo0OoO();
                if (!TextUtils.isEmpty(strO0o0o0oOoO0oOo0OoO)) {
                    com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(fileO0OoO0OoOoOo0oO0oO, strO0o0o0oOoO0oOo0OoO);
                    break;
                } else if (fileO0OoO0OoOoOo0oO0oO.exists()) {
                    com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(fileO0OoO0OoOoOo0oO0oO);
                    break;
                }
                break;
            default:
                File fileO0OoOoOo0O0OoOoOo0 = O0oOoOoO0O0O0O0o0O.o0OoOoOo0O0OoOoOo0();
                String strOO0o0o0O0O0oOoOo0o = o0oOoOoO0O0O0O0o0O.oOo0Oo0oO0Oo0O0Oo0;
                if (strOO0o0o0O0O0oOoOo0o == null) {
                    strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11359), new byte[0]);
                }
                if (!TextUtils.isEmpty(strOO0o0o0O0O0oOoOo0o)) {
                    com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(fileO0OoOoOo0O0OoOoOo0, strOO0o0o0O0O0oOoOo0o);
                    break;
                } else if (fileO0OoOoOo0O0OoOoOo0.exists()) {
                    com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(fileO0OoOoOo0O0OoOoOo0);
                    break;
                }
                break;
        }
    }
}
