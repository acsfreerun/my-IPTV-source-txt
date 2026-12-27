package com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O;

import android.app.Application;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.AwInit;
import com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public abstract class oOo0OoO0O0O0Oo0oO0 {
    public static final Random o0OoO0oO0oOoO0O0oO = null;
    public static boolean oOo0Oo0oO0Oo0O0Oo0;

    static {
        o0OoO0oO0oOoO0O0oO = new Random();
        boolean r0 = false;
        o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo();     // Catch: Throwable -> L19
        Application r1 = AwInit.context();     // Catch: Throwable -> L19
        if (r1 == null) goto L21;
        o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();     // Catch: Throwable -> L19
        Resources r12 = r1.getResources();     // Catch: Throwable -> L19
        o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O();     // Catch: Throwable -> L19
        Configuration r13 = r12.getConfiguration();     // Catch: Throwable -> L19
        if ((r13.uiMode & 15) != 4) goto L10;
    L8:
        r0 = true;
        goto L21
    L10:
        if (r13.smallestScreenWidthDp >= 600) goto L8;
        int r2 = r13.screenLayout & 15;     // Catch: Throwable -> L19
        if (r2 == 3) goto L8;
        if (r2 == 4) goto L8;
        if (r13.orientation != 1) goto L8;
    L21:
        oOo0Oo0oO0Oo0O0Oo0 = r0;
        return;
    L19:
        th = move-exception;
        SpiderDebug.log(th);
        goto L21
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object[] o0OoO0oO0oOoO0O0oO(Map r9) {
        o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo();
        int r0 = o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24439;
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();
        String r02 = (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r9, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r0, new byte[]{-67, -68, -34, -121, 111, 16, 55, -33}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-6939), new byte[]{-56, -127}));
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o();
        String r92 = (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r9, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19038, new byte[]{-11, 109, -11, 97, -11, 107, -11, 127}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32055), new byte[0]));
    L6:
        th = move-exception;
        SpiderDebug.log(th);
        String r93 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24595, new byte[0]);
    L31:
        HashMap r03 = new HashMap();
        r03.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12005), new byte[]{1, 105, 1, 74, 1, 70, 1, 68, 1, 81, 1, 76, 1, 74, 1, 75}), r93);
        return new Object[]{302, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23750, new byte[0]), new ByteArrayInputStream(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17961, new byte[]{23, 69, 23, 71, 23, 70}).getBytes()), r03};
    L4:
        if (r92.isEmpty() == true) goto L9;
        int r4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15992;     // Catch: Throwable -> L6
        o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O();     // Catch: Throwable -> L6
        String r42 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{-41, -20, -41, -18});     // Catch: Throwable -> L6
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o();     // Catch: Throwable -> L6
        oOo0Oo0oO0Oo0O0Oo0 = r92.equalsIgnoreCase(r42);     // Catch: Throwable -> L6
    L9:
        if (oOo0Oo0oO0Oo0O0Oo0 == false) goto L11;
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o();     // Catch: Throwable -> L6
        int r94 = o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14567);     // Catch: Throwable -> L6
        o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo();     // Catch: Throwable -> L6
        String r95 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r94, new byte[]{9, 32, 9, 32, 9, 53, 9, 44, 9, 52, 9, 46, 9, 50});     // Catch: Throwable -> L6
    L12:
        Random r43 = o0OoO0oO0oOoO0O0oO;     // Catch: Throwable -> L6
        int r6 = r43.nextInt(50) + 1;     // Catch: Throwable -> L6
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();     // Catch: Throwable -> L6
        String r7 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26929, new byte[]{-32, -11});     // Catch: Throwable -> L6
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();     // Catch: Throwable -> L6
        if (r02.equals(r7) == true) goto L15;
    L19:
        com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.OoO0oO0O0oO0O0oO0o r96 = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13537, new byte[]{-17, 124, -17, 96, -17, 96, -17, 100, -17, 103, -17, 46, -17, 59, -17, 59, -17, 100, -17, 124, -17, 123, -17, 96, -17, 123, -17, 58, -17, 118, -17, 110, -17, 113, -17, 113, -17, 58, -17, 119, -17, 122, -17, 59}) + r95 + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21355, new byte[]{39, -4, -109, -103, -55, -107, 100, -99, 50, 24, 25, 17}) + r6, null, oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 8117, new byte[]{95, -104, -81, -116, 87, -120, -85, -114, -43, -116, 106, -59, 53, 80, 26, -112, 13, 47, -122, -57, 67, 56, 33, -33, -112, -70, 72, 68, 36, 87, -110, 96, -55, 104, -28, -29, -14, 109, -7, 66, 124, -2})))).o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24126), new byte[]{-61, 121, -61, 116, -61, 107, -61, 62, -61, 109, -61, 114, -61, 110, -61, 105, -61, 110, -61, 61, -61, 35, -61, 61, -61, 121, -61, 116, -61, 107}));     // Catch: Throwable -> L6
        if (r96.isEmpty() == false) goto L22;
        r93 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9169, new byte[0]);     // Catch: Throwable -> L6
        goto L31
    L22:
        oOoO0O0O0o0oOoOoO0 r97 = ((oOoO0O0O0o0oOoOoO0) r96.get(r43.nextInt(r96.size()))).oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25152, new byte[]{20, 22}));     // Catch: Throwable -> L6
        if (r97 != null) goto L25;
        r93 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 30823, new byte[0]);     // Catch: Throwable -> L6
        goto L31
    L25:
        oOoO0O0O0o0oOoOoO0 r98 = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r97.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31388), new byte[]{-79, -43, -79, -50, -79, -38, -79, -40})), null, oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19247), new byte[]{-16, 76, -16, 80, -16, 80, -16, 84, -16, 87, -16, 30, -16, 11, -16, 11, -16, 84, -16, 76, -16, 75, -16, 80, -16, 75, -16, 10, -16, 70, -16, 94, -16, 65, -16, 65, -16, 10, -16, 71, -16, 74})))).oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1177, new byte[]{-2, 25, 127, 87, -65, -23, -33, -31, -17, -122, -9, -127, 123, -115, -67, -107, -34, -99, -17, 19, 119, -38, 59, -14, -99, -116, 78, -104, -89, 21, -45, -55, 105, -69, 52, -127, 26, 3, -115, 21, -58, -2, -29, 34, 113, -62, -72, -78, -36, 27, -18, 82, 119, 115, -69, -11, -35, -26, -18, -118, 119, 28, 59, -33}));     // Catch: Throwable -> L6
        if (r98 != null) goto L28;
        r93 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21211), new byte[0]);     // Catch: Throwable -> L6
        goto L31
    L28:
        r93 = r98.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16865, new byte[]{36, -9, -110, 48, 73, 66}));     // Catch: Throwable -> L6
        goto L31
    L15:
        if (oOo0Oo0oO0Oo0O0Oo0 == false) goto L17;
        o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O();     // Catch: Throwable -> L6
        r95 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1099, new byte[]{-117, -85, -117, -80, -117, -81, -117, -74, -117, -68, -117, -16, -117, -67, -117, -91, -117, -75, -117, -89});     // Catch: Throwable -> L6
    L18:
        r6 = r43.nextInt(5) + 1;     // Catch: Throwable -> L6
        goto L19
    L17:
        r95 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31974), new byte[]{75, -69, 75, -95, 75, -67, 75, -91, 75, -88, 75, -27, 75, -70, 75, -94, 75, -22, 75, -84, 75, -84, 75, -86, 75, -92, 75, -70, 75, -76, 75, -95, 75, -79});     // Catch: Throwable -> L6
        goto L18
    L11:
        o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();     // Catch: Throwable -> L6
        r95 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16741, new byte[]{-110, 11, -110, 19, -110, 20, -110, 21, -110, 30});     // Catch: Throwable -> L6
        goto L12
    }
}
