package com.github.catvod.spider;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class BiliYs extends Bili {
    public static int o0O0oO0O0oO0O0o0Oo = 493026496;
    public static JSONObject o0o0o0OoOo0o0oO0oO;
    public String o0OoO0o0Oo0o0o0OoO;
    public o0OoO0oO0oOoO0O0oO oO0O0O0O0oOoO0O0Oo;

    static {
        o0o0o0OoOo0o0oO0oO = new JSONObject();
    }

    public BiliYs() {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10212);
        this.o0OoO0o0Oo0o0o0OoO = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{28, 79});
    }

    public static void O0o0oOoOo0oOoO0o0O(JSONArray r7, ArrayList r8) {
        if (r7 == null) goto L20;
        int r0 = 0;
    L6:
        if (r0 >= r7.length()) goto L24;
        JSONObject r1 = r7.optJSONObject(r0);
        if (r1 == null) goto L19;
        oO0O0O0O0oOoO0O0Oo r2 = new oO0O0O0O0oOoO0O0Oo();
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 31583;
        r2.OoO0oOoO0O0Oo0oO0o(r1.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-36, 70, -36, 80, -36, 84, -36, 70, -36, 90, -36, 91, -36, 106, -36, 92, -36, 81})));
        int r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5860;
        r2.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0oO0o0O0O0OoOo0(r1.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{-57, 33, -57, 60, -57, 33, -57, 57, -57, 48}))));
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20781;
        String r42 = r1.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{18, 112, 18, 124, 18, 101, 18, 118, 18, 97}));
        if (r42.isEmpty() == true) goto L15;
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25084;
        if (r42.startsWith(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[]{-128, -53, -128, -41, -128, -41, -128, -45})) == true) goto L15;
        int r6 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-20593);
        r42 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r6, new byte[]{-62, 53, -31, 90, -16, -29, 120, 59, 60, 86, -98, 40}).concat(r42);
    L15:
        r2.o0Oo0o0O0o0o0o0O0o(r42);
        int r53 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31683;
        JSONObject r12 = r1.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r53, new byte[]{-2, -118, -2, -125, -2, -127, -2, -115, -2, -126, -2, -67, -2, -110, -2, -125, -2, -128, -2, -100, -2, -120}));
        if (r12 == null) goto L18;
        StringBuilder r43 = new StringBuilder();
        int r62 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-626);
        r43.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r62, new byte[]{-31, -53, -25, 1, -91, -103}));
        int r54 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9592);
        r43.append(r12.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r54, new byte[]{54, -99, 54, -116, 54, -125, 54, -97, 54, -113})));
        r2.oO0oO0oOo0oO0oO0Oo(r43.toString());
    L18:
        r8.add(r2);
    L19:
        r0 = r0 + 1;
        goto L6
    L24:
        return;
    }

    public static String O0oOoOoO0O0O0O0o0O(String r5) {
        if (r5 != null) goto L13;
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3783;
        r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r52, new byte[0]);
        o0O0oO0O0oO0O0o0Oo = 66;
        if ((55 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) != 0) goto L13;
        switch((1503110048 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -2045186688: goto L12;
            case -1640988056: goto L11;
            case 1292773394: goto L10;
            case 1503110048: goto L9;
            default: goto L7;
        };
    L7:
        int r0 = o0O0oO0O0oO0O0o0Oo + 70;
    L8:
        o0O0oO0O0oO0O0o0Oo = r0 & (-2);
        goto L13
    L9:
        r0 = o0O0oO0O0oO0O0o0Oo + 110;
        goto L8
    L10:
        r0 = ((o0O0oO0O0oO0O0o0Oo + 234) & (-2)) + 64;
        goto L8
    L11:
        r0 = o0O0oO0O0oO0O0o0Oo + 50;
        goto L8
    L12:
        r0 = o0O0oO0O0oO0O0o0Oo + 80;
    L13:
        String r53 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(r5);
        int r02 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32573);
        String r03 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r02, new byte[]{-32, 117});
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7090;
        String r54 = r53.replace(r03, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{102, 60, 102, 43, 102, 41}));
        int r04 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22643);
        String r05 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r04, new byte[]{91, 116});
        int r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1469);
        String r55 = r54.replace(r05, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-102, 14, -102, 25, -102, 106}));
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20475);
        String r06 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{92, -36, 92, -50, 92, -68});
        int r22 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13082;
        return r55.replace(r06, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{4, -47}));
    }

    public static String o0o0oO0o0O0O0OoOo0(LinkedHashMap r5) {
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7326;
        String r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{35, 64, 35, 65, 35, 70, 35, 78, 35, 21, 35, 67, 35, 17, 35, 22, 35, 68, 35, 27, 35, 24, 35, 27, 35, 73, 35, 75, 35, 24, 35, 67});
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12314;
        if (r0.equals(r5.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{7, -56, 7, -40, 7, -37, 7, -63, 7, -56, 7, -43}))) == false) goto L36;
        StringBuilder r02 = new StringBuilder();
        Iterator r52 = new TreeMap(r5).entrySet().iterator();
    L6:
        if (r52.hasNext() == false) goto L34;
        Map.Entry r2 = (Map.Entry) r52.next();
        if (TextUtils.isEmpty((CharSequence) r2.getKey()) == true) goto L6;
        int r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-23518);
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[]{28, -54, 28, -47, 28, -36, 28, -44}).equals(r2.getKey()) == true) goto L12;
        if (r02.length() <= 0) goto L24;
        r02.append('&');
    L24:
        r02.append(O0oOoOoO0O0O0O0o0O((String) r2.getKey()));
        r02.append('=');
        r02.append(O0oOoOoO0O0O0O0o0O((String) r2.getValue()));
        int r22 = o0O0oO0O0oO0O0o0Oo;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r22, 96, 7, 1, r22) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) != 0) goto L6;
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-811718052);
        if (r23 != (-811718052)) goto L29;
        int r24 = o0O0oO0O0oO0O0o0Oo + 54;
    L31:
        o0O0oO0O0oO0O0o0Oo = r24 & (-2);
        goto L6
    L29:
        if (r23 == (-543248861)) goto L32;
        r24 = o0O0oO0O0oO0O0o0Oo + 216;
        goto L31
    L32:
        r24 = ((o0O0oO0O0oO0O0o0Oo + 56) & (-2)) + 10;
        goto L31
    L12:
        if ((((o0O0oO0O0oO0O0o0Oo + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) != 0) goto L6;
        switch(((-921669999) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -921669999: goto L20;
            case 441589567: goto L19;
            case 677806534: goto L18;
            case 774035831: goto L17;
            default: goto L15;
        };
    L15:
        int r25 = o0O0oO0O0oO0O0o0Oo + 122;
    L16:
        o0O0oO0O0oO0O0o0Oo = r25 & (-2);
        goto L6
    L17:
        r25 = o0O0oO0O0oO0O0o0Oo + 152;
        goto L16
    L18:
        r25 = ((o0O0oO0O0oO0O0o0Oo + 16) & (-2)) + 192;
        goto L16
    L19:
        r25 = ((o0O0oO0O0oO0O0o0Oo + 222) & (-2)) + 236;
        goto L16
    L20:
        r25 = o0O0oO0O0oO0O0o0Oo + 194;
        goto L16
    L34:
        String r53 = r02.toString();
        StringBuilder r03 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r53);
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3258;
        r03.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r13, new byte[]{-39, 66, 108, -63, -74, 48, 91, 75, -83, -8, -42, -10}));
        int r26 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 127;
        r03.append(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(r53.concat(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r26, new byte[]{-3, -103, -3, -108, -3, -52, -3, -101, -3, -101, -3, -52, -3, -102, -3, -97, -3, -59, -3, -63, -3, -112, -3, -98, -3, -106, -3, -108, -3, -60, -3, -112, -3, -120, -3, -114, -3, -113, -3, -122, -3, -120, -3, -113, -3, -120, -3, -39, -3, -128, -3, -126, -3, -114, -3, -47, -3, -120, -3, -126, -3, -42, -3, -41}))));
        return r03.toString();
    L36:
        int r54 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17514);
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r54, new byte[]{113, 63, 113, 20, 113, 17, 113, 20, 113, 36, 113, 14, 113, 71, 113, 93, 113, 28, 113, 13, 113, 13, 113, 22, 113, 24, 113, 4, 113, 93, 113, 25, 113, 18, 113, 24, 113, 14, 113, 93, 113, 19, 113, 18, 113, 9, 113, 93, 113, 16, 113, 28, 113, 9, 113, 30, 113, 21, 113, 93, 113, 9, 113, 21, 113, 24, 113, 93, 113, 14, 113, 20, 113, 26, 113, 19, 113, 20, 113, 19, 113, 26, 113, 93, 113, 14, 113, 24, 113, 30, 113, 15, 113, 24, 113, 9}));
        return null;
    }

    public final LinkedHashMap O0O0o0OoOo0oO0oO0o() {
        LinkedHashMap r0 = new LinkedHashMap();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12104);
        String r1 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{70, -28, 70, -11, 70, -11, 70, -18, 70, -32, 70, -4});
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9956;
        r0.put(r1, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{-19, 78, -19, 79, -19, 72, -19, 64, -19, 27, -19, 77, -19, 31, -19, 24, -19, 74, -19, 21, -19, 22, -19, 21, -19, 71, -19, 69, -19, 22, -19, 77}));
        int r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10446;
        r0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{63, 24, 31, -49, 15, -65, 7, -127, 3, -109}), Build.BRAND);
        int r23 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28688);
        String r24 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r23, new byte[]{-83, 32, 86, -44, 43, 57, 21, -60, 10, -80});
        int r32 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11891;
        r0.put(r24, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, new byte[]{-47, -126, -47, -125, -47, -117, -47, -118, -47, -125, -47, -125}));
        int r25 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4005);
        String r26 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r25, new byte[]{-96, 69, -96, 82, -96, 78, -96, 75, -96, 67, -96, 120, -96, 84, -96, 73});
        int r4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 7075;
        r0.put(r26, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[]{94, 117, 94, 127, 94, 124, 94, 119, 94, 123, 94, 119, 94, 113, 94, 114}));
        int r33 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21803;
        String r27 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r33, new byte[]{0, 49, 0, 59, 0, 49, 0, 63, 0, 56, 0, 50, 0, 56});
        int r42 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4439);
        r0.put(r27, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r42, new byte[]{64, -44, 64, -50, 64, -60, 64, -62, 64, -62}));
        int r34 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10673;
        String r28 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r34, new byte[]{64, -89, -96, 10, -48, 88, 104, 116, -76, 104, 90, 89, -83, 111, -42, -18, -21, 35, 117, -53});
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18644);
        r0.put(r28, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, new byte[]{-19, 36}));
        int r29 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26067;
        r0.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r29, new byte[]{-64, -88, -64, -70, -64, -68}), Build.HARDWARE);
        int r210 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8337);
        String r211 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r210, new byte[]{26, 56, -115, 86, -58, -25, 99, 39, 49, -54, -104, -96, 76, 54, -90, 85, 83, 110, -87, -7, -44, -76});
        int r6 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30634);
        r0.put(r211, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{-40, -91}));
        int r52 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10393;
        String r212 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r52, new byte[]{104, 55, -76, 65, 90, 102, -83, 121, -42, -15, 107, 29, 53, -46, 26, -92, 13, 9, 6, -58, 3, 46});
        int r62 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26509;
        r0.put(r212, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r62, new byte[]{100, -17}));
        int r53 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21028;
        String r213 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r53, new byte[]{25, 53, 25, 61, 25, 36, 25, 34, 25, 60});
        int r54 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1985);
        r0.put(r213, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r54, new byte[]{96, 98}));
        int r214 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29235);
        String r215 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r214, new byte[]{-15, 44, -15, 56, -15, 37, -15, 39, -15, 21, -15, 37, -15, 63, -15, 62});
        int r55 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22619);
        r0.put(r215, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r55, new byte[]{17, 9}));
        int r216 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-3431);
        r0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r216, new byte[]{122, -26, 61, 32, 30, -49, -113, 62, -57, -38, 99, -83}), this.o0OoO0o0Oo0o0o0OoO);
        int r56 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-13617);
        String r217 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r56, new byte[]{48, -11, -104, 35, 76, 68, 38, 122, -109, 86, 73, -27, -92, -78, 82, 17});
        int r57 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6867;
        r0.put(r217, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r57, new byte[]{-65, 84, -65, 90, -65, 83, -65, 68, -65, 94, -65, 89, -65, 87, -65, 109, -65, 73, -65, 74, -65, 96, -65, 71, -65, 74, -65, 76}));
        int r43 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-3363);
        String r218 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r43, new byte[]{-66, -60, -33, 59, -17, -50, 119, -80, 59, -75, 29, -122, -114, -115, 71, 20, 35, -54, -111, -68, -56, -121});
        int r44 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1521);
        r0.put(r218, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r44, new byte[]{104, -68, -76, 22, 90, 71, -83, 124}));
        int r45 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21811);
        String r219 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r45, new byte[]{-42, 105, -42, 107, -42, 96, -42, 97, -42, 104});
        String r46 = Build.MODEL;
        r0.put(r219, r46);
        int r58 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15967);
        r0.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r58, new byte[]{101, -45, 101, -50, 101, -41, 101, -31, 101, -45, 101, -47, 101, -38, 101, -37, 101, -46}), r46);
        int r47 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16594;
        String r220 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r47, new byte[]{23, 108, 11, -30, 5, -90, 2, -105, 1, 23, 0, -41, 0, 46, 0, 67});
        int r59 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23303;
        r0.put(r220, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r59, new byte[]{-49, -116, 103, -104, 51, -97, -103, -113, 76, -111, -90, 22, 83, 91}));
        int r48 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15755);
        String r221 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r48, new byte[]{-114, -67, -57, 20, 99, -36, 49, -67, 24, -103, -116, 21, 70, 79, -93, 66, -47, -6, 104, -88, 52, 19, 26, 110, 13, 107, -122, -4, 67, 35, -95, -58, 80, -75});
        int r510 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-26312);
        r0.put(r221, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r510, new byte[]{110, 0}));
        int r49 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16370;
        String r222 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r49, new byte[]{8, -128, 4, 13, -126, 93, -63, 106, 96, -26, -80, 52, 88, 87, 44, 120, -106, 107, -53, 119});
        int r410 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15642);
        r0.put(r222, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r410, new byte[]{-99, -1, -50, -32, 103, 0, 51, -64, -103, -88, -52, -91, -26, 18, 115, 25, -71, -89, -36, -20, 110, 86, -73, 11, 91, -69, 45, -32, 22, -60, 11, 3, 5, -43, -126, -67, 65, 26, -96, -47, -48, 52, 104, 95, 52, 123, -102, 41, 77, 63, 38, -96, 19, 114, -119, -126, -60, -4, 98, 74, 49, 66, 24, -1, -116, 63, -58, 85, 99, 122, -79, -26, 88, -86, -84, 64, -42, 11, 107, 58, -75, -67, 90, -10, -83, 91, 86, -120, 43, 104, -107, -100, -54, -12, -27, 22}));
        int r223 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16233);
        r0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r223, new byte[]{109, -51, -74, -90, -37, 28, 109, -24, -74, -83, 91, 8, 45, -60}), String.valueOf(Build.VERSION.SDK_INT));
        int r411 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32498);
        String r224 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r411, new byte[]{123, -28, 123, -11, 123, -11, 123, -2, 123, -15, 123, -9, 123, -11, 123, -30, 123, -49, 123, -3, 123, -1, 123, -12, 123, -11});
        int r511 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3851;
        r0.put(r224, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r511, new byte[]{-23, -116}));
        int r225 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29071);
        String r226 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r225, new byte[]{-118, -123, -118, -98, -118, -127, -118, -82, -118, -126, -118, -127, -118, -108, -118, -108, -118, -107});
        int r412 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22064);
        r0.put(r226, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r412, new byte[]{-17, 47}));
        int r413 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16940);
        r0.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r413, new byte[]{-13, 71, -13, 64}), String.valueOf(System.currentTimeMillis() / 1000));
        int r414 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20122);
        String r227 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r414, new byte[]{-101, -20, -101, -18, -101, -57, -101, -6, -101, -22, -101, -7, -101, -10, -101, -4});
        int r415 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 3607;
        r0.put(r227, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r415, new byte[]{35, -85, 35, -79, 35, -69, 35, -67, 35, -67}));
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23854);
        String r13 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{-6, 49, -6, 44, -6, 34});
        int r35 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29557);
        r0.put(r13, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r35, new byte[]{102, 113}));
        if (oO0o0O0O0o0o0oOo0o() == false) goto L5;
        int r228 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2687;
        r0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r228, new byte[]{31, 97, 15, -29, 7, -93, 3, -123, -127, -125, -64, -117, 96, 35, -80, 85, -40, 122, -20, 118}), this.oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O);
        int r229 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18670);
        r0.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r229, new byte[]{117, -121, 117, -107, 117, -123, 117, -109, 117, -108, 117, -65, 117, -127, 117, -125, 117, -125, 117, -123, 117, -109, 117, -109, 117, -65, 117, -117, 117, -123, 117, -103}), this.oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O);
        int r230 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8383;
        r0.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r230, new byte[]{93, 74, 93, 89, 93, 74, 93, 93, 93, 93, 93, 119, 93, 66, 93, 78}), this.oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO);
    L5:
        return r0;
    }

    @Override // com.github.catvod.spider.Bili
    public String categoryContent(String r5, String r6, boolean r7, HashMap<String, String> r8) {
        LinkedHashMap r72 = O0O0o0OoOo0oO0oO0o();
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19733);
        r72.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-126, 113, -126, 115, -126, 102, -126, 119, -126, 117, -126, 125, -126, 96, -126, 107}), r5);
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13953);
        r72.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{-47, 1, -47, 31}), r6);
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24255);
        if (r8.containsKey(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r02, new byte[]{-59, -16, -59, -19, -59, -5, -59, -6, -59, -19})) == false) goto L5;
        int r03 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19198);
        String r62 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r03, new byte[]{87, -121, 87, -101, 87, -122, 87, -128});
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2856;
        r72.put(r62, r8.get(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{66, -51, 66, -48, 66, -58, 66, -57, 66, -48})));
        int r63 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26445);
        r8.remove(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r63, new byte[]{2, 62, 2, 34, 2, 55, 2, 55, 2, 39}));
    L5:
        JSONObject r64 = new JSONObject(r8);
        if (r8.isEmpty() == false) goto L8;
        int r82 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o();
        int r83 = r82 ^ 11183;
        r64 = new JSONObject(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(r83, O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(70, "䍴䌭䍮䍽䍪䍮䌭䌵䌭䌢䌾䌭䌣䌭䍼䍻䍶䍣䍪䍐䍦䍫䌭䌵䌭䌢䌾䌭䌣䌭䍽䍪䍣䍪䍮䍼䍪䍐䍫䍮䍻䍪䌭䌵䌭䌢䌾䌭䌣䌭䍼䍪䍮䍼䍠䍡䍐䍼䍻䍮䍻䍺䍼䌭䌵䌭䌢䌾䌭䍲")));
    L8:
        int r84 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3063;
        r72.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r84, new byte[]{-26, 64, -26, 87, -26, 80, -26, 66, -26, 84, -26, 94, -26, 106, -26, 68, -26, 90, -26, 72, -26, 88, -26, 85, -26, 76}), r64.toString());
        int r85 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 735;
        JSONObject r73 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r85, new byte[]{59, 48, -99, -40, -50, -94, -25, 27, -13, -58, -7, -32, -4, -62, 126, 89, 63, 90, -97, -19, -49, -89, 103, -55, -77, -128, 89, -105, -84, -111, -42, 78, -21, 10, 117, -82, -70, -7, -35, 73, -18, -46, 119, 48, 59, -33, -99, -77, -50, -114, -25, 91, -13, -50, 121, -85, -68, -63, -34, 15, -17, 20, -9, -23, -5, -72, 125, -56, -66, -102, 95, 23, -81, -40, -41, -69, 107, -105, 53, -40, -102, -115, -51, 79, 102, -111, -77, 47, -39, -56, 108, -76, 54, 84}).concat(o0o0oO0o0O0O0OoOo0(r72)), null, o0o0o0oOoO0oOo0OoO()));
        int r86 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21249);
        JSONObject r65 = r73.getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r86, new byte[]{-77, -126, 89, -110, 44, -115, -106, 29}));
        int r87 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-8926);
        JSONArray r66 = r65.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r87, new byte[]{127, 118, 127, 97, 127, 119, 127, 113, 127, 104, 127, 112}));
        ArrayList r74 = new ArrayList();
        int r88 = 0;
    L10:
        if (r88 >= r66.length()) goto L27;
        JSONObject r04 = r66.getJSONObject(r88);
        oO0O0O0O0oOoO0O0Oo r13 = new oO0O0O0O0oOoO0O0Oo();
        int r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23485);
        r13.OoO0oOoO0O0Oo0oO0o(r04.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{-117, -45, -59, -71, -30, -98, -15, 18, 120, -28, -68, 52, -34, 74})));
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13109);
        r13.oO0o0o0O0O0oOoOo0o(r04.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-90, -11, -90, -23, -90, -9, -90, -18, -90, -32})));
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16707;
        r13.o0Oo0o0O0o0o0o0O0o(r04.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r32, new byte[]{6, -93, 3, 15, 1, -57, -128, -82, -64, 4, 96, 85, 48, 122, 24, 97, -116, 89, -58, 118, -29, 115, -15, -20})));
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8750;
        JSONObject r05 = r04.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r33, new byte[]{125, -55, 125, -33, 125, -40, 125, -27, 125, -40, 125, -60, 125, -53}));
        if (r05 == null) goto L14;
        int r34 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25873;
        r13.oO0oO0oOo0oO0oO0Oo(r05.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r34, new byte[]{68, 123, 68, 97, 68, 101, 68, 124, 68, 83, 68, 100, 68, 96, 68, 107, 68, 101, 68, 121})));
    L14:
        r74.add(r13);
        r88 = r88 + 1;
        int r14 = o0O0oO0O0oO0O0o0Oo;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r14, 62, 7, 1, r14) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) != 0) goto L10;
        int r06 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 978286330;
        if (r06 != (-1312249301)) goto L19;
        int r07 = o0O0oO0O0oO0O0o0Oo + 156;
    L22:
        o0O0oO0O0oO0O0o0Oo = r07 & (-2);
        goto L10
    L19:
        if (r06 == 865946797) goto L24;
        if (r06 == 978286330) goto L23;
        r07 = o0O0oO0O0oO0O0o0Oo + 78;
        goto L22
    L23:
        r07 = o0O0oO0O0oO0O0o0Oo + 92;
        goto L22
    L24:
        r07 = ((o0O0oO0O0oO0O0o0Oo + 22) & (-2)) + 248;
        goto L22
    L27:
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r74);
    }

    @Override // com.github.catvod.spider.Bili
    public String detailContent(List<String> r17) {
        StringBuilder r0 = new StringBuilder();
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8863;
        r0.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{31, 97, 31, 124, 31, 127, 31, 122, 31, 126, 31, 54, 31, 32, 31, 33, 31, 96, 31, 112, 31, 106, 31, 44, 31, 103, 31, 109, 31, 107, 31, 111, 31, 123, 31, 113, 31, 119, 31, 115, 31, 51, 31, 127, 31, 112, 31, 115, 31, 62, 31, 96, 31, 116, 31, 113, 31, 58, 31, 98, 31, 126, 31, 115, 31, 94, 31, 7, 31, 92, 31, 79, 31, 79, 31, 3, 31, 92, 31, 75, 31, 64, 31, 83, 31, 76, 31, 76, 31, 26, 31, 87, 31, 66, 31, 71, 31, 74, 31, 87, 31, 85, 31, 101, 31, 84, 31, 88, 31, 2}));
        r0.append(r17.get(0));
        JSONObject r2 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r0.toString(), null, Bili.getHeader()));
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 32428;
        JSONObject r22 = r2.getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, new byte[]{118, 111, -69, 107, 93, -12, 46, -74, -105, 13, 75, -60}));
        oO0O0O0O0oOoO0O0Oo r4 = new oO0O0O0O0oOoO0O0Oo();
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9446);
        r4.OoO0oOoO0O0Oo0oO0o(r22.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r52, new byte[]{19, 12, 19, 27, 19, 28, 19, 15, 19, 20, 19, 20, 19, 38, 19, 17, 19, 19})));
        int r6 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28718);
        r4.oO0o0o0O0O0oOoOo0o(r22.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{-41, 109, -41, 122, -41, 125, -41, 110, -41, 117, -41, 117, -41, 71, -41, 109, -41, 127, -41, 99, -41, 120, -41, 112})));
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6793;
        r4.o0Oo0o0O0o0o0o0O0o(r22.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r7, new byte[]{17, 67, 17, 79, 17, 86, 17, 69, 17, 82})));
        int r72 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7870;
        JSONObject r62 = r22.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r72, new byte[]{84, 26, 42, 95, 21, 106, -118, -47, 69, 34, 34, -45}));
        if (r62 == null) goto L5;
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2474);
        r4.oO0oO0oOo0oO0oO0Oo(r62.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r8, new byte[]{-90, 13, -90, 13, -90, 24, -90, 9})));
    L5:
        int r73 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26618;
        String r63 = r22.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r73, new byte[]{44, -50, 22, 52, 11, 95, -123, -6, 66, -72, -95, 22}));
        int r9 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14125);
        String r82 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r9, new byte[]{-110, -101});
        int r92 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31359);
        r4.o0OoO0o0Oo0o0o0OoO(r63.replace(r82, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r92, new byte[]{89, 95})));
        int r64 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7666;
        String r65 = r22.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r64, new byte[]{-32, 38, -32, 33, -32, 52, -32, 51, -32, 51}));
        if (TextUtils.isEmpty(r65) == false) goto L8;
        int r83 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-6725);
        String r66 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r83, new byte[0]);
    L30:
        r4.o0OoOoOo0O0OoOoOo0(r66);
        int r84 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25027;
        r4.o0O0oO0O0oO0O0o0Oo(r22.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r84, new byte[]{-106, -48, -53, 44, -27, -52, 114, -70, -71, 30, -36, -44, -18, 46, -9, 72})));
        int r85 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-13594);
        ArrayList r67 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.O0O0o0OoOo0oO0oO0o(r22.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r85, new byte[]{-6, -45, -6, -43, -6, -37, -6, -49, -6, -63, -6, -42})), String.class);
        if (r67 == null) goto L38;
        int r86 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 29309;
        String r87 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r86, new byte[]{-95, 86});
        StringBuilder r11 = new StringBuilder();
        Iterator r68 = r67.iterator();
        if (r68.hasNext() == false) goto L37;
    L34:
        r11.append((CharSequence) r68.next());
        if (r68.hasNext() == false) goto L37;
        r11.append(r87);
    L37:
        r4.oO0o0O0oOoOoO0OoOo(r11.toString());
    L38:
        int r88 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16035;
        JSONObject r69 = r22.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r88, new byte[]{-39, 42, -20, -40, 118, 52, -69, 71, -35, -4, 110, -71, -73, 13}));
        if (r69 == null) goto L41;
        int r112 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 28620;
        r4.o0o0o0O0O0OoO0oOo0(r69.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r112, new byte[]{30, -52, -113, 43, 71, -51, 35, -120, 17, -97, -120, -100, -60, 23, 98, 88, 49, 65, 24, -4, -116, 47, 70, 76, 35, 102})));
    L41:
        int r610 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 19299;
        JSONArray r611 = r22.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r610, new byte[]{35, -82, -111, -107, -56, -106, 100, 24, -78, 79}));
        if (r611 != null) goto L44;
        int r612 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21946);
        String r613 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r612, new byte[0]);
    L68:
        r4.o0o0o0OoOo0o0oO0oO(r613);
        int r93 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24706);
        JSONArray r23 = r22.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r93, new byte[]{-85, 112, 85, -6, -86, -84, 85, 17, -86, -34, 85, 60, -86, -55, -43, 37}));
        int r94 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3162;
        String r614 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r94, new byte[0]);
        ArrayList r95 = new ArrayList();
        int r113 = 0;
    L70:
        if (r113 >= r23.length()) goto L78;
        JSONObject r12 = r23.getJSONObject(r113);
        StringBuilder r13 = new StringBuilder();
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26788;
        r13.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r15, new byte[]{57, -120, 57, -97, 57, -128, 57, -115, 57, -44}));
        int r152 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-203);
        r13.append(r12.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r152, new byte[]{115, 54, 115, 62, 115, 51})));
        int r153 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20535);
        r13.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r153, new byte[]{4, 88, -126, 90, 65, 111, -96, -48, -48, 46, 104, 71, 52, 44}));
        int r14 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7271);
        r13.append(r12.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r14, new byte[]{45, -24, 45, -4, 45, -48, 45, -25, 45, -19})));
        int r154 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21346);
        r13.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r154, new byte[]{-46, -16, -23, 8, -12, -36, -6, 62, -3, 16}));
        int r142 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4392;
        r13.append(r12.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r142, new byte[]{88, -11, 88, -1, 88, -14})));
        String r132 = r13.toString();
        if (r113 != 0) goto L74;
        r614 = r132;
    L74:
        int r155 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24427;
        String r143 = r12.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r155, new byte[]{-95, -84, -48, -121, 104, 24, -76, 76, -38, 66, -19, 122, 118, -18, 59, 55, -99, -51, 78, -75}));
        int r156 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17417);
        String r16 = r12.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r156, new byte[]{-77, 126, -77, 125, -77, 120, -77, 123, -77, 121}));
        if (TextUtils.isEmpty(r16) == true) goto L77;
        StringBuilder r122 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r143);
        O0OoO0OoOoOo0oO0oO.o0OoOo0O0o0OoOoOoO(new byte[]{87, 101}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6873), r122, r16);
        r143 = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-106, 111}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12906, r122);
    L77:
        StringBuilder r18 = new StringBuilder();
        r18.append(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oOoO0O0O0o0oOoOoO0(r143));
        int r144 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9041;
        r18.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r144, new byte[]{-104, -81}));
        r18.append(r132);
        r95.add(r18.toString());
        r113 = r113 + 1;
        goto L70
    L78:
        StringBuilder r19 = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{50, 44, -103, 86, -52, -27, -26, 56, -13, 87, 121, -88, 60, -26, 30, 75, 15, 83, -121, -23, 67, -91, 33, -56, 16, -111, 8, 16, -124, 80, -62, 119, 97, 109, -80, -18, 88, 47, -84, 72, 86, 62, 43, 107, -107, -21, -54, -81, 101, 78, 50, -64, -103, 63, -52, -49, -26, 121, -13, 91, -7, -7, 124, -85, -66, 28, -33, 87, -17, -21, 119, -29, 59, -111, 29, -106, 14, -101, -121, 83, -61, -50, -31, -77, -16, -114, 120, 14, -68, 78, -34, 111, -17, 98, 119, -72}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11968), r19, r614);
        JSONObject r24 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-53, -55, 101, -122, -78, -107, -39, 64, 108, -113, -74, 109, -37, 24, 109, -79, 54, -83, 27, 11, -115, -60, -58, -68, 99, 30, -79, -117, 88, -21, 44, 75, 22, 80, 11, 117, 5, -5, -126, -89, -63, 15, 96, -116, 48, 108, -104, 28, -52, 34, -26, 51, 115, 35, 57, -28, 28, -82, -114, 21, -57, 66, -29, -13, -15, -15, 120, -41}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15824), r19), null, Bili.getHeader()));
        int r110 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13369);
        JSONObject r02 = r24.getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r110, new byte[]{-72, 111, -36, 107, 110, 116, 55, 118, -101, -19, -51, -76}));
        int r25 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16950);
        JSONArray r03 = r02.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r25, new byte[]{-114, 30, 71, 67, 35, -21, 17, -67, -120, -119, 68, 1, 34, 77, -111, 67, 72, -24, 36, 40, 18, 81, 9, 124, -124, -23, -62, 48, -31, 81}));
        ArrayList r111 = new ArrayList();
        ArrayList r26 = new ArrayList();
        o0o0o0OoOo0o0oO0oO = new JSONObject();
        int r3 = 0;
    L80:
        if (r3 >= r03.length()) goto L87;
        JSONObject r53 = r03.getJSONObject(r3);
        int r89 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30984);
        String r615 = r53.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r89, new byte[]{-118, 66, -118, 66, -118, 87, -118, 70, -118, 80, -118, 74, -118, 80, -118, 85, -118, 71, -118, 64, -118, 66}));
        r111.add(r615);
        JSONObject r810 = o0o0o0OoOo0o0oO0oO;
        int r114 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2808);
        r810.put(r615, r53.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r114, new byte[]{104, 53, -76, 87, -38, 112, -19, 100, -10, -19, -5, 54, 125, -40})));
        int r54 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9072);
        String r55 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r54, new byte[]{0, -39});
        StringBuilder r616 = new StringBuilder();
        Iterator r811 = r95.iterator();
        if (r811.hasNext() == false) goto L86;
    L83:
        r616.append((CharSequence) r811.next());
        if (r811.hasNext() == false) goto L86;
        r616.append(r55);
    L86:
        r26.add(r616.toString());
        r3 = r3 + 1;
        goto L80
    L87:
        int r04 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-139);
        String r05 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r04, new byte[]{-23, 124, -23, 125, -23, 126});
        StringBuilder r32 = new StringBuilder();
        Iterator r115 = r111.iterator();
        if (r115.hasNext() == false) goto L92;
    L89:
        r32.append((CharSequence) r115.next());
        if (r115.hasNext() == false) goto L92;
        r32.append(r05);
    L92:
        r4.oO0OoOoO0o0Oo0Oo0o(r32.toString());
        int r06 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26512);
        String r07 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r06, new byte[]{-98, -8, -98, -8, -98, -8});
        StringBuilder r116 = new StringBuilder();
        Iterator r27 = r26.iterator();
        if (r27.hasNext() == false) goto L97;
    L94:
        r116.append((CharSequence) r27.next());
        if (r27.hasNext() == false) goto L97;
        r116.append(r07);
    L97:
        r4.O0oOoO0O0Oo0OoOo0o(r116.toString());
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(r4);
    L44:
        ArrayList r117 = new ArrayList();
        int r123 = 0;
    L46:
        if (r123 >= r611.length()) goto L62;
        JSONObject r133 = r611.getJSONObject(r123);
        int r157 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3191;
        if (r133.has(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r157, new byte[]{-108, 108, 74, 96, -91, 109, 82, -27})) == false) goto L51;
        int r158 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24350;
        r117.add(r133.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r158, new byte[]{122, 82, 122, 93, 122, 81, 122, 89})));
    L51:
        r123 = r123 + 1;
        if ((((o0O0oO0O0oO0O0o0Oo + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) != 0) goto L46;
        switch((782630555 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1268638101: goto L61;
            case -1149828759: goto L60;
            case 782630555: goto L59;
            case 1742110893: goto L58;
            case 1843864766: goto L57;
            default: goto L55;
        };
    L55:
        int r134 = o0O0oO0O0oO0O0o0Oo + 30;
    L56:
        o0O0oO0O0oO0O0o0Oo = r134 & (-2);
        goto L46
    L57:
        r134 = ((o0O0oO0O0oO0O0o0Oo + 138) & (-2)) + 216;
        goto L56
    L58:
        r134 = ((o0O0oO0O0oO0O0o0Oo + 206) & (-2)) + 188;
        goto L56
    L59:
        r134 = o0O0oO0O0oO0O0o0Oo + 160;
        goto L56
    L60:
        r134 = ((o0O0oO0O0oO0O0o0Oo + 36) & (-2)) + 230;
        goto L56
    L61:
        r134 = o0O0oO0O0oO0O0o0Oo + 58;
        goto L56
    L62:
        int r96 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7985);
        String r617 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r96, new byte[]{-104, -67});
        StringBuilder r97 = new StringBuilder();
        Iterator r118 = r117.iterator();
        if (r118.hasNext() == false) goto L67;
    L64:
        r97.append((CharSequence) r118.next());
        if (r118.hasNext() == false) goto L67;
        r97.append(r617);
    L67:
        r613 = r97.toString();
        goto L68
    L8:
        int r812 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26123);
        String[] r618 = r65.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r812, new byte[]{35, 92}));
        ArrayList r813 = new ArrayList();
        int r119 = r618.length;
        int r124 = 0;
    L9:
        if (r124 >= r119) goto L24;
        String r135 = r618[r124];
        int r145 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25604);
        if (r135.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r145, new byte[]{96, 2})) == true) goto L22;
        int r146 = o0O0oO0O0oO0O0o0Oo;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r146, 122, 7, 1, r146) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) != 0) goto L23;
        switch(((-1014632655) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1664435850: goto L21;
            case -1014632655: goto L20;
            case 1051986539: goto L19;
            case 1103701826: goto L18;
            default: goto L16;
        };
    L16:
        int r136 = o0O0oO0O0oO0O0o0Oo + 52;
    L17:
        o0O0oO0O0oO0O0o0Oo = r136 & (-2);
        goto L23
    L18:
        r136 = o0O0oO0O0oO0O0o0Oo + 128;
        goto L17
    L19:
        r136 = ((o0O0oO0O0oO0O0o0Oo + 176) & (-2)) + 224;
        goto L17
    L20:
        r136 = o0O0oO0O0oO0O0o0Oo + 96;
        goto L17
    L21:
        r136 = o0O0oO0O0oO0O0o0Oo + 200;
    L23:
        r124 = r124 + 1;
        goto L9
    L22:
        int r159 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30413);
        r813.add(r135.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r159, new byte[]{-10, -89}), 2)[1]);
        goto L23
    L24:
        int r1110 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3284;
        String r619 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1110, new byte[]{-67, 126});
        StringBuilder r1111 = new StringBuilder();
        Iterator r814 = r813.iterator();
        if (r814.hasNext() == false) goto L29;
    L26:
        r1111.append((CharSequence) r814.next());
        if (r814.hasNext() == false) goto L29;
        r1111.append(r619);
    L29:
        r66 = r1111.toString();
        goto L30
    }

    @Override // com.github.catvod.spider.Bili
    public String homeContent(boolean r2) {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-28336);
        return com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{-41, -84, -41, -121, -41, -126, -41, -121, -41, -73, -41, -99})));
    }

    @Override // com.github.catvod.spider.Bili
    public String homeVideoContent() {
        LinkedHashMap r0 = O0O0o0OoOo0oO0oO0o();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4784);
        String r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-79, 43, -79, 61, -79, 58, -79, 54, -79, 2, -79, 53, -79, 59});
        int r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-31740);
        r0.put(r1, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{-36, -121, 110, 108, 55, 21}));
        int r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22806;
        JSONObject r13 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{108, 80, 108, 76, 108, 76, 108, 72, 108, 75, 108, 2, 108, 23, 108, 23, 108, 89, 108, 72, 108, 81, 108, 22, 108, 75, 108, 86, 108, 85, 108, 8, 108, 13, 108, 9, 108, 14, 108, 22, 108, 89, 108, 81, 108, 75, 108, 93, 108, 93, 108, 22, 108, 76, 108, 78, 108, 23, 108, 64, 108, 23, 108, 76, 108, 78, 108, 23, 108, 85, 108, 87, 108, 92, 108, 72, 108, 89, 108, 95, 108, 93, 108, 103, 108, 78, 108, 10, 108, 7}).concat(o0o0oO0o0O0O0OoOo0(r0)), null, o0o0o0oOoO0oOo0OoO()));
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24239);
        JSONArray r14 = r13.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r32, new byte[]{27, 88, -115, -1, 70, -69, -93, 6}));
        int r22 = 0;
        JSONObject r15 = r14.getJSONObject(0);
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31972;
        JSONArray r02 = r15.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r33, new byte[]{63, 95, -97, -4, -49, -70, 103, -122}));
        ArrayList r16 = new ArrayList();
    L4:
        if (r22 >= r02.length()) goto L10;
        JSONObject r34 = r02.getJSONObject(r22);
        oO0O0O0O0oOoO0O0Oo r4 = new oO0O0O0O0oOoO0O0Oo();
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23497);
        r4.OoO0oOoO0O0Oo0oO0o(r34.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{54, -33, 54, -56, 54, -49, 54, -36, 54, -57, 54, -57, 54, -11, 54, -62, 54, -64})));
        int r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11217);
        r4.oO0o0o0O0O0oOoOo0o(r34.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{108, 111, 108, 114, 108, 111, 108, 119, 108, 126})));
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10806;
        r4.o0Oo0o0O0o0o0o0O0o(r34.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[]{95, -99, 95, -111, 95, -120, 95, -101, 95, -116})));
        int r53 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22498;
        JSONObject r35 = r34.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r53, new byte[]{-112, -16, -112, -6, -112, -21, -112, -62, -112, -1, -112, -21}));
        if (r35 == null) goto L8;
        int r54 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5001;
        r4.oO0oO0oOo0oO0oO0Oo(r35.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r54, new byte[]{24, 91, 24, 92, 24, 86, 24, 87, 24, 74, 24, 109, 24, 65, 24, 90, 24, 93, 24, 69})));
    L8:
        r16.add(r4);
        r22 = r22 + 1;
        goto L4
    L10:
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r16);
    }

    @Override // com.github.catvod.spider.Bili
    public void init(Context r11, String r12) {
        super.init(r11, r12);
        byte[] r0 = {45, 8, 45, 3, 45, 6, 45, 3, 45, 19, 45, 25, 45, 53, 45, 11, 45, 31, 45, 30, 45, 2};
        switch((1126469812 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1847538244: goto L10;
            case -1807516180: goto L9;
            case -659220892: goto L8;
            case 1126469812: goto L7;
            case 1897011862: goto L6;
            default: goto L4;
        };
    L4:
        int r1 = o0O0oO0O0oO0O0o0Oo + 64;
    L5:
        o0O0oO0O0oO0O0o0Oo = r1 & (-2);
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24139);
        switch((2025635077 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -520031792: goto L19;
            case -410551002: goto L18;
            case -303073533: goto L17;
            case 1311386701: goto L16;
            case 2025635077: goto L15;
            default: goto L13;
        };
    L13:
        int r2 = o0O0oO0O0oO0O0o0Oo + 62;
    L14:
        o0O0oO0O0oO0O0o0Oo = r2 & (-2);
        String r02 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r13, r0);
        int r14 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1240461912;
        if (r14 != 1240461912) goto L23;
        int r15 = o0O0oO0O0oO0O0o0Oo + 202;
    L25:
        o0O0oO0O0oO0O0o0Oo = r15 & (-2);
        o0OoO0oO0oOoO0O0oO r03 = (o0OoO0oO0oOoO0O0oO) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0OoO0O0oO0o0oOo(r02, o0OoO0oO0oOoO0O0oO.class);
        this.oO0O0O0O0oOoO0O0Oo = r03;
        if (r03 != null) goto L32;
        this.oO0O0O0O0oOoO0O0Oo = new o0OoO0oO0oOoO0O0oO(0);
    L32:
        switch(((-1021397938) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1354410620: goto L38;
            case -1021397938: goto L37;
            case 53996480: goto L36;
            case 375085198: goto L35;
            default: goto L33;
        };
    L33:
        int r04 = o0O0oO0O0oO0O0o0Oo + 82;
    L34:
        o0O0oO0O0oO0O0o0Oo = r04 & (-2);
        switch(((-259253940) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -259253940: goto L47;
            case -100336361: goto L45;
            case 43704492: goto L44;
            case 396625915: goto L43;
            default: goto L41;
        };
    L41:
        int r05 = o0O0oO0O0oO0O0o0Oo + 200;
    L42:
        o0O0oO0O0oO0O0o0Oo = r05 & (-2);
        if (TextUtils.isEmpty(this.oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO) == true) goto L112;
        String r06 = this.oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO;
        byte[] r5 = {-80, -102, -80, -102, -80, -103, -80, -14, -80, -17, -80, -5, -80, -125, -80, -17, -80, -124, -80, -97, -80, -71, -80, -15, -80, -9, -80, -65};
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1049792830;
        if (r6 == (-2008275134)) goto L59;
        if (r6 != 1049792830) goto L54;
        int r62 = o0O0oO0O0oO0O0o0Oo + 96;
    L56:
        o0O0oO0O0oO0O0o0Oo = r62 & (-2);
        int r63 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14129);
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2053521088;
        if (r7 != (-1673364630)) goto L63;
        int r72 = o0O0oO0O0oO0O0o0Oo + 2;
    L66:
        o0O0oO0O0oO0O0o0Oo = r72 & (-2);
        String r52 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r63, r5);
        switch(((-350668213) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -795995392: goto L77;
            case -350668213: goto L76;
            case -25886266: goto L75;
            case 1482783094: goto L74;
            default: goto L72;
        };
    L72:
        int r64 = o0O0oO0O0oO0O0o0Oo + 126;
    L73:
        o0O0oO0O0oO0O0o0Oo = r64 & (-2);
        if (r06.matches(r52) == false) goto L112;
        String r07 = this.oO0O0O0O0oOoO0O0Oo.oOo0Oo0oO0Oo0O0Oo0;
        switch((1543015951 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1451050603: goto L87;
            case 389261255: goto L86;
            case 1543015951: goto L85;
            case 1955752979: goto L84;
            default: goto L82;
        };
    L82:
        int r53 = o0O0oO0O0oO0O0o0Oo + 102;
    L83:
        o0O0oO0O0oO0O0o0Oo = r53 & (-2);
        if (TextUtils.isEmpty(r07) == true) goto L112;
        String r08 = this.oO0O0O0O0oOoO0O0Oo.oOo0Oo0oO0Oo0O0Oo0;
        byte[] r54 = {14, 41, 14, 67, 14, 93, 14, 72, 14, 23, 14, 90, 14, 18, 14, 40, 14, 1, 14, 72, 14, 74, 14, 4};
        switch(((-409403394) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -409403394: goto L97;
            case 348443117: goto L96;
            case 950397959: goto L95;
            case 1475244539: goto L94;
            default: goto L92;
        };
    L92:
        int r65 = o0O0oO0O0oO0O0o0Oo + 122;
    L93:
        o0O0oO0O0oO0O0o0Oo = r65 & (-2);
        int r66 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17191;
        int r73 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1719329455);
        if (r73 != (-1719329455)) goto L101;
        int r74 = o0O0oO0O0oO0O0o0Oo + 58;
    L105:
        o0O0oO0O0oO0O0o0Oo = r74 & (-2);
        if (r08.matches(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r66, r54)) == false) goto L112;
    L129:
        int r16 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22481);
        ActivityManager r112 = (ActivityManager) r11.getSystemService(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r16, new byte[]{10, -51, 10, -50, 10, -38, 10, -58, 10, -34, 10, -64, 10, -34, 10, -46}));
        if (r112 == null) goto L133;
        ActivityManager.MemoryInfo r09 = new ActivityManager.MemoryInfo();
        r112.getMemoryInfo(r09);
        this.o0OoO0o0Oo0o0o0OoO = String.valueOf(r09.totalMem / 1048576);
    L133:
        if (oO0o0O0O0o0o0oOo0o() == false) goto L135;
        return;
    L135:
        switch(((-967766281) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -967766281: goto L142;
            case -158714778: goto L141;
            case 177689428: goto L140;
            case 1469334278: goto L139;
            case 1755032273: goto L138;
            default: goto L136;
        };
    L136:
        int r113 = o0O0oO0O0oO0O0o0Oo + 124;
    L137:
        o0O0oO0O0oO0O0o0Oo = r113 & (-2);
        switch((113709589 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1872906842: goto L150;
            case -1439894130: goto L149;
            case 113709589: goto L148;
            case 2022485825: goto L147;
            default: goto L145;
        };
    L145:
        int r114 = o0O0oO0O0oO0O0o0Oo + 2;
    L146:
        o0O0oO0O0oO0O0o0Oo = r114 & (-2);
        LinkedHashMap r115 = O0O0o0OoOo0oO0oO0o();
        int r17 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 14240;
        r115.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r17, new byte[]{116, 126, 116, 104, 116, 104, 116, 118, 116, 124}), this.oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO);
        int r18 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-28727);
        r115.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r18, new byte[]{-31, 112, -31, 96, -31, 110, -31, 98}), this.oO0O0O0O0oOoO0O0Oo.oOo0Oo0oO0Oo0O0Oo0);
        int r010 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14541);
        O0o0oOoOo0oOoO0o0O r116 = O0O0o0OoOo0oO0oO0o.O0O0o0Oo0oOoO0oOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r010, new byte[]{71, 73, 71, 85, 71, 85, 71, 81, 71, 82, 71, 27, 71, 14, 71, 14, 71, 64, 71, 81, 71, 72, 71, 15, 71, 82, 71, 79, 71, 76, 71, 17, 71, 20, 71, 16, 71, 23, 71, 15, 71, 64, 71, 72, 71, 82, 71, 68, 71, 68, 71, 15, 71, 85, 71, 87, 71, 14, 71, 89, 71, 14, 71, 85, 71, 87, 71, 14, 71, 70, 71, 84, 71, 68, 71, 82, 71, 85, 71, 14, 71, 69, 71, 84, 71, 76, 71, 76, 71, 88, 71, 126, 71, 77, 71, 78, 71, 70, 71, 72, 71, 79}), o0o0oO0o0O0O0OoOo0(r115), o0o0o0oOoO0oOo0OoO());
        int r011 = r116.o0OoO0oO0oOoO0O0oO;
        if (r011 != 200) goto L169;
        JSONObject r012 = new JSONObject(r116.o0OoO0oO0oOoO0O0oO());
        int r19 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9866;
        if (r012.optInt(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r19, new byte[]{43, 56, 43, 52, 43, 63, 43, 62}), -1) != 0) goto L167;
        int r110 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25771;
        JSONObject r117 = r012.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r110, new byte[]{49, -43, 49, -47, 49, -57, 49, -45}));
        if (r117 == null) goto L165;
        int r013 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16538;
        if (r117.optLong(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r013, new byte[]{-33, 95, 111, -23, 55, -85, 27, -108, -115, -121, 70, -90, -93, 21, -47, -38}), 0) <= 0) goto L165;
        int r111 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17309;
        if (r117.isNull(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r111, new byte[]{89, -39, 44, -65, 22, 13, -117, 82, -59, -24, 98, -66, -79, 57, 88, -40, 44, 60, 22, 85})) == true) goto L165;
        int r014 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 10647;
        if (TextUtils.isEmpty(r117.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r014, new byte[]{4, 118, 4, 117, 4, 118, 4, 113, 4, 96, 4, 97, 4, 78, 4, 123, 4, 122, 4, 103}))) == true) goto L165;
        o0OoO0oO0oOoO0O0oO r015 = this.oO0O0O0O0oOoO0O0Oo;
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18544);
        r015.O0OoO0OoOoOo0oO0oO = r117.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{107, 75, 107, 88, 107, 75, 107, 92, 107, 92, 107, 118, 107, 67, 107, 79}));
        o0OoO0oO0oOoO0O0oO r016 = this.oO0O0O0O0oOoO0O0Oo;
        int r23 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 529;
        r016.O0o0oOoOo0oOoO0o0O = r117.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r23, new byte[]{35, -89, 35, -92, 35, -89, 35, -96, 35, -79, 35, -80, 35, -97, 35, -86, 35, -85, 35, -74}));
        int r122 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 18150;
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.o0OoOoOo0o0OoOo0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r122, new byte[]{-109, -107, -109, -98, -109, -101, -109, -98, -109, -114, -109, -124, -109, -88, -109, -106, -109, -126, -109, -125, -109, -97}), this.oO0O0O0O0oOoO0O0Oo);
        return;
    L165:
        int r118 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19878);
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r118, new byte[]{-32, -32, -32, -53, -32, -50, -32, -53, -32, -5, -32, -47, -32, -104, -32, -126, -32, -59, -32, -41, -32, -57, -32, -47, -32, -42, -32, -126, -32, -50, -32, -51, -32, -59, -32, -53, -32, -52, -32, -126, -32, -49, -32, -53, -32, -47, -32, -47, -32, -53, -32, -52, -32, -59, -32, -126, -32, -44, -32, -61, -32, -50, -32, -53, -32, -58, -32, -126, -32, -59, -32, -41, -32, -57, -32, -47, -32, -42, -32, -3, -32, -53, -32, -58, -32, -115, -32, -61, -32, -63, -32, -63, -32, -57, -32, -47, -32, -47, -32, -3, -32, -55, -32, -57, -32, -37}));
        return;
    L167:
        int r123 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 30196;
        String r119 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r123, new byte[]{-98, -114, -98, -92, -98, -94, -98, -90, -98, -111, -98, -70, -98, -16, -98, -21, -98, -93, -98, -80, -98, -93, -98, -76, -98, -76, -98, -31, -98, -82, -98, -84, -98, -69, -98, -76, -98, -80, -98, -1, -98, -66, -98, -72, -98, -77, -98, -73, -98, -79, -98, -79, -98, -6, -98, -9, -98, -77, -98, -66, -98, -74, -98, -74, -98, -47});
        int r124 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15161;
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO(r012.optInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r124, new byte[]{65, -15, 32, -90, 16, 0, 8, 87}), -1), r119);
        return;
    L169:
        StringBuilder r1110 = new StringBuilder();
        com.github.catvod.spider.merge.O0O0OoO0o0O0Oo0OoO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(O0OoO0OoOoOo0oO0oO.o0Oo0o0O0o0o0o0O0o(new byte[]{-80, 96, -80, 75, -80, 78, -80, 75, -80, 123, -80, 81, -80, 24, -80, 2, -80, 69, -80, 87, -80, 71, -80, 81, -80, 86, -80, 2, -80, 78, -80, 77, -80, 69, -80, 75, -80, 76, -80, 2, -80, 106, -80, 118, -80, 118, -80, 114, -80, 2}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 15305, r1110, r011));
        return;
    L147:
        r114 = ((o0O0oO0O0oO0O0o0Oo + 32) & (-2)) + 60;
        goto L146
    L148:
        r114 = o0O0oO0O0oO0O0o0Oo + 228;
        goto L146
    L149:
        r114 = ((o0O0oO0O0oO0O0o0Oo + 214) & (-2)) + 176;
        goto L146
    L150:
        r114 = ((o0O0oO0O0oO0O0o0Oo + 156) & (-2)) + 180;
        goto L146
    L138:
        r113 = ((o0O0oO0O0oO0O0o0Oo + 226) & (-2)) + 168;
        goto L137
    L139:
        r113 = ((o0O0oO0O0oO0O0o0Oo + 64) & (-2)) + 248;
        goto L137
    L140:
        r113 = o0O0oO0O0oO0O0o0Oo + 132;
        goto L137
    L141:
        r113 = o0O0oO0O0oO0O0o0Oo + 116;
        goto L137
    L142:
        r113 = o0O0oO0O0oO0O0o0Oo + 192;
        goto L137
    L101:
        if (r73 != (-919210041)) goto L103;
        r74 = o0O0oO0O0oO0O0o0Oo + 194;
        goto L105
    L103:
        if (r73 == 1914089937) goto L106;
        r74 = o0O0oO0O0oO0O0o0Oo + 18;
        goto L105
    L106:
        r74 = ((o0O0oO0O0oO0O0o0Oo + 152) & (-2)) + 216;
        goto L105
    L94:
        r65 = o0O0oO0O0oO0O0o0Oo + 26;
        goto L93
    L95:
        r65 = ((o0O0oO0O0oO0O0o0Oo + 96) & (-2)) + 128;
        goto L93
    L96:
        r65 = o0O0oO0O0oO0O0o0Oo + 100;
        goto L93
    L97:
        r65 = o0O0oO0O0oO0O0o0Oo + 70;
        goto L93
    L84:
        r53 = o0O0oO0O0oO0O0o0Oo + 96;
        goto L83
    L85:
        r53 = o0O0oO0O0oO0O0o0Oo + 242;
        goto L83
    L86:
        r53 = ((o0O0oO0O0oO0O0o0Oo + 88) & (-2)) + 156;
        goto L83
    L87:
        r53 = o0O0oO0O0oO0O0o0Oo + 218;
        goto L83
    L74:
        r64 = o0O0oO0O0oO0O0o0Oo + 218;
        goto L73
    L75:
        r64 = ((o0O0oO0O0oO0O0o0Oo + 142) & (-2)) + 138;
        goto L73
    L76:
        r64 = o0O0oO0O0oO0O0o0Oo + 228;
        goto L73
    L77:
        r64 = ((o0O0oO0O0oO0O0o0Oo + 212) & (-2)) + 212;
        goto L73
    L63:
        if (r7 == (-504683464)) goto L68;
        if (r7 == 2053521088) goto L67;
        r72 = o0O0oO0O0oO0O0o0Oo + 232;
        goto L66
    L67:
        r72 = o0O0oO0O0oO0O0o0Oo + 144;
        goto L66
    L68:
        r72 = o0O0oO0O0oO0O0o0Oo + 190;
        goto L66
    L54:
        if (r6 == 1242866072) goto L57;
        r62 = o0O0oO0O0oO0O0o0Oo + 50;
        goto L56
    L57:
        r62 = ((o0O0oO0O0oO0O0o0Oo + 196) & (-2)) + 236;
        goto L56
    L59:
        r62 = ((o0O0oO0O0oO0O0o0Oo + 54) & (-2)) + 88;
    L112:
        switch(((-5436139) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1914557010: goto L118;
            case -5436139: goto L117;
            case 245324704: goto L116;
            case 1663070463: goto L115;
            default: goto L113;
        };
    L113:
        int r017 = o0O0oO0O0oO0O0o0Oo + 66;
    L114:
        o0O0oO0O0oO0O0o0Oo = r017 & (-2);
        String r018 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0oOo0OoOo0o0o0o0o());
        o0OoO0oO0oOoO0O0oO r55 = this.oO0O0O0O0oOoO0O0Oo;
        StringBuilder r67 = new StringBuilder();
        switch(((-67973611) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1197084141: goto L127;
            case -1169876781: goto L126;
            case -1014378423: goto L125;
            case -67973611: goto L124;
            case 2031481625: goto L123;
            default: goto L121;
        };
    L121:
        int r75 = o0O0oO0O0oO0O0o0Oo + 82;
    L122:
        o0O0oO0O0oO0O0o0Oo = r75 & (-2);
        int r76 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 21701;
        r67.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r76, new byte[]{-57, -88, -57, -88}));
        r67.append(r018.charAt(2));
        r67.append(r018.charAt(12));
        r67.append(r018.charAt(22));
        r67.append(r018);
        r55.o0OoO0oO0oOoO0O0oO = r67.toString().toUpperCase(Locale.ROOT);
        o0OoO0oO0oOoO0O0oO r019 = this.oO0O0O0O0oOoO0O0Oo;
        r019.oOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(UUID.randomUUID().toString());
        o0OoO0oO0oOoO0O0oO r020 = this.oO0O0O0O0oOoO0O0Oo;
        int r68 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18045;
        r020.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r68, new byte[0]);
        o0OoO0oO0oOoO0O0oO r021 = this.oO0O0O0O0oOoO0O0Oo;
        int r56 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19634);
        r021.O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r56, new byte[0]);
        int r120 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30415);
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.o0OoOoOo0o0OoOo0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r120, new byte[]{13, -35, 13, -42, 13, -45, 13, -42, 13, -58, 13, -52, 13, -32, 13, -34, 13, -54, 13, -53, 13, -41}), this.oO0O0O0O0oOoO0O0Oo);
        goto L129
    L123:
        r75 = ((o0O0oO0O0oO0O0o0Oo + 116) & (-2)) + 74;
        goto L122
    L124:
        r75 = o0O0oO0O0oO0O0o0Oo + 64;
        goto L122
    L125:
        r75 = ((o0O0oO0O0oO0O0o0Oo + 178) & (-2)) + 220;
        goto L122
    L126:
        r75 = ((o0O0oO0O0oO0O0o0Oo + 46) & (-2)) + 186;
        goto L122
    L127:
        r75 = o0O0oO0O0oO0O0o0Oo + 182;
        goto L122
    L115:
        r017 = o0O0oO0O0oO0O0o0Oo + 202;
        goto L114
    L116:
        r017 = o0O0oO0O0oO0O0o0Oo + 8;
        goto L114
    L117:
        r017 = o0O0oO0O0oO0O0o0Oo + 60;
        goto L114
    L118:
        r017 = ((o0O0oO0O0oO0O0o0Oo + 178) & (-2)) + 74;
        goto L114
    L43:
        r05 = o0O0oO0O0oO0O0o0Oo + 188;
        goto L42
    L44:
        r05 = ((o0O0oO0O0oO0O0o0Oo + 24) & (-2)) + 40;
        goto L42
    L45:
        int r022 = (o0O0oO0O0oO0O0o0Oo + 194) & (-2);
    L46:
        r05 = r022 + 162;
        goto L42
    L47:
        r022 = o0O0oO0O0oO0O0o0Oo;
        goto L46
    L35:
        r04 = ((o0O0oO0O0oO0O0o0Oo + 230) & (-2)) + 192;
        goto L34
    L36:
        r04 = o0O0oO0O0oO0O0o0Oo + 60;
        goto L34
    L37:
        r04 = o0O0oO0O0oO0O0o0Oo + 212;
        goto L34
    L38:
        r04 = ((o0O0oO0O0oO0O0o0Oo + 82) & (-2)) + 80;
        goto L34
    L23:
        if (r14 == 2109756594) goto L26;
        r15 = o0O0oO0O0oO0O0o0Oo + 180;
        goto L25
    L26:
        r15 = o0O0oO0O0oO0O0o0Oo + 110;
        goto L25
    L15:
        r2 = o0O0oO0O0oO0O0o0Oo + 178;
        goto L14
    L16:
        r2 = o0O0oO0O0oO0O0o0Oo + 92;
        goto L14
    L17:
        r2 = o0O0oO0O0oO0O0o0Oo + 228;
        goto L14
    L18:
        r2 = o0O0oO0O0oO0O0o0Oo + 154;
        goto L14
    L19:
        r2 = ((o0O0oO0O0oO0O0o0Oo + 160) & (-2)) + 142;
        goto L14
    L6:
        r1 = ((o0O0oO0O0oO0O0o0Oo + 192) & (-2)) + 214;
        goto L5
    L7:
        r1 = o0O0oO0O0oO0O0o0Oo + 82;
        goto L5
    L8:
        r1 = o0O0oO0O0oO0O0o0Oo + 148;
        goto L5
    L9:
        r1 = o0O0oO0O0oO0O0o0Oo + 230;
        goto L5
    L10:
        r1 = o0O0oO0O0oO0O0o0Oo + 250;
        goto L5
    }

    public final LinkedHashMap o0o0o0oOoO0oOo0OoO() {
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5904), new byte[]{-98, -16, -49, 33, 103, -52, -77, -90, -39, -57, 108, -76, -74, 29, 91, 88, 45, -16, 22, -69}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28235, new byte[]{-31, 70, -31, 100, -31, 113, -31, 98, -31, 103, -31, 103, -31, 106, -31, 36, -31, 62, -31, 37, -31, 59, -31, 43, -31, 73, -31, 98, -31, 103, -31, 98, -31, 95, -31, 93, -31, 36, -31, 58, -31, 37, -31, 51, -31, 37, -31, 50, -31, 43, -31, 100, -31, 120, -31, 36, -31, 106, -31, 101, -31, 111, -31, 121, -31, 100, -31, 98, -31, 111, -31, 43, -31, 102, -31, 100, -31, 111, -31, 110, -31, 103, -31, 36}) + Build.MODEL + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7772, new byte[]{-91, -109, -91, -33, -91, -34, -91, -46, -91, -34, -91, -23, -91, -44, -91, -60, -91, -53, -91, -107, -91, -40, -91, -42, -91, -37, -91, -52, -91, -46, -91, -43, -91, -57, -91, -3, -91, -43, -91, -42, -91, -8, -91, -33, -91, -42, -91, -48, -91, -117, -91, -56, -91, -36, -91, -63, -91, -61, -91, -54, -91, -126}) + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11424, new byte[]{111, 27, 111, 27, 111, 16, 111, 16, 111, 30, 111, 31}) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1080, new byte[]{95, 13, 47, -11, -105, -93, 75, -124, -91, -100, -46, -105, -23, 25, -12, -46, -6, 112}) + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4883, new byte[]{54, -107, 54, -113, 54, -123, 54, -125, 54, -125}) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9606), new byte[]{-115, -14, 70, -128, -93, 26, 81, -44, 40, -72, -108, 28, -54, 97, -27, 126, 114, -1, -71, 105}) + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22807), new byte[]{-120, 70, -120, 70, -120, 77, -120, 77, -120, 67, -120, 66}) + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10538, new byte[]{100, -60, 100, -117, 100, -105, 100, -78, 100, -127, 100, -106, 100, -53}) + Build.VERSION.RELEASE + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-3609), new byte[]{-39, -72, -39, -10, -39, -3, -39, -20, -39, -17, -39, -9, -39, -22, -39, -13, -39, -73, -39, -86}));
        r0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22252), new byte[]{90, 85, -83, 100, 86, -21, 43, 54, 21, -60, 10, -66, 5, 28, 2, -103, 1, 14, -128, -44, 64, 38, -96, 78}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18414), new byte[]{122, -97, 122, -114, 122, -114, 122, -110, 122, -105, 122, -99, 122, -97, 122, -118, 122, -105, 122, -111, 122, -112, 122, -47, 122, -122, 122, -45, 122, -119, 122, -119, 122, -119, 122, -45, 122, -104, 122, -111, 122, -116, 122, -109, 122, -45, 122, -117, 122, -116, 122, -110, 122, -101, 122, -112, 122, -99, 122, -111, 122, -102, 122, -101, 122, -102, 122, -59, 122, -34, 122, -99, 122, -106, 122, -97, 122, -116, 122, -115, 122, -101, 122, -118, 122, -61, 122, -117, 122, -118, 122, -104, 122, -45, 122, -58}));
        r0.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2683, new byte[]{-1, -34, -1, -56, -1, -56, -1, -42, -1, -36}), this.oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO);
        r0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-7522), new byte[]{-11, -3, -6, -94, 125, 16}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 30060, new byte[]{-82, 37, -82, 38, -82, 56, -82, 50}));
        r0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9405), new byte[]{52, 46, -102, 87, -51, 99, -26, -92, 115, 47, -71, -57, -36, -88}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18285), new byte[]{98, 80, 98, 94, 98, 87, 98, 64, 98, 90, 98, 93, 98, 83, 98, 105, 98, 77, 98, 78, 98, 100, 98, 67, 98, 78, 98, 72}));
        String r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 112, new byte[]{-29, -37, -29, -113, -29, -61, -29, -55, -29, -53, -29, -49, -29, -120, -29, -48, -29, -39, -29, -53, -29, -54, -29, -51, -29, -126, -29, -57, -29, -55});
        String r2 = UUID.randomUUID().toString().replace(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 18063, new byte[]{-55, 25}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2054, new byte[0]));
        long r5 = System.currentTimeMillis() / 1000;
        StringBuilder r3 = new StringBuilder();
        int r7 = 0;
    L4:
        if (r7 >= 3) goto L15;
        r5 = r5 >> 8;
        r3.insert(0, String.format(Locale.ROOT, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17631), new byte[]{5, -95, 5, -75, 5, -76, 5, -1}), new Object[]{Long.valueOf(255 & r5)}));
        r7 = r7 + 1;
        o0O0oO0O0oO0O0o0Oo = 102;
        if ((64 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) != 0) goto L4;
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1361463931);
        if (r8 != (-1361463931)) goto L10;
        int r82 = o0O0oO0O0oO0O0o0Oo + 128;
    L12:
        o0O0oO0O0oO0O0o0Oo = r82 & (-2);
        goto L4
    L10:
        if (r8 == (-645765763)) goto L13;
        r82 = o0O0oO0O0oO0O0o0Oo + 86;
        goto L12
    L13:
        r82 = o0O0oO0O0oO0O0o0Oo;
        goto L12
    L15:
        String r22 = r2.substring(0, 26) + r3;
        StringBuilder r32 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r22);
        r32.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21059), new byte[]{43, 15}));
        r32.append(r22.substring(16));
        r32.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2796), new byte[]{59, 88, 59, 82, 59, 88, 59, 82}));
        r0.put(r1, r32.toString());
        return r0;
    }

    public final boolean oO0o0O0O0o0o0oOo0o() {
        if (TextUtils.isEmpty(this.oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO) == true) goto L29;
        String r0 = this.oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO;
        byte[] r1 = {66, -68, 66, -41, 66, -56, 66, -35, 66, -66, 66, -71, 66, -47, 66, -51, 66, -42, 66, -77, 66, -57};
        switch((1492951624 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -558207284: goto L11;
            case 813002444: goto L10;
            case 1115470066: goto L9;
            case 1492951624: goto L8;
            default: goto L6;
        };
    L6:
        int r2 = o0O0oO0O0oO0O0o0Oo + 176;
    L7:
        o0O0oO0O0oO0O0o0Oo = r2 & (-2);
        if (r0.matches(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15171), r1)) == true) goto L15;
        return false;
    L15:
        if (TextUtils.isEmpty(this.oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O) == false) goto L17;
        return false;
    L17:
        if (((o0O0oO0O0oO0O0o0Oo + 1) % 2) == 0) goto L19;
        return true;
    L19:
        switch((618655608 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1068536426: goto L27;
            case -666847818: goto L26;
            case 351995746: goto L25;
            case 618655608: goto L24;
            case 1355995096: goto L23;
            default: goto L20;
        };
    L20:
        int r02 = o0O0oO0O0oO0O0o0Oo + 218;
    L21:
        o0O0oO0O0oO0O0o0Oo = r02 & (-2);
        return true;
    L23:
        r02 = o0O0oO0O0oO0O0o0Oo + 124;
        goto L21
    L24:
        r02 = o0O0oO0O0oO0O0o0Oo + 24;
        goto L21
    L25:
        r02 = o0O0oO0O0oO0O0o0Oo + 94;
        goto L21
    L26:
        r02 = ((o0O0oO0O0oO0O0o0Oo + 242) & (-2)) + 108;
        goto L21
    L27:
        r02 = ((o0O0oO0O0oO0O0o0Oo + 176) & (-2)) + 116;
        goto L21
    L8:
        r2 = o0O0oO0O0oO0O0o0Oo + 42;
        goto L7
    L9:
        r2 = o0O0oO0O0oO0O0o0Oo + 100;
        goto L7
    L10:
        r2 = ((o0O0oO0O0oO0O0o0Oo + 98) & (-2)) + 204;
        goto L7
    L11:
        r2 = ((o0O0oO0O0oO0O0o0Oo + 18) & (-2)) + 146;
        goto L7
    L29:
        return false;
    }

    @Override // com.github.catvod.spider.Bili
    public String playerContent(String r4, String r5, List<String> r6) {
        String r42 = o0o0o0OoOo0o0oO0oO.optString(r4);
        String r62 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8321, new byte[]{-12, 61, 122, 94, 61, 97, 30, -6, -113, 54, 71, -104, -93, -2, -47, -57, 104, -107, 52, 10, 26, 84, 13, 48, 6, -19, -125, 46, 65, -49, 32, -72, -112, 10, 72, 93, 36, 118, -110, 100, -55, 40, -28, -32, -14, 46, -7, 77, -4, -65, 126, 48, -65, 11, 95, -28, 47, -8, 23, -53, 11, -106, -123, -108, -62, -45, -31, 18, -16, -42, 120, 44, -68, 91, 94, 57, 47, 120, 23, -22, 11, -3, 5, -114, 2, -103, -127, 28, 64, -127}).concat(r5.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14895), new byte[]{41, 123, -108, -27, 74, 34, -91, 30}))[1]);
        StringBuilder r0 = new StringBuilder();
        r0.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21968, new byte[]{-10, -40, -10, -37, -10, -59, -10, -45, -10, -43, -10, -105, -10, -127, -10, -128, -10, -60, -10, -50, -10, -97, -10, -63, -10, -51, -10, -55, -10, -49, -10, -127, -10, -63, -10, -54, -10, -121, -10, -118, -10, -102}));
        r0.append(r5);
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{-10, 112, -10, 39, -10, 56, -10, 107}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11166), r0, r42);
        String r43 = O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{22, -9, 22, -91, 22, -88, 22, -95, 22, -76, 22, -20, 22, -68, 22, -95, 22, -75}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31674, r0);
        O0oOoOoO0O0O0O0o0O r52 = new O0oOoOoO0O0O0O0o0O();
        r52.o0o0o0O0O0OoO0oOo0(r43);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOo0Oo0oO0Oo0O0Oo0 r44 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOo0Oo0oO0Oo0O0Oo0();
        r44.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8377, new byte[]{75, 38, 49, -67}));
        r44.oOo0Oo0oO0Oo0O0Oo0(r62);
        r52.O0OoO0OoOoOo0oO0oO(Arrays.asList(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOo0Oo0oO0Oo0O0Oo0[]{r44}));
        r52.O0o0oOoOo0oOoO0o0O();
        r52.oO0o0O0O0o0o0oOo0o(Bili.getHeader());
        return r52.toString();
    }

    public JSONArray search(String r4, String r5) {
        LinkedHashMap r0 = new LinkedHashMap();
        int r2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26646);
        r0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{-69, 36, 93, -50, -82, -76, 87, 24, 43, -42, -107, -78, -54, -78, 101, 2, 50, -62, -103, 45, -52, -53}), r5);
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8874;
        String r52 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{117, 76, 117, 92, 117, 89, 117, 90});
        int r22 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8633;
        r0.put(r52, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{80, 24}));
        int r53 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21107);
        r0.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r53, new byte[]{81, 33, 81, 47, 81, 51, 81, 61, 81, 37, 81, 56, 81, 46}), r4);
        int r42 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3056);
        r0.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r42, new byte[]{40, 90, 40, 92, 40, 118, 40, 65, 40, 75}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oO0o0O0oOoOoO0OoOo(32));
        int r54 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28333);
        String r43 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r54, new byte[]{-47, -102, -47, -120, -47, -113, -47, -78, -47, -127, -47, -126, -47, -114, -47, -116, -47, -103, -47, -124, -47, -126, -47, -125});
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 12973;
        r0.put(r43, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[]{81, 96, -88, -100, 84, 103, -86, 26, 85, 35, 42, -65, -107, 113}));
        int r44 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12948);
        JSONObject r55 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r44, new byte[]{-112, 38, 72, 83, -92, 103, -46, 121, 105, 119, -76, -72, 90, 110, -83, 15, -42, -15, 107, 56, -75, -51, 90, -4, 45, 11, -106, -35, 75, 54, -91, -60, 82, -76, -87, 2, -44, -39, -22, 51, -11, 3, 122, -11, -67, 36, 94, -56, -81, 125, 87, -47, -85, -5, -43, -99, 106, -112, -75, 24, 90, -112, 45, 55, 22, -63, 11, 35, 5, -50, -126, -89, 65, 12, 32, -44, -112, 57, -56, 72, 100, 57, -78, 124, 89, 103, 44, -21, 22, 110, -117, 83, -59, -11, 98, -87, -79, 22, 88, -47, -84, 49, 86, 3, -85, 98, -43, -14, 106, -75, 53, 7, -102, -114}).concat(Bili.o0o0oO0o0O0O0OoOo0.o0OoO0oO0oOoO0O0oO(r0)), null, Bili.getHeader()));
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 2539;
        JSONObject r45 = r55.getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r02, new byte[]{-118, -83, 69, 5, 34, -58, -111, 56}));
        int r56 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7568);
        return r45.optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r56, new byte[]{-2, 21, -2, 3, -2, 22, -2, 17, -2, 15, -2, 22}));
    }

    @Override // com.github.catvod.spider.Bili
    public String searchContent(String r3, boolean r4) {
        int r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 31603;
        JSONArray r42 = search(r3, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[]{-98, 59, -98, 50, -98, 48, -98, 60, -98, 51, -98, 12, -98, 50, -98, 48, -98, 48, -98, 56, -98, 41, -98, 48, -98, 51}));
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16931;
        JSONArray r32 = search(r3, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{7, 25, 7, 16, 7, 18, 7, 30, 7, 17, 7, 46, 7, 20, 7, 7}));
        ArrayList r02 = new ArrayList();
        O0o0oOoOo0oOoO0o0O(r42, r02);
        O0o0oOoOo0oOoO0o0O(r32, r02);
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r02);
    }
}
