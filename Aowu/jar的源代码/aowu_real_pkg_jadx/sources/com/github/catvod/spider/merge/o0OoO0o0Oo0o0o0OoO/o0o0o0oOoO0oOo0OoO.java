package com.github.catvod.spider.merge.o0OoO0o0Oo0o0o0OoO;

import android.os.Handler;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.OoOo0Oo0Oo0o0o0Oo0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class o0o0o0oOoO0oOo0OoO implements Runnable {
    public final /* synthetic */ int O0OoO0OoOoOo0oO0oO;
    public final /* synthetic */ Object O0o0oOoOo0oOoO0o0O;
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ o0O0oO0O0oO0O0o0Oo oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ o0o0o0oOoO0oOo0OoO(o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo, com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o, int i) {
        this.o0OoO0oO0oOoO0O0oO = 0;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0o0oo0o0oo0o0o0oo;
        this.O0o0oOoOo0oOoO0o0O = oo0o0o0o0o0o0ooo0o;
        this.O0OoO0OoOoOo0oO0oO = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strOO0o0O0O0o0o0oOo0o;
        int i = this.o0OoO0oO0oOoO0O0oO;
        int i2 = 1;
        Object obj = this.O0o0oOoOo0oOoO0o0O;
        int i3 = this.O0OoO0OoOoOo0oO0oO;
        o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0o = (com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.oO0o0O0O0o0o0oOo0o) obj;
                Handler handler = o0o0oo0o0oo0o0o0oo.OoO0oOoO0O0Oo0oO0o;
                try {
                    String str = oo0o0o0o0o0o0ooo0o.o0OoO0oO0oOoO0O0oO;
                    try {
                        OoOo0Oo0Oo0o0o0Oo0.oO0O0O0O0oOoO0O0Oo = str;
                        strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.oOoO0O0O0o0oOoOoO0.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28954), new byte[]{-66, 76, -66, 72, -66, 68, -66, 70, -66, 89}), Collections.singletonMap(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21058), new byte[]{45, 64, 45, 94, 45, 80}), str)), null, null);
                    } catch (Exception unused) {
                        strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9403, new byte[0]);
                    }
                    handler.post(new o0o0o0oOoO0oOo0OoO(o0o0oo0o0oo0o0o0oo, i3, com.github.catvod.spider.merge.o0O0oO0O0oO0O0o0Oo.o0OoO0oO0oOoO0O0oO.o0OoO0oO0oOoO0O0oO(strOO0o0O0O0o0o0oOo0o), i2));
                    break;
                } catch (Exception e) {
                    handler.post(new o0o0o0oOoO0oOo0OoO(o0o0oo0o0oo0o0o0oo, i3, e, 2));
                    return;
                }
            case 1:
                o0o0oo0o0oo0o0o0oo.oOoO0O0O0o0oOoOoO0.O0O0o0OoOo0oO0oO0o(i3, (ArrayList) obj, Boolean.TRUE);
                ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) o0o0oo0o0oo0o0o0oo.oO0OoOoO0o0Oo0Oo0o.o0OoO0oO0oOoO0O0oO).o0Oo0oO0o0oO0OoO0o(new com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0OoO0OoOoOo0oO0oO(i3, false));
                o0o0oo0o0oo0o0o0oo.OoO0oOoO0O0Oo0oO0o.postDelayed(new O0O0o0OoOo0oO0oO0o(o0o0oo0o0oo0o0o0oo, 1), 100L);
                break;
            default:
                com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = o0o0oo0o0oo0o0o0oo.oO0OoOoO0o0Oo0Oo0o;
                ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO).o0Oo0oO0o0oO0OoO0o(new com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.O0OoO0OoOoOo0oO0oO(i3, false));
                ((com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o) o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO).OoOo0Oo0Oo0o0o0Oo0(new com.github.catvod.spider.merge.o0o0o0OoOo0o0oO0oO.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1355, new byte[]{-81, 34, 69, -100, 0, -61, -69, 84, 7, -71, 82, 10, 65, -125, 1, 124, 70, 22, -93, 54}) + ((Exception) obj).getMessage()));
                break;
        }
    }

    public /* synthetic */ o0o0o0oOoO0oOo0OoO(o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo, int i, Serializable serializable, int i2) {
        this.o0OoO0oO0oOoO0O0oO = i2;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0o0oo0o0oo0o0o0oo;
        this.O0OoO0OoOoOo0oO0oO = i;
        this.O0o0oOoOo0oOoO0o0O = serializable;
    }
}
