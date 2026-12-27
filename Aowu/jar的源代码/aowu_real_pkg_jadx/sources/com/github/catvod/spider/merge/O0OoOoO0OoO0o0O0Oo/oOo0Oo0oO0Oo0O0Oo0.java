package com.github.catvod.spider.merge.O0OoOoO0OoO0o0O0Oo;

import android.graphics.Bitmap;
import com.github.catvod.spider.AwInit;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class oOo0Oo0oO0Oo0O0Oo0 implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ O0O0o0OoOo0oO0oO0o oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ oOo0Oo0oO0Oo0O0Oo0(O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0O0o0OoOo0oO0oO0o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.o0OoO0oO0oOoO0O0oO;
        O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = this.oOo0Oo0oO0Oo0O0Oo0;
        switch (i) {
            case 0:
                try {
                    com.github.catvod.spider.merge.oOo0oO0oOo0Oo0o0oO.o0o0o0oOoO0oOo0OoO o0o0o0oooo0ooo0oooO0O0oO0O0oO0O0o0Oo = o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo();
                    o0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o = o0o0o0oooo0ooo0oooO0O0oO0O0oO0O0o0Oo;
                    Bitmap bitmapO0O0oO0O0oO0O0o0Oo = o0o0o0oooo0ooo0oooO0O0oO0O0oO0O0o0Oo.o0o0o0oOoO0oOo0OoO;
                    if (bitmapO0O0oO0O0oO0O0o0Oo == null) {
                        boolean z = o0o0o0oooo0ooo0oooO0O0oO0O0oO0O0o0Oo.O0o0oOoOo0oOoO0o0O;
                        String str = o0o0o0oooo0ooo0oooO0O0oO0O0oO0O0o0Oo.oOo0Oo0oO0Oo0O0Oo0;
                        bitmapO0O0oO0O0oO0O0o0Oo = z ? com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0O0oO0O0oO0O0o0Oo(str) : com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0OoOo0o0oO0oO(560, str);
                    }
                    if (bitmapO0O0oO0O0oO0O0o0Oo == null) {
                        throw new IllegalStateException(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25458, new byte[]{-54, -21, -6, -110, -4, 100, -42, -60, 11, 30, -35, 83, 9, 68}));
                    }
                    AwInit.run(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.o0OoO0oO0oOoO0O0oO(o0O0o0OoOo0oO0oO0o, bitmapO0O0oO0O0oO0O0o0Oo, o0o0o0oooo0ooo0oooO0O0oO0O0oO0O0o0Oo, 1));
                    return;
                } catch (Throwable th) {
                    AwInit.run(new o0OoO0oO0oOoO0O0oO(o0O0o0OoOo0oO0oO0o, O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31553, new byte[]{-76, -24, -124, -111, -126, 103, 121, -48, -87, -74, -93, 80, 119, 71}), th), 2));
                    return;
                }
            default:
                o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O();
                return;
        }
    }
}
