package com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O;

import android.app.AlertDialog;
import android.app.Application;
import android.webkit.WebResourceResponse;
import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoO0oOo0oOo0.oOoO0O0O0o0oOoOoO0;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.oO0Oo0O0Oo0O0o0OoO.o0O0oO0O0oO0O0o0Oo;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0;
import com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.o0OoOoOo0O0OoOoOo0;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.net.SocketTimeoutException;
import java.util.List;
import okhttp3.HttpUrl;

/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract /* synthetic */ class o0OoO0oO0oOoO0O0oO {
    public static AlertDialog o0OoO0oO0oOoO0O0oO;
    public static boolean oOo0Oo0oO0Oo0O0Oo0;

    public static /* synthetic */ void O0O0o0OoOo0oO0oO0o(oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo, String str) {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() != 0) {
            return;
        }
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(str);
    }

    public static WebResourceResponse O0OoO0OoOoOo0oO0oO() {
        return new WebResourceResponse(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5934, new byte[]{72, -89, 72, -73, 72, -87, 72, -92, 72, -8, 72, -90, 72, -71, 72, -75, 72, -78, 72, -76}), oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-20737), new byte[]{50, -79, 25, 38, -116, -1, -58, 113, 99, 22}), new ByteArrayInputStream(new byte[0]));
    }

    public static /* synthetic */ String O0o0oOoOo0oOoO0o0O(int i) {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0 && com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) {
            return oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(i);
        }
        return null;
    }

    public static /* synthetic */ String O0oOoOoO0O0O0O0o0O(int i, String str) {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() != 0) {
            return null;
        }
        return com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(i, str);
    }

    public static SocketTimeoutException o0O0oO0O0oO0O0o0Oo() {
        return new SocketTimeoutException(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-31847), new byte[]{87, 85, 87, 103, 87, 96, 87, 76, 87, 103, 87, 118, 87, 34, -36, -11, 59, 64, -38, -121, 50, -12, -88, 10, 4, 7, 3, 41, 52, -112, -63, 29, 50, -12, -62, -10, -88, 11}));
    }

    public static String o0OoO0o0Oo0o0o0OoO(String str) {
        HttpUrl httpUrl = str == null ? null : HttpUrl.parse(str);
        if (httpUrl != null && httpUrl.username().isEmpty() && httpUrl.password().isEmpty()) {
            return httpUrl.newBuilder().fragment((String) null).build().toString();
        }
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17453), new byte[]{-5, 111, -5, 93, -5, 90, -5, 118, -5, 93, -5, 76, -5, 24, -88, -46, -104, -99, -88, -17, -75, 53, -81, 19, 118, 30, -88, -49, -96, -2, -125, 57, -115, -68, -5, 24, -5, 112, -5, 108, -5, 108, -5, 104, -5, 23, -5, 112, -5, 108, -5, 108, -5, 104, -5, 107, -5, 24, -5, 109, -5, 106, -5, 116}));
        return null;
    }

    public static void o0OoO0oO0oOoO0O0oO() {
        AwInit.run(new O0OoO0OoOoOo0oO0oO(4));
    }

    public static void o0OoOoOo0O0OoOoOo0(o0O0oO0O0oO0O0o0Oo o0o0oo0o0oo0o0o0oo, o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0) {
        o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo = o0oooooo0o0oooooo0;
        int i = 0;
        while (o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo != null) {
            o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo02 = o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo.o0OoO0oO0oOoO0O0oO;
            int iO0o0o0oOoO0oOo0OoO = o0oooooo0o0oooooo02 != null ? o0oooooo0o0oooooo02.o0o0o0oOoO0oOo0OoO() : 0;
            o0OoOoOo0O0OoOoOo0 o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo2 = o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo.o0O0oO0O0oO0O0o0Oo();
            o0o0oo0o0oo0o0o0oo.oO0OoOoO0o0Oo0Oo0o(o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo, i);
            if (o0oooooo0o0oooooo02 != null && o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo.o0OoO0oO0oOoO0O0oO == null) {
                if (iO0o0o0oOoO0oOo0OoO == o0oooooo0o0oooooo02.o0o0o0oOoO0oOo0OoO()) {
                    o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo = (o0OoOoOo0O0OoOoOo0) o0oooooo0o0oooooo02.oOoO0O0O0o0oOoOoO0().get(o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo.oOo0Oo0oO0Oo0O0Oo0);
                } else if (o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo2 == null) {
                    i--;
                    o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo = o0oooooo0o0oooooo02;
                } else {
                    o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo = o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo2;
                }
            }
            if (o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo.o0o0o0oOoO0oOo0OoO() > 0) {
                o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo = (o0OoOoOo0O0OoOoOo0) o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo.oOoO0O0O0o0oOoOoO0().get(0);
                i++;
            } else {
                while (o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo.o0O0oO0O0oO0O0o0Oo() == null && i > 0) {
                    o0o0oo0o0oo0o0o0oo.O0o0oOoOo0oOoO0o0O(o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo, i);
                    o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo = o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo.o0OoO0oO0oOoO0O0oO;
                    i--;
                }
                o0o0oo0o0oo0o0o0oo.O0o0oOoOo0oOoO0o0O(o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo, i);
                if (o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo == o0oooooo0o0oooooo0) {
                    return;
                } else {
                    o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo = o0oooooo0o0oooooo0O0O0oO0O0oO0O0o0Oo.o0O0oO0O0oO0O0o0Oo();
                }
            }
        }
    }

    public static void o0o0o0OoOo0o0oO0oO(String str, String str2) {
        o0OoO0oO0oOoO0O0oO();
        oOo0Oo0oO0Oo0O0Oo0 = false;
        AwInit.run(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.oOo0Oo0oO0Oo0O0Oo0(str, str2, 11));
    }

    public static /* synthetic */ String o0o0o0oOoO0oOo0OoO(File file) {
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() == 0) {
            return oOoO0O0O0o0oOoOoO0.oO0o0O0O0o0o0oOo0o(file);
        }
        return null;
    }

    public static /* synthetic */ void o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0, String str, List list) {
        if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0 && com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) {
            oooo0o0o0o0oooooo0.o0OoO0oO0oOoO0O0oO(str, list);
        }
    }

    public static byte[] oO0O0O0O0oOoO0O0Oo(O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0O) {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() != 0) {
            return null;
        }
        byte[] bArr = o0o0oOoOo0oOoO0o0O.O0OoO0OoOoOo0oO0oO;
        return bArr == null ? new byte[0] : bArr;
    }

    public static synchronized /* synthetic */ String oO0o0O0O0o0o0oOo0o(int i, byte[] bArr) {
        StringBuilder sb;
        char c = (char) (((i << 9) ^ ((i >>> 7) ^ i)) ^ 51819);
        try {
            sb = new StringBuilder();
            for (int i2 = 0; i2 < bArr.length; i2 += 2) {
                c = (char) ((c >> 1) | (((char) (((((c >> 2) ^ c) ^ (c >> 3)) ^ (c >> 5)) & 1)) << 15));
                sb.append((char) (((char) (((bArr[i2] & 255) << 8) | (bArr[i2 + 1] & 255))) ^ c));
            }
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString();
    }

    public static int oOo0Oo0oO0Oo0O0Oo0(int i) {
        Application applicationContext = AwInit.context();
        if (applicationContext == null) {
            return i;
        }
        return Math.round(i * applicationContext.getResources().getDisplayMetrics().density);
    }

    public static /* synthetic */ void oOoO0O0O0o0oOoOoO0(oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo, String str) {
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() == 0) {
            oo0o0o0o0oooo0o0oo.o0o0o0OoOo0o0oO0oO(str);
        }
    }
}
