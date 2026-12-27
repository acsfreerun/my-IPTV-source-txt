package com.github.catvod.spider.merge.OoO0O0OoOo0oOoO0Oo;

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
                File fileOOo0Oo0oO0Oo0O0Oo0 = O0oOoOoO0O0O0O0o0O.oOo0Oo0oO0Oo0O0Oo0();
                String strO0oOoOoO0O0O0O0o0O = o0oOoOoO0O0O0O0o0O.O0oOoOoO0O0O0O0o0O();
                if (!TextUtils.isEmpty(strO0oOoOoO0O0O0O0o0O)) {
                    com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(fileOOo0Oo0oO0Oo0O0Oo0, strO0oOoOoO0O0O0O0o0O);
                    break;
                } else if (fileOOo0Oo0oO0Oo0O0Oo0.exists()) {
                    com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(fileOOo0Oo0oO0Oo0O0Oo0);
                    break;
                }
                break;
            default:
                com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO(), o0oOoOoO0O0O0O0o0O.toString());
                break;
        }
    }
}
