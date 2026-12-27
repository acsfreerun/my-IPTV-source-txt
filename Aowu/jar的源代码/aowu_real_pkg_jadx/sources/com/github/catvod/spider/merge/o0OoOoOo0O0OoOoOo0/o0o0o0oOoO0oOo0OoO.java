package com.github.catvod.spider.merge.o0OoOoOo0O0OoOoOo0;

import android.widget.CheckBox;
import android.widget.EditText;
import com.google.gson.Gson;
import java.io.IOException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class o0o0o0oOoO0oOo0OoO implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ Object oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ o0o0o0oOoO0oOo0OoO(int i, Object obj) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        int i = this.o0OoO0oO0oOoO0O0oO;
        Object obj = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoOo0O0o0OoOoOoO(oO0o0O0O0o0o0oOo0o.O0OoO0OoOoOo0oO0oO(), new Gson().toJson((oO0o0O0O0o0o0oOo0o) obj));
                break;
            case 1:
                com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0oOoOo0Oo0Oo0O0(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3434, new byte[]{-64, -98, -64, -119, -64, -97, -64, -104, -64, -125, -64, -98, -64, -119, -64, -77, -64, -124, -64, -123, -64, -97, -64, -104, -64, -125, -64, -98, -64, -107, -64, -77, -64, -119, -64, -126, -64, -115, -64, -114, -64, -128, -64, -119, -64, -120}), Boolean.valueOf(((CheckBox[]) obj)[0].isChecked()));
                break;
            default:
                ((EditText) obj).requestFocus();
                break;
        }
    }
}
