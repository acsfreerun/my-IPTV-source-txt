package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import com.github.catvod.crawler.Spider;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class DMxifan extends Spider {
    public static int o0o0o0oOoO0oOo0OoO = 301696080;
    public String O0OoO0OoOoOo0oO0oO;
    public volatile String O0o0oOoOo0oOoO0o0O;
    public long O0oOoOoO0O0O0O0o0O;

    public DMxifan() {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10401;
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[]{105, 75, 105, 86, 105, 85, 105, 80, 105, 84, 105, 28, 105, 10, 105, 11, 105, 74, 105, 90, 105, 64, 105, 6, 105, 87, 105, 71, 105, 75, 105, 77, 105, 93, 105, 83, 105, 82, 105, 87, 105, 25, 105, 85, 105, 90, 105, 89});
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17739;
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0OoOo0oOoO0Oo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r02, new byte[]{-54, 37, -54, 59, -54, 57, -54, 48, -54, 2, -54, 52, -54, 57}));
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17358);
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{36, -8, 36, -10, 36, -1, 36, -24, 36, -14, 36, -11, 36, -5, 36, -77, 36, -89, 36, -96, 36, -95, 36, -94, 36, -91, 36, -90, 36, -89, 36, -93, 36, -92, 36, -22, 36, -18, 36, -2, 36, -20, 36, -95, 36, -24, 36, -26, 36, -84, 36, -76, 36, -75, 36, -80, 36, -76, 36, -76, 36, -73, 36, -78, 36, -116, 36, -117, 36, -125, 36, -115, 36, -112, 36, -115});
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15672);
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{-82, -83, -82, -88, -82, -88, -82, -81, -82, -88, -82, -88, -82, -95, -82, -83, -82, -95, -82, -93, -82, -89, -82, -9, -82, -93, -82, -92, -82, -89, -82, -11, -82, -20, -82, -74, -82, -76, -82, -66, -82, -21, -82, -77, -82, -70, -82, -24, -82, -30, -82, -30, -82, -67, -82, -78, -82, -69, -82, -69, -82, -26, -82, -79, -82, -38, -82, -118, -82, -38, -82, -117, -82, -119, -82, -118, -82, -35, -82, -35, -82, -41, -82, -122, -82, -126, -82, -44, -82, -128, -82, -127, -82, -119, -82, -41, -82, -54, -82, -99, -82, -99, -82, -49, -82, -97, -82, -99, -82, -97, -82, -112, -82, -110, -82, -108, -82, -57, -82, -108, -82, -111, -82, -112, -82, -108, -82, -106});
        int r13 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31228;
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r13, new byte[]{-104, -21, -104, -11, -104, -9, -104, -2, -104, -68, -104, -16, -104, -1, -104, -6, -104, -10, -104, -3, -104, -25, -104, -66, -104, -32, -104, -10, -104, -32, -104, -32, -104, -6, -104, -4, -104, -3, -104, -68, -104, -27, -104, -94});
        int r03 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23909);
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r03, new byte[]{104, 110, 104, 99, 104, 98, 104, 32, 104, 126, 104, 125, 104, 110, 104, 120, 104, 117, 104, 42, 104, 98, 104, 101, 104, 114, 104, 104, 104, 108, 104, 114, 104, 51, 104, 100, 104, 121, 104, 122, 104, 116});
        int r04 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20155);
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r04, new byte[]{7, 16, 3, -93, -127, -5, 64, -44, 32, 66, -112, 11, -56, 44, 100, 59});
        int r14 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11802;
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r14, new byte[]{3, -72, 3, -65, 3, -82, 3, -69});
        int r15 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24196;
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r15, new byte[]{79, -108, 79, -64, 79, -63, 79, -107, 79, -64, 79, -105, 79, -105, 79, -64, 79, -58, 79, -63, 79, -60, 79, -106, 79, -106, 79, -106, 79, -63, 79, -57, 79, -110, 79, -110, 79, -106, 79, -106, 79, -64, 79, -99, 79, -108, 79, -100, 79, -63, 79, -100, 79, -105, 79, -109, 79, -109, 79, -108, 79, -110, 79, -108, 79, -105, 79, -60, 79, -106, 79, -100, 79, -111, 79, -61, 79, -107, 79, -100, 79, -107, 79, -58, 79, -99, 79, -112, 79, -106, 79, -112, 79, -111, 79, -63, 79, -64, 79, -58, 79, -100, 79, -60, 79, -107, 79, -58, 79, -112, 79, -110, 79, -106, 79, -106, 79, -60, 79, -112, 79, -109, 79, -64, 79, -105, 79, -108});
    }

    public static ArrayList O0OoO0OoOoOo0oO0oO(JSONArray r13) {
        ArrayList r0 = new ArrayList();
        int r2 = 0;
    L4:
        if (r2 >= r13.length()) goto L44;
        JSONObject r3 = r13.getJSONObject(r2);
        int r4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10396;
        if (oO0O0O0O0oOoO0O0Oo.o0o0o0O0O0OoO0oOo0(r3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[]{19, 115, 19, 122, 19, 104, 19, 124, 19, 69, 19, 111, 19, 121, 19, 126, 19, 101}))) == true) goto L43;
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r42 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26039;
        r42.OoO0oOoO0O0Oo0oO0o(r3.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r8, new byte[]{96, -30, 48, 33})));
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13799;
        r42.oO0o0o0O0O0oOoOo0o(r3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r7, new byte[]{-8, 43, -8, 55, -8, 41, -8, 48, -8, 62})));
        int r72 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22996);
        r42.o0Oo0o0O0o0o0o0O0o(r3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r72, new byte[]{24, -97, 24, -109, 24, -118, 24, -103, 24, -114, 24, -93, 24, -119, 24, -114, 24, -112})));
        int r73 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18799);
        String r5 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r73, new byte[]{114, 6, 114, 15, 114, 18, 114, 13, 114, 1, 114, 20});
        int r74 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4996;
        String r52 = r3.optString(r5, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r74, new byte[0]));
        int r82 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14847);
        int r75 = r3.optInt(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r82, new byte[]{34, 101, 34, 104, 34, 97, 34, 116, 34, 78, 34, 120, 34, 117}), 0);
        int r10 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1234);
        JSONObject r9 = r3.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r10, new byte[]{73, 56, 36, -62, -110, 63, -55, 70, -28, -16, 114, 21, -71, 81, -36, -21, 110, 57, 55, 65}));
        if (r9 != null) goto L11;
        int r92 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19591;
        String r93 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r92, new byte[0]);
    L12:
        int r102 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9334);
        if (com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r102, new byte[]{-3, 70, -2, -6, 127, 60, -65, -52, -33, -73}).equalsIgnoreCase(r52) == false) goto L15;
    L41:
        int r32 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-29385);
        String r33 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, new byte[]{87, -42, 82, -117, 119, -7});
    L42:
        r42.oO0oO0oOo0oO0oO0Oo(r33);
        r0.add(r42);
        goto L43
    L15:
        if (r75 == 3) goto L41;
        int r53 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25776;
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r53, new byte[]{85, -51, 80, -111, 117, -32}).equals(r93) == true) goto L41;
        int r76 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4133;
        boolean r54 = r3.optBoolean(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r76, new byte[]{67, -16, 67, -22, 67, -58, 67, -1, 67, -16, 67, -9, 67, -16, 67, -22, 67, -15, 67, -4, 67, -3}), false);
        int r77 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16944);
        int r78 = Math.max(0, r3.optInt(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r77, new byte[]{-5, 84, -5, 66, -5, 69, -5, 69, -5, 82, -5, 89, -5, 67, -5, 104, -5, 82, -5, 71, -5, 94, -5, 68, -5, 88, -5, 83, -5, 82, -5, 68}), 0));
        int r94 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29501);
        int r95 = Math.max(0, r3.optInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r94, new byte[]{31, -84, -113, -125, -57, -126, 99, -102, -79, -111, 88, -95, -84, 26, 86, 79, 43, 118, -107, -4, -54, -88, 101, 7, 50, -44, 25, 43}), 0));
        if (r54 == false) goto L35;
        if (r95 <= 0) goto L23;
        r78 = r95;
    L23:
        if (r78 <= 0) goto L34;
        StringBuilder r34 = new StringBuilder();
        int r55 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23426);
        r34.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r55, new byte[]{-25, -33, -37, 119}));
        r34.append(r78);
        r33 = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-57, 114, -11, 111}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24179), r34);
        if ((((o0o0o0oOoO0oOo0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) != 0) goto L42;
        switch(((-980421103) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -980421103: goto L33;
            case -738088022: goto L32;
            case -182229417: goto L31;
            case 798402436: goto L30;
            default: goto L28;
        };
    L28:
        int r56 = o0o0o0oOoO0oOo0OoO + 128;
    L29:
        o0o0o0oOoO0oOo0OoO = r56 & (-2);
        goto L42
    L30:
        r56 = o0o0o0oOoO0oOo0OoO + 244;
        goto L29
    L31:
        r56 = ((o0o0o0oOoO0oOo0OoO + 34) & (-2)) + 2;
        goto L29
    L32:
        r56 = o0o0o0oOoO0oOo0OoO + 238;
        goto L29
    L33:
        r56 = o0o0o0oOoO0oOo0OoO + 20;
        goto L29
    L34:
        int r57 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10768);
        r33 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r57, new byte[]{-108, 122, -110, 5, -73, 89});
        goto L42
    L35:
        if (r78 <= 0) goto L38;
        if (r95 <= 0) goto L38;
        StringBuilder r35 = new StringBuilder();
        int r58 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2575;
        r35.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r58, new byte[]{-119, -52, 18, 44, -70, 61, 29, -57}));
        r35.append(r78);
        int r59 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-13619);
        r35.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r59, new byte[]{-84, -92}));
        r35.append(r95);
        r33 = r35.toString();
    L38:
        if (r78 <= 0) goto L40;
        StringBuilder r36 = new StringBuilder();
        int r83 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 32250;
        r36.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r83, new byte[]{71, 65, -11, 106, 73, -98, 100, 22}));
        r36.append(r78);
        r33 = O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{16, 40, -122, -49}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18262), r36);
        goto L42
    L40:
        StringBuilder r510 = new StringBuilder();
        int r79 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4089);
        r510.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r79, new byte[]{-119, -16, 80, 51, -3, 44}));
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4516);
        r510.append(r3.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{-86, 49, -86, 51, -86, 63, -86, 55, -86, 34, -86, 59, -86, 60, -86, 11, -86, 40, -86, 57, -86, 54, -86, 42, -86, 58})));
        r33 = r510.toString();
        goto L42
    L11:
        int r11 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 921;
        String r103 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r11, new byte[]{-3, -108, 126, -100, 63, 19, -97, -38});
        int r112 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20393);
        r93 = r9.optString(r103, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r112, new byte[0]));
    L43:
        r2 = r2 + 1;
        o0o0o0oOoO0oOo0OoO = 102;
        goto L4
    L44:
        return r0;
    }

    public static String O0o0oOoOo0oOoO0o0O(String r3) {
        ArrayList r32 = O0O0o0OoOo0oO0oO0o.O0O0o0OoOo0oO0oO0o(r3, String.class);     // Catch: Exception -> L14
        if (r32 == null) goto L12;
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29530;     // Catch: Exception -> L14
        String r0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-34, 0, -34, 15, -34, 0});     // Catch: Exception -> L14
        StringBuilder r12 = new StringBuilder();     // Catch: Exception -> L14
        Iterator r33 = r32.iterator();     // Catch: Exception -> L14
        if (r33.hasNext() == false) goto L10;
        Object r2 = r33.next();     // Catch: Exception -> L14
    L7:
        r12.append((CharSequence) r2);     // Catch: Exception -> L14
        if (r33.hasNext() == false) goto L10;
        r12.append(r0);     // Catch: Exception -> L14
        r2 = r33.next();     // Catch: Exception -> L14
    L10:
        return r12.toString();
    L12:
        int r34 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19494;
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r34, new byte[0]);
    }

    public static LinkedHashMap o0OoO0oO0oOoO0O0oO() {
        LinkedHashMap r0 = new LinkedHashMap();
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23125;
        String r2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{-99, 4, 78, -41, -89, 37, -45, -64, 105, -69, -76, -104, 90, 28, -83, 64, 86, -4, -85, 58, 85, -50, -86, -68, -43, 7});
        int r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12292;
        String r32 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[]{59, -11, 59, -45, 59, -44, 59, -58, 59, -42, 59, -64, 59, -111, 59, -61, 59, -35, 59, -31, 59, -51, 59, -55, 59, -39, 59, -42, 59, -48, 59, -53, 59, -49, 59, -57, 59, -57, 59, -56, 59, -58, 59, -3, 59, -18, 59, -30, 59, -26, 59, -8, 59, -20, 59, -5, 59, -22, 59, -23, 59, -32, 59, -16, 59, -95, 59, -6, 59, -59, 59, -52, 59, -31, 59, -35, 59, -88, 59, -88, 59, -64, 59, -28, 59, -81, 59, -88, 59, -60, 59, -46, 59, -6, 59, -21, 59, -22, 59, -25, 59, -23, 59, -17, 59, -62});
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1348524714;
        if (r42 != (-1352123011)) goto L5;
        int r43 = ((o0o0o0oOoO0oOo0OoO + 128) & (-2)) + 66;
    L8:
        o0o0o0oOoO0oOo0OoO = r43 & (-2);
        r0.put(r2, r32);
        switch(((-361735603) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -903176611: goto L19;
            case -361735603: goto L18;
            case 369658196: goto L17;
            case 1423403000: goto L16;
            default: goto L14;
        };
    L14:
        int r22 = o0o0o0oOoO0oOo0OoO + 158;
    L15:
        o0o0o0oOoO0oOo0OoO = r22 & (-2);
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10928);
        String r24 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r23, new byte[]{-96, 41, -48, 84, 104, 123, 52, 98, 26, 97, -115, 123});
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 430805704;
        if (r33 == (-1104969179)) goto L29;
        if (r33 != 430805704) goto L24;
        int r34 = o0o0o0oOoO0oOo0OoO + 46;
    L26:
        o0o0o0oOoO0oOo0OoO = r34 & (-2);
        byte[] r44 = {67, 112, -95, -29, -48, -97, 104, 16, -76, 69, -38, 122, -19, 96, 118, -17, -69, 48, -35, -55, 110, -79, 55, 10, 27, -40, 13, -65, -122, -78, 67, 57, 33, -7, -112, -108, -56, 56, -28, 118, -14, 76, 121, 76, -68, -59, -34, 10, -17, 121, 119, -90, 59, -92, -99, -76, 78, -86, -89, 11, -45, -13, -23, -25, 116, -41, 58, 40, -99, 65, -50, -81, -25, 122, 115, -8, -71, -101, -36, -118, -18, 7, 119, 87, 59, -4, -99, -94, 78, -116, -89, 50};
        int r35 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18686);
        switch((2092904160 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -381222082: goto L37;
            case 721648782: goto L36;
            case 1736273545: goto L35;
            case 2092904160: goto L34;
            default: goto L32;
        };
    L32:
        int r5 = o0o0o0oOoO0oOo0OoO + 26;
    L33:
        o0o0o0oOoO0oOo0OoO = r5 & (-2);
        String r36 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r35, r44);
        switch(((-308901459) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -2111924301: goto L45;
            case -1337364994: goto L44;
            case -842296608: goto L43;
            case -308901459: goto L42;
            default: goto L40;
        };
    L40:
        int r45 = o0o0o0oOoO0oOo0OoO + 212;
    L41:
        o0o0o0oOoO0oOo0OoO = r45 & (-2);
        r0.put(r24, r36);
        byte[] r25 = {43, 56, 21, -59, 10, -66, 5, 31, 2, -101, 1, 26, 0, -54, 0, 51, -128, 69, -64, 97};
        int r37 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-178);
        int r46 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1224032015;
        if (r46 != (-877764126)) goto L49;
        int r47 = ((o0o0o0oOoO0oOo0OoO + 226) & (-2)) + 242;
    L52:
        o0o0o0oOoO0oOo0OoO = r47 & (-2);
        String r26 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r37, r25);
        int r38 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27029);
        r0.put(r26, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r38, new byte[]{-68, -20, -68, -13, -68, -14, -68, -6, -68, -67, -68, -1, -68, -9, -68, -21, -68, -24, -68, -67, -68, -1, -68, -17, -68, -24}));
        byte[] r1 = {-13, -58, -13, -21, -13, -23, -13, -14, -13, -28, -13, -18, -13, -9, -13, -81, -13, -39, -13, -11, -13, -1, -13, -21};
        int r27 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18139;
        int r39 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1054228407;
        if (r39 == (-745179239)) goto L65;
        if (r39 != 1054228407) goto L60;
        int r310 = o0o0o0oOoO0oOo0OoO + 120;
    L62:
        o0o0o0oOoO0oOo0OoO = r310 & (-2);
        String r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r27, r1);
        switch(((-938581111) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -2077512753: goto L72;
            case -1853934382: goto L71;
            case -938581111: goto L70;
            case 176434693: goto L70;
            default: goto L68;
        };
    L68:
        int r28 = o0o0o0oOoO0oOo0OoO + 68;
    L69:
        o0o0o0oOoO0oOo0OoO = r28 & (-2);
        int r29 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29640;
        r0.put(r12, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r29, new byte[]{-32, -99, -32, -115, -32, -114, -32, -109, -32, -111, -32, -102, -32, -101, -32, -113, -32, -99, -32, -102, -32, -104, -32, -40, -32, -102, -32, -126, -32, -99, -32, -99}));
        return r0;
    L70:
        r28 = o0o0o0oOoO0oOo0OoO + 224;
        goto L69
    L71:
        r28 = o0o0o0oOoO0oOo0OoO + 60;
        goto L69
    L72:
        r28 = o0o0o0oOoO0oOo0OoO + 250;
        goto L69
    L60:
        if (r39 == 1503988336) goto L63;
        r310 = o0o0o0oOoO0oOo0OoO + 90;
        goto L62
    L63:
        r310 = ((o0o0o0oOoO0oOo0OoO + 160) & (-2)) + 134;
        goto L62
    L65:
        r310 = o0o0o0oOoO0oOo0OoO + 240;
        goto L62
    L49:
        if (r46 == 966321651) goto L54;
        if (r46 == 1224032015) goto L53;
        r47 = o0o0o0oOoO0oOo0OoO + 120;
        goto L52
    L53:
        r47 = o0o0o0oOoO0oOo0OoO + 158;
        goto L52
    L54:
        r47 = o0o0o0oOoO0oOo0OoO + 96;
        goto L52
    L42:
        r45 = o0o0o0oOoO0oOo0OoO + 170;
        goto L41
    L43:
        r45 = o0o0o0oOoO0oOo0OoO + 104;
        goto L41
    L44:
        r45 = o0o0o0oOoO0oOo0OoO + 144;
        goto L41
    L45:
        r45 = o0o0o0oOoO0oOo0OoO + 250;
        goto L41
    L34:
        r5 = o0o0o0oOoO0oOo0OoO + 100;
        goto L33
    L35:
        r5 = o0o0o0oOoO0oOo0OoO + 156;
        goto L33
    L36:
        r5 = o0o0o0oOoO0oOo0OoO + 14;
        goto L33
    L37:
        r5 = o0o0o0oOoO0oOo0OoO + 62;
        goto L33
    L24:
        if (r33 == 1247953317) goto L27;
        r34 = o0o0o0oOoO0oOo0OoO + 134;
        goto L26
    L27:
        r34 = ((o0o0o0oOoO0oOo0OoO + 120) & (-2)) + 58;
        goto L26
    L29:
        r34 = ((o0o0o0oOoO0oOo0OoO + 60) & (-2)) + 90;
        goto L26
    L16:
        r22 = ((o0o0o0oOoO0oOo0OoO + 80) & (-2)) + 132;
        goto L15
    L17:
        r22 = ((o0o0o0oOoO0oOo0OoO + 178) & (-2)) + 250;
        goto L15
    L18:
        r22 = o0o0o0oOoO0oOo0OoO + 196;
        goto L15
    L19:
        r22 = ((o0o0o0oOoO0oOo0OoO + 136) & (-2)) + 188;
        goto L15
    L5:
        if (r42 == (-1303335190)) goto L10;
        if (r42 == 1348524714) goto L9;
        r43 = o0o0o0oOoO0oOo0OoO + 148;
        goto L8
    L9:
        r43 = o0o0o0oOoO0oOo0OoO + 246;
        goto L8
    L10:
        r43 = o0o0o0oOoO0oOo0OoO + 90;
        goto L8
    }

    public String categoryContent(String r2, String r3, boolean r4, HashMap<String, String> r5) {
        JSONObject r42 = new JSONObject();
        int r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6029);
        r42.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{-24, 79, -24, 94, -24, 88, -24, 90, -24, 96, -24, 81, -24, 74, -24, 82, -24, 93, -24, 90, -24, 77}), Integer.parseInt(r3));
        int r32 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25791;
        r42.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r32, new byte[]{-24, 104, 116, 110, 58, 111, -99, 117, -50, -27, 103, 50, 51, -1, -103, -74, 76, -121, 38, 6, 19, 87, 9, -4, -124, -70}), r2);
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18328);
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(O0OoO0OoOoOo0oO0oO(new JSONArray(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r33, new byte[]{-114, -20, -114, -16, -114, -16, -114, -12, -114, -9, -114, -66, -114, -85, -114, -85, -114, -27, -114, -12, -114, -19, -114, -86, -114, -4, -114, -19, -114, -30, -114, -27, -114, -22, -114, -27, -114, -25, -114, -29, -114, -86, -114, -25, -114, -21, -114, -23, -114, -85, -114, -10, -114, -31, -114, -9, -114, -16, -114, -85, -114, -14, -114, -75, -114, -85, -114, -10, -114, -12, -114, -25, -114, -85, -114, -9, -114, -31, -114, -27, -114, -10, -114, -25, -114, -20, -114, -37, -114, -27, -114, -22, -114, -19, -114, -23, -114, -31, -114, -9}), r42.toString(), o0OoO0oO0oOoO0O0oO()).o0OoO0oO0oOoO0O0oO())));
    }

    public String detailContent(List<String> r10) {
        JSONObject r0 = new JSONObject();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18723);
        String r1 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{28, -99, 14, 41, 7, 82, -125, -7});
        int r22 = 0;
        JSONObject r102 = r0.put(r1, Integer.parseInt(r10.get(0)));
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15823);
        JSONObject r02 = new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[]{74, -121, 37, 3, -110, -49, -55, 45, -28, -35, -14, 109, 121, 4, -68, -70, 94, 43, -81, 85, -41, -5, 107, -25, 53, -100, 26, -101, -115, 31, -58, -35, -29, 48, 113, -50, 56, -76, 28, 12, -114, 27, -57, 121, -29, -30, -15, -85, -8, -52, 124, 3, 62, 93, 31, 111, 15, -6, 7, -24, 3, -107, 1, -64, 0, -41, 0, 14, -128, 78, -64, 124, -32, 32, -16, 96, 120, 102, -68, 117, -34, 95, 111, 97, 55, -18, 27, -87, 13, -115, -122, -107, -61, 39, 97, -40, -80, -69, 88, 27, 44, 86, -106, 114, 75, 97}), r102.toString(), o0OoO0oO0oOoO0O0oO()).o0OoO0oO0oOoO0O0oO());
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26740;
        JSONObject r13 = r02.getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{-125, 22, -125, 24, -125, 28, -125, 25, -125, 22}));
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r32 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17347);
        r32.OoO0oOoO0O0Oo0oO0o(r13.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[]{58, -1, 58, -13})));
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23098);
        r32.oO0o0o0O0O0oOoOo0o(r13.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r5, new byte[]{-43, 42, -43, 54, -43, 40, -43, 49, -43, 63})));
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1685;
        r32.o0Oo0o0O0o0o0o0O0o(r13.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r52, new byte[]{47, 40, 47, 37, 47, 63, 47, 45, 47, 61, 47, 17, 47, 56, 47, 62, 47, 47})));
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31957;
        r32.oO0oO0oOo0oO0oO0Oo(r13.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r6, new byte[]{-49, -62, -49, -43, -49, -35, -49, -47, -49, -62, -49, -37, -49, -61})));
        int r53 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10934;
        r32.o0OoO0o0Oo0o0o0OoO(O0o0oOoOo0oOoO0o0O(r13.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r53, new byte[]{69, 81, 69, 82, 69, 70, 69, 92, 69, 70, 69, 70}))));
        int r7 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23583;
        r32.o0OoOoOo0O0OoOoOo0(r13.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r7, new byte[]{84, 2, 42, 90, 21, 107, 10, -23, 5, 37, -126, -41, 65, 62, -96, -38})));
        int r72 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7348;
        r32.o0O0oO0O0oO0O0o0Oo(r13.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r72, new byte[]{95, 23, 47, -36, -105, -81, 75, -115, -91, -123, -46, -110, -23, 13, 116, -54, -70, 54, -35, 64, 110, -7})));
        int r54 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30008;
        r32.o0o0o0O0O0OoO0oOo0(r13.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r54, new byte[]{28, 60, 28, 43, 28, 34, 28, 43, 28, 47, 28, 61, 28, 43, 28, 17, 28, 55, 28, 43, 28, 47, 28, 60})));
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14517;
        r32.o0o0o0OoOo0o0oO0oO(r13.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r62, new byte[]{76, 37, 38, 78, -109, 114, 73, -29, -92, -86, 82, 12})));
        int r63 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9467);
        r32.oO0o0O0oOoOoO0OoOo(O0o0oOoOo0oOoO0o0O(r13.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r63, new byte[]{55, 66, 55, 74, 55, 91, 55, 78, 55, 112, 55, 91, 55, 78, 55, 72, 55, 92}))));
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-32156);
        JSONObject r03 = r02.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r42, new byte[]{63, -10, 31, -83, 15, -108, 7, -126, -125, -101, 65, -103, -96, -115})).getJSONObject(0);
        int r14 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24579;
        JSONArray r04 = r03.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r14, new byte[]{86, 49, -85, 90, 85, -4, 42, -71, -107, 10, -54, -42, -27, 60, 114, -33}));
        ArrayList r15 = new ArrayList();
    L4:
        if (r22 >= r04.length()) goto L15;
        JSONObject r43 = r04.getJSONObject(r22);
        StringBuilder r64 = new StringBuilder();
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14504);
        r64.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r8, new byte[]{-69, 21}));
        r22 = r22 + 1;
        r64.append(r22);
        int r82 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25530);
        r64.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r82, new byte[]{34, -101}));
        int r83 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-25406);
        r64.append(r43.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r83, new byte[]{-28, 92, -28, 64, -28, 94, -28, 71, -28, 73})));
        int r84 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3602;
        r64.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r84, new byte[]{-16, 22}));
        int r85 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12261;
        r64.append(r43.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r85, new byte[]{-26, 0, -26, 12})));
        r15.add(r64.toString());
        if ((((o0o0o0oOoO0oOo0OoO + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) != 0) goto L4;
        switch(((-226763636) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1768437307: goto L14;
            case -1609324812: goto L13;
            case -226763636: goto L12;
            case 1264739143: goto L11;
            case 1859421375: goto L9;
            default: goto L9;
        };
    L9:
        int r44 = o0o0o0oOoO0oOo0OoO + 210;
    L10:
        o0o0o0oOoO0oOo0OoO = r44 & (-2);
        goto L4
    L11:
        r44 = o0o0o0oOoO0oOo0OoO + 164;
        goto L10
    L12:
        r44 = o0o0o0oOoO0oOo0OoO + 8;
        goto L10
    L13:
        r44 = ((o0o0o0oOoO0oOo0OoO + 86) & (-2)) + 16;
        goto L10
    L14:
        r44 = o0o0o0oOoO0oOo0OoO + 74;
        goto L10
    L15:
        int r05 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1210);
        r32.oO0OoOoO0o0Oo0Oo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r05, new byte[]{-64, 97, 28, 21, -61, 42, -33, -121}));
        int r06 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30686);
        String r103 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r06, new byte[]{42, -115});
        StringBuilder r07 = new StringBuilder();
        Iterator r16 = r15.iterator();
        if (r16.hasNext() == false) goto L20;
    L17:
        r07.append((CharSequence) r16.next());
        if (r16.hasNext() == false) goto L20;
        r07.append(r103);
    L20:
        r32.O0oOoO0O0Oo0OoOo0o(r07.toString());
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(r32);
    }

    public String homeContent(boolean r7) {
        ArrayList r72 = new ArrayList();
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17769);
        String r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{104, 69, 104, 70});
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28060);
        r72.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r12, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{-73, -63, 91, -100, -1, 77, -71, -39}), null));
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8198);
        String r13 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[]{-41, -5, -41, -8, -41, -30, -41, -4, -41, -9});
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3193);
        r72.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r13, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r33, new byte[]{73, -101, 76, -58}), null));
        int r34 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2103;
        String r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r34, new byte[]{101, -101, 101, -125, 101, -105});
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21971;
        r72.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r2, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, new byte[]{-100, -58, 78, 5, -89, 116}), null));
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-6548);
        String r23 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r22, new byte[]{5, -110, -126, -105, -63, 27});
        int r35 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13648;
        r72.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r23, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r35, new byte[]{-106, -66, -106, -83, -106, -87}), null));
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r72);
    }

    public void init(Context r5, String r6) {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-781993628);
        if (r0 == (-1497630950)) goto L8;
        if (r0 == (-781993628)) goto L7;
        int r02 = o0o0o0oOoO0oOo0OoO + 128;
    L6:
        o0o0o0oOoO0oOo0OoO = r02 & (-2);
        super.init(r5, r6);
        if (TextUtils.isEmpty(this.O0OoO0OoOoOo0oO0oO) == true) goto L12;
    L48:
        AwInit.execute(new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O(18, this));
        return;
    L12:
        switch(((-1476813709) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1476813709: goto L20;
            case -993998681: goto L19;
            case 964647375: goto L18;
            case 1163590961: goto L17;
            case 1226512147: goto L15;
            default: goto L13;
        };
    L13:
        int r52 = o0o0o0oOoO0oOo0OoO + 28;
    L14:
        o0o0o0oOoO0oOo0OoO = r52 & (-2);
        UUID r53 = UUID.randomUUID();
        switch((17808708 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -2126890366: goto L29;
            case -138233533: goto L28;
            case 17808708: goto L27;
            case 1184226956: goto L26;
            case 1240141786: goto L25;
            default: goto L23;
        };
    L23:
        int r1 = o0o0o0oOoO0oOo0OoO + 208;
    L24:
        o0o0o0oOoO0oOo0OoO = r1 & (-2);
        this.O0OoO0OoOoOo0oO0oO = r53.toString();
        int r54 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1511198452;
        if (r54 != (-1089146701)) goto L33;
        int r55 = o0o0o0oOoO0oOo0OoO + 106;
    L36:
        o0o0o0oOoO0oOo0OoO = r55 & (-2);
        byte[] r03 = {-92, 116, 82, 96, -87, 103, -44, -20, -22, 31, 117, 73, -70, -12};
        int r56 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30851);
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-66229585);
        if (r12 == (-1756940681)) goto L46;
        if (r12 == (-66229585)) goto L45;
        int r13 = o0o0o0oOoO0oOo0OoO + 204;
    L44:
        o0o0o0oOoO0oOo0OoO = r13 & (-2);
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0oOoOo0Oo0Oo0O0(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r56, r03), this.O0OoO0OoOoOo0oO0oO);
        goto L48
    L45:
        r13 = o0o0o0oOoO0oOo0OoO + 226;
        goto L44
    L46:
        r13 = ((o0o0o0oOoO0oOo0OoO + 18) & (-2)) + 12;
        goto L44
    L33:
        if (r54 == (-25668355)) goto L38;
        if (r54 == 1511198452) goto L37;
        r55 = o0o0o0oOoO0oOo0OoO + 224;
        goto L36
    L37:
        r55 = o0o0o0oOoO0oOo0OoO + 10;
        goto L36
    L38:
        r55 = ((o0o0o0oOoO0oOo0OoO + 6) & (-2)) + 72;
        goto L36
    L25:
        r1 = o0o0o0oOoO0oOo0OoO + 114;
        goto L24
    L26:
        r1 = o0o0o0oOoO0oOo0OoO + 54;
        goto L24
    L27:
        r1 = o0o0o0oOoO0oOo0OoO + 98;
        goto L24
    L28:
        r1 = o0o0o0oOoO0oOo0OoO + 148;
        goto L24
    L29:
        r1 = ((o0o0o0oOoO0oOo0OoO + 44) & (-2)) + 70;
        goto L24
    L15:
        int r57 = o0o0o0oOoO0oOo0OoO + 58;
    L16:
        r52 = (r57 & (-2)) + 250;
        goto L14
    L17:
        r52 = o0o0o0oOoO0oOo0OoO + 154;
        goto L14
    L18:
        r57 = o0o0o0oOoO0oOo0OoO + 78;
        goto L16
    L19:
        r52 = ((o0o0o0oOoO0oOo0OoO + 6) & (-2)) + 46;
        goto L14
    L20:
        r52 = o0o0o0oOoO0oOo0OoO + 14;
        goto L14
    L7:
        r02 = o0o0o0oOoO0oOo0OoO + 158;
        goto L6
    L8:
        r02 = ((o0o0o0oOoO0oOo0OoO + 64) & (-2)) + 216;
        goto L6
    }

    public final void oOo0Oo0oO0Oo0O0Oo0() {
    L16:
        th = move-exception;
        SpiderDebug.log(th);
        return;
    L4:
        if (TextUtils.isEmpty(this.O0o0oOoOo0oOoO0o0O) == true) goto L6;
        return;
    L6:
        LinkedHashMap r1 = o0OoO0oO0oOoO0O0oO();     // Catch: Throwable -> L16
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10851;     // Catch: Throwable -> L16
        r1.remove(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{-17, -91, -17, -112, -17, -110, -17, -113, -17, -113, -17, -109, -17, -117, -17, -103, -17, -115, -17, -103, -17, -121, -17, -128, -17, -122}));     // Catch: Throwable -> L16
        JSONObject r2 = new JSONObject();     // Catch: Throwable -> L16
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26406);     // Catch: Throwable -> L16
        JSONObject r22 = r2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[]{-48, 81, -48, 87, -48, 73, -48, 79, -48, 93, -48, 81, -48, 82, -48, 94, -48, 68, -48, 88, -48, 93, -48, 93, -48, 107, -48, 92, -48, 82}), this.O0OoO0OoOoOo0oO0oO);     // Catch: Throwable -> L16
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6999;     // Catch: Throwable -> L16
        String r33 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[]{-74, -39, -74, -42, -74, -55, -74, -18, -74, -33, -74, -45});     // Catch: Throwable -> L16
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9022);     // Catch: Throwable -> L16
        JSONObject r23 = r22.put(r33, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, new byte[]{54, -23, -101, 42, -51, -58, -26, -93, -13, 7, 121, -35, 60, -66, -98, 64, 79, 0, 39, -85, 19, -1, -119, -42, 68, -61, 34, 75, -111, 12, -56, -85, 100, 98, -78, 69, -39, 118, -20, -3, 118, 37, -69, 15, -35, -10, -18, -96, -9, 73, 123, -122, -67, -17, 94, -34, -81, 71, 87, -117, -85, -19, -43, -38, -22, -62, -11, 72, -6, -123, 125, 105, 62, -126, 31, 102}));     // Catch: Throwable -> L16
        int r34 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12395);     // Catch: Throwable -> L16
        String r35 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r34, new byte[]{3, -32, 3, -13, 3, -28, 3, -27, 3, -1, 3, -7, 3, -8, 3, -55, 3, -11, 3, -7, 3, -14, 3, -13});     // Catch: Throwable -> L16
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14112);     // Catch: Throwable -> L16
        JSONObject r24 = r23.put(r35, Integer.parseInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r52, new byte[]{-98, -69, -49, 118, -25, -111, 115, -31, -71, -40, 92, -58, 46, 74, 23, 8})));     // Catch: Throwable -> L16
        int r36 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21937);     // Catch: Throwable -> L16
        String r37 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r36, new byte[]{-128, -37, 64, 52, 32, 79, -112, 121, 72, 101, 36, 96, 18, 110});     // Catch: Throwable -> L16
        int r53 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15534;     // Catch: Throwable -> L16
        JSONObject r25 = r24.put(r37, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r53, new byte[]{-43, 60, 106, -54, 53, 35, 26, -54}));     // Catch: Throwable -> L16
        int r42 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 32390;     // Catch: Throwable -> L16
        JSONObject r26 = r25.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r42, new byte[]{92, 123, -82, 96, -41, 105, 107, -34, -75, -87, 90, -114, -83, 4}), 30);     // Catch: Throwable -> L16
        JSONObject r38 = new JSONObject(r26.toString());     // Catch: Throwable -> L16
        int r54 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20566);     // Catch: Throwable -> L16
        String r43 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r54, new byte[]{103, 46, -77, -60, -39, -89, -20, -128, -10, 27, 123, 84});     // Catch: Throwable -> L16
        int r6 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9947);     // Catch: Throwable -> L16
        JSONObject r39 = r38.put(r43, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{111, 39, 111, 45, 111, 39, 111, 43, 111, 44, 111, 36, 111, 44, 111, 36, 111, 41}));     // Catch: Throwable -> L16
        int r62 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11069;     // Catch: Throwable -> L16
        JSONObject r44 = new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r62, new byte[]{82, -48, 82, -51, 82, -50, 82, -53, 82, -49, 82, -121, 82, -111, 82, -112, 82, -47, 82, -63, 82, -37, 82, -99, 82, -52, 82, -36, 82, -48, 82, -42, 82, -58, 82, -56, 82, -55, 82, -52, 82, -126, 82, -50, 82, -63, 82, -62, 82, -113, 82, -57, 82, -41, 82, -51, 82, -57, 82, -47, 82, -49, 82, -56, 82, -10, 82, -22, 82, -75, 82, -19, 82, -83, 82, -78, 82, -3, 82, -13, 82, -7, 82, -12, 82, -4, 82, -25, 82, -71, 82, -31, 82, -28, 82, -30, 82, -5, 82, -3}), r39.toString(), r1).o0OoO0oO0oOoO0O0oO());     // Catch: Throwable -> L16
        int r310 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24418;     // Catch: Throwable -> L16
        String r311 = r44.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r310, new byte[]{-88, -72, 84, 5, 42, 87, 21, 119, 10, -31, -123, 35, -62, -51, 97, 54, -80, -51}));     // Catch: Throwable -> L16
        int r55 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-27588);     // Catch: Throwable -> L16
        if (r44.optBoolean(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r55, new byte[]{108, -48, 54, 52})) == true) goto L9;
    L20:
        StringBuilder r12 = new StringBuilder();     // Catch: Throwable -> L16
        int r312 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29845;     // Catch: Throwable -> L16
        r12.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r312, new byte[]{74, 104, 37, 105, 18, -21, 9, 36, -124, -50, -62, 36, 97, 5, 48, -32, -104, 56, -52, 80, -26, 97, 115, 125, 57, -92, -100, -95, 78, 9, 39, 81, -109, -12, -55, -96, 100, -125, 50, 29, 25, 94, -116, -7, 70, 110, 35, 65, -111, -14, -56, -96, 100, 8, 50, 87, -103, 125, 76, -74, 38, 102}));     // Catch: Throwable -> L16
        r12.append(r44);     // Catch: Throwable -> L16
        throw new IllegalStateException(r12.toString());     // Catch: Throwable -> L16
    L9:
        if (TextUtils.isEmpty(r311) == true) goto L20;
        long r45 = System.currentTimeMillis() / 1000;     // Catch: Throwable -> L16
        StringBuilder r63 = new StringBuilder();     // Catch: Throwable -> L16
        StringBuilder r7 = new StringBuilder(73);     // Catch: Throwable -> L16
        r7.append("ꆌꇋꆆꆉꆙꆕꆊꆟꇇꆉꆟꆉꆉꆓꆕꆔꆆꆑꆟꆃꆥꆓꆞꇇꆛꆔꆞꆈꆕꆓꆞꇗꇌꇊꇈꇊꇊꇈꇊꇏꇗꆘꆟꆎꆛꇗꆝꆒꇗꇎꇌꇈꇋꇊꇊꇎꇏꇉꇂꇍꇗꇋꆆꆙꆒꆛꆖꆖꆟꆔꆝꆟꇇ");     // Catch: Throwable -> L16
        String r0 = r7.toString();     // Catch: Throwable -> L16
        r63.append(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10591, r0));     // Catch: Throwable -> L16
        r63.append(r311);     // Catch: Throwable -> L16
        int r72 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7309);     // Catch: Throwable -> L16
        r63.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r72, new byte[]{-29, 85, -29, 64, -29, 71, -29, 90, -29, 93, -29, 72, -29, 69, -29, 69, -29, 72, -29, 93, -29, 64, -29, 70, -29, 71, -29, 20}));     // Catch: Throwable -> L16
        String r02 = this.O0OoO0OoOoOo0oO0oO;     // Catch: Throwable -> L16
        Locale r73 = Locale.ROOT;     // Catch: Throwable -> L16
        r63.append(r02.toLowerCase(r73));     // Catch: Throwable -> L16
        int r8 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2308);     // Catch: Throwable -> L16
        r63.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r8, new byte[]{-24, -15, -24, -3, -24, -20, -24, -18, -24, -26, -24, -20, -24, -22, -24, -24, -24, -80}));     // Catch: Throwable -> L16
        int r82 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32684;     // Catch: Throwable -> L16
        r63.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r82, new byte[]{36, -29, 36, -18, 36, -17, 36, -83, 36, -13, 36, -16, 36, -29, 36, -11, 36, -8, 36, -89, 36, -17, 36, -24, 36, -1, 36, -27, 36, -31, 36, -1, 36, -66, 36, -23, 36, -12, 36, -9, 36, -7}));     // Catch: Throwable -> L16
        int r83 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2403;     // Catch: Throwable -> L16
        r63.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r83, new byte[]{-42, -111, -42, -101, -42, -120, -42, -97, -42, -98, -42, -124, -42, -126, -42, -125, -42, -78, -42, -114, -42, -126, -42, -119, -42, -120, -42, -48}));     // Catch: Throwable -> L16
        int r03 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23658);     // Catch: Throwable -> L16
        r63.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r03, new byte[]{115, 52, 115, 51, 115, 50, 115, 49, 115, 54, 115, 53, 115, 52, 115, 48}));     // Catch: Throwable -> L16
        int r84 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8929;     // Catch: Throwable -> L16
        r63.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r84, new byte[]{-7, 68, -7, 91, -7, 80, -7, 89, -7, 86, -7, 86, -7, 93, -7, 84, -7, 5}));     // Catch: Throwable -> L16
        int r85 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29510;     // Catch: Throwable -> L16
        r63.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r85, new byte[]{-4, 17, -4, 23, -4, 5, -4, 17}));     // Catch: Throwable -> L16
        int r04 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6060);     // Catch: Throwable -> L16
        r63.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r04, new byte[]{-68, 43, -68, 53, -68, 48, -68, 38, -68, 39, -68, 13, -68, 34, -68, 56, -68, 62, -68, 108, -68, 104, -68, 106, -68, 102}));     // Catch: Throwable -> L16
        int r9 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19223);     // Catch: Throwable -> L16
        r63.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r9, new byte[]{-128, 45, -128, 121, -128, 120, -128, 44, -128, 121, -128, 46, -128, 46, -128, 121, -128, 127, -128, 120, -128, 125, -128, 47, -128, 47, -128, 47, -128, 120, -128, 126, -128, 43, -128, 43, -128, 47, -128, 47, -128, 121, -128, 36, -128, 45, -128, 37, -128, 120, -128, 37, -128, 46, -128, 42, -128, 42, -128, 45, -128, 43, -128, 45, -128, 46, -128, 125, -128, 47, -128, 37, -128, 40, -128, 122, -128, 44, -128, 37, -128, 44, -128, 127, -128, 36, -128, 41, -128, 47, -128, 41, -128, 40, -128, 120, -128, 121, -128, 127, -128, 37, -128, 125, -128, 44, -128, 127, -128, 41, -128, 43, -128, 47, -128, 47, -128, 125, -128, 41, -128, 42, -128, 121, -128, 46, -128, 45}).toLowerCase(r73));     // Catch: Throwable -> L16
        int r92 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3434);     // Catch: Throwable -> L16
        r63.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r92, new byte[]{56, -109, 56, -101, 56, -122, 56, -126, 56, -118, 56, -100, 56, -101, 56, -114, 56, -126, 56, -97, 56, -46}));     // Catch: Throwable -> L16
        r63.append(r45);     // Catch: Throwable -> L16
        String r64 = r63.toString();     // Catch: Throwable -> L16
        int r93 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13037;     // Catch: Throwable -> L16
        byte[] r86 = oO0O0O0O0oOoO0O0Oo.oO0oO0oOo0oO0oO0Oo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r93, new byte[]{17, 66, 8, -113, 4, 104, 2, 28, -127, 37, 64, -72, 32, 124, 16, 22, -120, 38, -60, 60, -30, 55, -15, 96, 120, -80, -68, 119, 94, 23, -81, 116, 87, -22, -85, -3, -43, -38, -22, -62, 117, 25, 58, -124, -99, 108, 78, -50, 39, 51, 19, -50, -119, -20, 68, -35, 34, 76, -111, 2, 72, -5, -92, 126, 82, 67, -87, 38, -44, -17, 106, 114, -75, 17, -38, -96, -19, 45, -10, -64, 123, 51, 61, -104, -98, -30, -49, 11, 103, -121, -77, -24, -39, -44, 108, -112, 54, 31, -101, 15, 77, -81, 38, -83, -109, 82, -55, -123, 100, -18, 50, 85, -103, 2, 76, -88, 38, 46, -109, 23, 73, -96, -92, -6, 82, 80, 41, 5}));     // Catch: Throwable -> L16
        int r10 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24588);     // Catch: Throwable -> L16
        String r94 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r10, new byte[]{-95, 40, 80, -50, 40, 48, -108, 71, 74, 58, 37, 105, -110, -23, 73, 43, 36, -60, 18, 62, 9, 92, 4, -71, -126, 57, -63, 64, -32, -31, 112, 58, 56, 77, 28, 125, 14, 103, 7, 43, -125, -12, 65, -16});     // Catch: Throwable -> L16
        Charset r102 = StandardCharsets.UTF_8;     // Catch: Throwable -> L16
        byte[] r87 = MyCrypto.hmacSha256(r94.getBytes(r102), r86);     // Catch: Throwable -> L16
        String r65 = oO0O0O0O0oOoO0O0Oo.O0O0o0OoOo0oO0oO0o(MyCrypto.hmacSha256(r64.getBytes(r102), r87)).toLowerCase(r73);     // Catch: Throwable -> L16
        JSONObject r74 = new JSONObject(r26.toString());     // Catch: Throwable -> L16
        int r27 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28151;     // Catch: Throwable -> L16
        String r28 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r27, new byte[]{-102, -47, -102, -45, -102, -60, -102, -39, -102, -33, -102, -34});     // Catch: Throwable -> L16
        int r88 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 23890;     // Catch: Throwable -> L16
        JSONObject r29 = r74.put(r28, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r88, new byte[]{-6, 94, -6, 66, -6, 90, -6, 80, -6, 94, -6, 80, -6, 90, -6, 89}));     // Catch: Throwable -> L16
        int r89 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26572;     // Catch: Throwable -> L16
        JSONObject r210 = r29.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r89, new byte[]{-26, -4, -26, -9, -26, -2, -26, -13, -26, -13, -26, -6, -26, -15, -26, -8, -26, -6}), r311);     // Catch: Throwable -> L16
        int r313 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 26568;     // Catch: Throwable -> L16
        String r314 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r313, new byte[]{-98, -43, 79, 62, 39, -33, 19, -94, -119, -126, -60, -109, -30, 19, 113, 94, 56, -1, 28, 59, -114, 66, -57, 76, -29, -6, 113, -84, -72, -125, -36, 67, 110, 13, 55, 42});     // Catch: Throwable -> L16
        int r75 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26239);     // Catch: Throwable -> L16
        JSONObject r05 = r210.put(r314, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r75, new byte[]{87, 93, -85, -45, 85, -65, 42, -35, 21, 19, 10, -119, -123, 111, -62, -53, -31, 52, 112, -49, -72, 52, 92, 25, 46, 38, 23, 57, -117, -31, 69, -96, 34, -42, 17, 71, -120, -117, 68, 111, 34, 75, -111, 47, 72, -70, 36, 124, 18, 70, -119, 40, -60, -70, -30, 114, -15, 20, -8, -96, -4, 127, -2, 21, 127, 32, 63, -24, 31, -9, -113, -37, -57, -59, 99, -98, 49, -52, -104, -57, -52, 79, 102, 92, 51, 39, -103, -70, -52, -12, 102, 86, 51, 5, 25, -4, -116, -87, 70, 5, 35, 10, 17, -8, 8, -4, 4, 5, 2, 6, 1, 46, 0, -65, 0, 117, -128, 66, 64, 36, -96, 62, -48, 97, -24, 48, 116, 48}));     // Catch: Throwable -> L16
        int r315 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23382);     // Catch: Throwable -> L16
        JSONObject r06 = r05.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r315, new byte[]{12, 64, 12, 67, 12, 93, 12, 92, 12, 82}), r65);     // Catch: Throwable -> L16
        int r211 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22664;     // Catch: Throwable -> L16
        JSONObject r07 = r06.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r211, new byte[]{81, -47, 81, -52, 81, -56, 81, -64, 81, -42, 81, -47, 81, -60, 81, -56, 81, -43}), r45);     // Catch: Throwable -> L16
        int r46 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13112;     // Catch: Throwable -> L16
        JSONObject r212 = new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r46, new byte[]{64, -27, 64, -8, 64, -5, 64, -2, 64, -6, 64, -78, 64, -92, 64, -91, 64, -28, 64, -12, 64, -18, 64, -88, 64, -7, 64, -23, 64, -27, 64, -29, 64, -13, 64, -3, 64, -4, 64, -7, 64, -73, 64, -5, 64, -12, 64, -9, 64, -70, 64, -14, 64, -30, 64, -8, 64, -14, 64, -28, 64, -6, 64, -3, 64, -61, 64, -33, 64, -128, 64, -40, 64, -104, 64, -121, 64, -56, 64, -58, 64, -52, 64, -63, 64, -55, 64, -46, 64, -116, 64, -44, 64, -47, 64, -41, 64, -50, 64, -56}), r07.toString(), r1).o0OoO0oO0oOoO0O0oO());     // Catch: Throwable -> L16
        int r08 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1917;     // Catch: Throwable -> L16
        String r09 = r212.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r08, new byte[]{-28, -100, -28, -118, -28, -100, -28, -100, -28, -122, -28, -128, -28, -127, -28, -80, -28, -101, -28, -128, -28, -124, -28, -118, -28, -127}));     // Catch: Throwable -> L16
        int r13 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14231);     // Catch: Throwable -> L16
        if (r212.optBoolean(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r13, new byte[]{23, -90, 11, -113})) == true) goto L13;
    L18:
        StringBuilder r14 = new StringBuilder();     // Catch: Throwable -> L16
        int r47 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28870;     // Catch: Throwable -> L16
        r14.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r47, new byte[]{-1, -105, -1, -103, -1, -97, -1, -110, -1, -98, -1, -123, -1, -33, -1, -121, -1, -114, -1, -120, -1, -115, -1, -117, -1, -40, -1, -100, -1, -126, -1, -104, -1, -116, -1, -124, -1, -120, -1, -128, -1, -123, -1, -63, -1, -124, -1, -126, -1, -123, -1, -127, -1, -117, -1, -117, -1, -46, -1, -55}));     // Catch: Throwable -> L16
        r14.append(r212);     // Catch: Throwable -> L16
        throw new IllegalStateException(r14.toString());     // Catch: Throwable -> L16
    L13:
        if (TextUtils.isEmpty(r09) == true) goto L18;
        this.O0o0oOoOo0oOoO0o0O = r09;     // Catch: Throwable -> L16
        this.O0oOoOoO0O0O0O0o0O = System.currentTimeMillis();     // Catch: Throwable -> L16
    }

    public String playerContent(String r7, String r8, List<String> r9) {
        JSONObject r72 = new JSONObject();
        int r92 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7716);
        String r93 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r92, new byte[]{-91, -83, -91, -82, -91, -70, -91, -90, -91, -89, -91, -89});
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2262);
        JSONObject r73 = r72.put(r93, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{95, 118, 95, 99, 95, 97, 95, 123}));
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8101;
        JSONObject r74 = r73.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{76, 99, 76, 118, 76, 111, 76, 117, 76, 105, 76, 98, 76, 99, 76, 89, 76, 111, 76, 98}), Integer.parseInt(r8));
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5201);
        String r82 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{83, -116, 83, -112, 83, -112, 83, -108, 83, -105, 83, -34, 83, -53, 83, -53, 83, -123, 83, -108, 83, -115, 83, -54, 83, -100, 83, -115, 83, -126, 83, -123, 83, -118, 83, -123, 83, -121, 83, -125, 83, -54, 83, -121, 83, -117, 83, -119, 83, -53, 83, -126, 83, -111, 83, -118, 83, -121, 83, -112, 83, -115, 83, -117, 83, -118, 83, -105, 83, -53, 83, -110, 83, -43, 83, -53, 83, -115, 83, -105, 83, -105, 83, -111, 83, -127, 83, -55, 83, -123, 83, -118, 83, -128, 83, -106, 83, -117, 83, -115, 83, -128, 83, -55, 83, -108, 83, -120, 83, -123, 83, -99, 83, -122, 83, -123, 83, -121, 83, -113});
        String r75 = r74.toString();
        switch(((-757088329) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -757088329: goto L9;
            case -556994275: goto L8;
            case 192830201: goto L7;
            case 1902696816: goto L6;
            default: goto L4;
        };
    L4:
        int r02 = o0o0o0oOoO0oOo0OoO + 244;
    L5:
        o0o0o0oOoO0oOo0OoO = r02 & (-2);
        int r03 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-855851746);
        if (r03 == (-1035428841)) goto L19;
        if (r03 != (-855851746)) goto L14;
        int r04 = o0o0o0oOoO0oOo0OoO + 78;
    L16:
        o0o0o0oOoO0oOo0OoO = r04 & (-2);
        LinkedHashMap r05 = o0OoO0oO0oOoO0O0oO();
        byte[] r13 = {-25, 33, -25, 20, -25, 22, -25, 11, -25, 11, -25, 23, -25, 15, -25, 29, -25, 9, -25, 29, -25, 3, -25, 4, -25, 2};
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 175132780;
        if (r2 == (-2048073128)) goto L26;
        if (r2 == 175132780) goto L25;
        int r22 = o0o0o0oOoO0oOo0OoO + 82;
    L24:
        o0o0o0oOoO0oOo0OoO = r22 & (-2);
        r05.remove(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19500), r13));
        if (TextUtils.isEmpty(this.O0o0oOoOo0oOoO0o0O) == false) goto L30;
    L33:
        oOo0Oo0oO0Oo0O0Oo0();
    L35:
        if (TextUtils.isEmpty(this.O0o0oOoOo0oOoO0o0O) == true) goto L37;
        int r23 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14004;
        r05.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r23, new byte[]{71, 29, 71, 104, 71, 29, 71, 35, 71, 33, 71, 40, 71, 104, 71, 6, 71, 41, 71, 44, 71, 32, 71, 43, 71, 49, 71, 104, 71, 22, 71, 32, 71, 54, 71, 54, 71, 44, 71, 42, 71, 43}), this.O0o0oOoOo0oOoO0o0O);
    L37:
        int r14 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32374;
        String r15 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r14, new byte[]{-111, 33, -111, 117, -111, 41, -111, 63, -111, 58, -111, 53, -111, 48, -111, 48});
        int r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22466);
        r05.put(r15, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{40, -36, 40, -52, 40, -110, 40, -51, 40, -42, 40, -51, 40, -49, 40, -46, 40, -48, 40, -43, 40, -60, 40, -62, 40, -100, 40, -127}));
        JSONObject r83 = new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(r82, r75, r05).o0OoO0oO0oOoO0O0oO());
        int r94 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25063);
        JSONArray r76 = r83.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r94, new byte[]{76, -60, -90, 50, -45, 71, -23, -16, -12, -93, -6, 1, -3, 83, -2, -19, 127, 41, 63, -43}));
        ArrayList r84 = new ArrayList();
        int r06 = 0;
    L39:
        if (r06 >= r76.length()) goto L45;
        JSONObject r16 = r76.getJSONObject(r06);
        int r32 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 22052;
        String r24 = r16.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[]{29, 46, 29, 40, 29, 53}));
        if (TextUtils.isEmpty(r24) == true) goto L44;
        int r33 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27989);
        String r17 = r16.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r33, new byte[]{-8, -127, -4, 22, -2, 73, -1, 108, 127, -20, -65, -94, 95, -68, 47, -97, 23, -103, 11, -111, -123, -101}));
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29648;
        String r34 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[]{118, -82, 31, 58});
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1552;
        r84.add(r17.replace(r34, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r42, new byte[0])));
        r84.add(r24);
    L44:
        r06 = r06 + 1;
        goto L39
    L45:
        O0oOoOoO0O0O0O0o0O r77 = new O0oOoOoO0O0O0O0o0O();
        r77.O0OoO0o0o0oOo0oO0O(r84);
        return r77.toString();
    L30:
        if (this.O0oOoOoO0O0O0O0o0O == 0) goto L35;
        if ((System.currentTimeMillis() - this.O0oOoOoO0O0O0O0o0O) <= 21600000) goto L35;
    L25:
        r22 = o0o0o0oOoO0oOo0OoO + 106;
        goto L24
    L26:
        r22 = ((o0o0o0oOoO0oOo0OoO + 224) & (-2)) + 188;
        goto L24
    L14:
        if (r03 == (-103811346)) goto L17;
        r04 = o0o0o0oOoO0oOo0OoO + 82;
        goto L16
    L17:
        r04 = o0o0o0oOoO0oOo0OoO + 76;
        goto L16
    L19:
        r04 = ((o0o0o0oOoO0oOo0OoO + 246) & (-2)) + 18;
        goto L16
    L6:
        r02 = ((o0o0o0oOoO0oOo0OoO + 246) & (-2)) + 108;
        goto L5
    L7:
        r02 = o0o0o0oOoO0oOo0OoO + 140;
        goto L5
    L8:
        r02 = ((o0o0o0oOoO0oOo0OoO + 200) & (-2)) + 150;
        goto L5
    L9:
        r02 = o0o0o0oOoO0oOo0OoO + 126;
        goto L5
    }

    public String searchContent(String r4, boolean r5) {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27403);
        String r52 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[]{-126, 103, -126, 122, -126, 121, -126, 124, -126, 120, -126, 48, -126, 38, -126, 39, -126, 102, -126, 118, -126, 108, -126, 42, -126, 123, -126, 107, -126, 103, -126, 97, -126, 113, -126, 127, -126, 126, -126, 123, -126, 53, -126, 121, -126, 118, -126, 117, -126, 56, -126, 100, -126, 112, -126, 103, -126, 103, -126, 61, -126, 103, -126, 33, -126, 0, -126, 92, -126, 93, -126, 79, -126, 4, -126, 89, -126, 76, -126, 73, -126, 85, -126, 69, -126, 77, -126, 123, -126, 66, -126, 76, -126, 72, -126, 77, -126, 90, -126, 77});
        JSONObject r02 = new JSONObject();
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10415;
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(O0OoO0OoOoOo0oO0oO(new JSONArray(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(r52, r02.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{94, 57, -81, 64, -41, -13, 107, -69, 53, -121, 26, -102, -115, 38, -58, -56, -29, 59, 113, -35, 56, -70}), r4).toString(), o0OoO0oO0oOoO0O0oO()).o0OoO0oO0oOoO0O0oO())));
    }
}
