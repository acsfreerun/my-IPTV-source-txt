package com.github.catvod.spider.merge.o0OoOoOo0o0OoOo0o0;

import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import java.io.IOException;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public final /* synthetic */ class O0OoO0OoOoOo0oO0oO implements Runnable {
    public final /* synthetic */ int o0OoO0oO0oOoO0O0oO;
    public final /* synthetic */ O0O0o0OoOo0oO0oO0o oOo0Oo0oO0Oo0O0Oo0;

    public /* synthetic */ O0OoO0OoOoOo0oO0oO(O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o, int i) {
        this.o0OoO0oO0oOoO0O0oO = i;
        this.oOo0Oo0oO0Oo0O0Oo0 = o0O0o0OoOo0oO0oO0o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.o0OoO0oO0oOoO0O0oO) {
            case 0:
                O0O0o0OoOo0oO0oO0o o0O0o0OoOo0oO0oO0o = this.oOo0Oo0oO0Oo0O0Oo0;
                o0O0o0OoOo0oO0oO0o.getClass();
                IOException iOException = new IOException(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15575, new byte[]{-111, 42, -111, 25, -111, 29, -111, 48, -111, 28, -111, 12, -111, 91, -52, -120, 0, -65, -12, 74, 110, 123, 26, -127, -3, 51, -52, -126, -62, -91, -4, -6}));
                if (o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O != null) {
                    if (o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O.o0o0o0OoOo0o0oO0oO != null) {
                        o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO.removeCallbacks(o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O.o0o0o0OoOo0o0oO0oO);
                    }
                    o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO(null, iOException);
                    o0O0o0OoOo0oO0oO0o.O0o0oOoOo0oOoO0o0O = null;
                }
                while (!o0O0o0OoOo0oO0oO0o.oOo0Oo0oO0Oo0O0Oo0.isEmpty()) {
                    ((o0OoO0oO0oOoO0O0oO) o0O0o0OoOo0oO0oO0o.oOo0Oo0oO0Oo0O0Oo0.removeFirst()).o0OoO0oO0oOoO0O0oO(null, iOException);
                }
                if (o0O0o0OoOo0oO0oO0o.O0oOoOoO0O0O0O0o0O != null) {
                    try {
                        o0O0o0OoOo0oO0oO0o.O0oOoOoO0O0O0O0o0O.stopLoading();
                    } catch (LinkageError | RuntimeException e) {
                        Log.w(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19752), new byte[]{-28, 118, -28, 68, -28, 67, -28, 111, -28, 68, -28, 85}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23859, new byte[]{104, 6, 83, 57, 56, 120, 56, 14, 56, 59, 56, 61, 56, 10, 56, 52, 56, 55, 56, 36, 56, 112, 106, -15, -73, 43, 97, 102, -75, 113}), e);
                    }
                    try {
                        o0O0o0OoOo0oO0oO0o.O0oOoOoO0O0O0O0o0O.clearCache(true);
                    } catch (LinkageError | RuntimeException e2) {
                        Log.w(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20439), new byte[]{30, -51, 30, -2, 30, -6, 30, -41, 30, -5, 30, -21}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 6683, new byte[]{65, -7, 91, -5, 47, -34, 47, -88, 47, -99, 47, -101, 47, -84, 47, -110, 47, -111, 47, -126, 47, -42, 80, -28, 116, -88, 118, -64, -94, -41}), e2);
                    }
                }
                try {
                    CookieManager.getInstance().removeAllCookies(null);
                } catch (LinkageError | RuntimeException e3) {
                    Log.w(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9114, new byte[]{14, 22, 14, 36, 14, 35, 14, 15, 14, 36, 14, 53}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 22570, new byte[]{13, 125, 69, -70, -104, -2, 76, 56, 38, 82, -109, 121, 73, -37, -92, -81, -46, 6, 105, 70, 52, -72, -102, 15, 77, 73, 38, -4, -109, 34, 73, -51, 36, -73, 18, 73, -48, 5, -55, -65}), e3);
                }
                try {
                    WebStorage.getInstance().deleteAllData();
                } catch (LinkageError | RuntimeException e4) {
                    Log.w(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18419), new byte[]{-53, -36, 101, -96, 50, -128, -103, 63, 76, -35, 38, 40}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19097), new byte[]{-23, -37, -13, -39, -121, -4, -121, -118, -121, -65, -121, -71, -121, -114, -121, -80, -121, -77, -121, -96, -121, -12, -3, 12, -9, 107, -36, -117, -41, 120, -34, -32, 10, -21}), e4);
                }
                o0O0o0OoOo0oO0oO0o.o0OoO0oO0oOoO0O0oO();
                break;
            default:
                this.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O();
                break;
        }
    }
}
