package com.github.catvod.spider;

import android.content.Context;
import android.media.MediaDrm;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0o0oO0o0O0O0OoOo0;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0o0O0oOoOoO0OoOo;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Xpg extends Spider {
    public static int O0oOoOoO0O0O0O0o0O = 457223750;
    public String O0OoO0OoOoOo0oO0oO;
    public Context O0o0oOoOo0oOoO0o0O;

    public Xpg() {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 679;
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r0, new byte[]{67, 12, 33, -58, -112, -83, 72, 28, -92, 12, 82, 52, 41, 34, -108, -11, -54, 54, -27, 15, 114, -8, 57, 41, -100, -53, 78, 38, 39, 95, -109, -70, -55, -71, -28, -116, -14, 6, -7, 92});
    }

    public static ArrayList O0OoO0OoOoOo0oO0oO(JsonArray r8) {
        ArrayList r0 = new ArrayList();
        JSONArray r1 = new JSONArray(r8.toString());
        int r2 = 0;
    L4:
        if (r2 >= r1.length()) goto L16;
        JSONObject r3 = r1.getJSONObject(r2);
        oO0O0O0O0oOoO0O0Oo r4 = new oO0O0O0O0oOoO0O0Oo();
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20732);
        String r52 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{65, -81, 65, -94});
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 541;
        r4.OoO0oOoO0O0Oo0oO0o(r3.optString(r52, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r7, new byte[0])));
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-26585);
        String r53 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{42, -86, 42, -92, 42, -85, 42, -94});
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 79;
        r4.oO0o0o0O0O0oOoOo0o(r3.optString(r53, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r62, new byte[0])));
        int r54 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30941;
        String r55 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r54, new byte[]{4, 83, 2, 120, -127, 107});
        int r72 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4254);
        r4.o0Oo0o0O0o0o0o0O0o(r3.optString(r55, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r72, new byte[0])));
        int r56 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25474;
        String r57 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r56, new byte[]{126, -84, 126, -87, 126, -67, 126, -72, 126, -83, 126, -68, 126, -112, 126, -73, 126, -65, 126, -74});
        int r63 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 26286;
        r4.oO0oO0oOo0oO0oO0Oo(r3.optString(r57, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r63, new byte[0])));
        r0.add(r4);
        r2 = r2 + 1;
        int r42 = O0oOoOoO0O0O0O0o0O;
        if (O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r42, 16, 7, 1, r42) != 0) goto L4;
        switch((1462253923 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -869883053: goto L15;
            case 755854176: goto L14;
            case 879364993: goto L13;
            case 1365843088: goto L12;
            case 1462253923: goto L11;
            default: goto L9;
        };
    L9:
        int r32 = O0oOoOoO0O0O0O0o0O + 248;
    L10:
        O0oOoOoO0O0O0O0o0O = r32 & (-2);
        goto L4
    L11:
        r32 = O0oOoOoO0O0O0O0o0O + 224;
        goto L10
    L12:
        r32 = ((O0oOoOoO0O0O0O0o0O + 66) & (-2)) + 216;
        goto L10
    L13:
        r32 = O0oOoOoO0O0O0O0o0O + 32;
        goto L10
    L14:
        r32 = O0oOoOoO0O0O0O0o0O + 252;
        goto L10
    L15:
        r32 = ((O0oOoOoO0O0O0O0o0O + 74) & (-2)) + 138;
        goto L10
    L16:
        return r0;
    }

    public static byte[] O0o0oOoOo0oOoO0o0O(byte[] r11) {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17897);
        byte[] r0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{114, -89, 114, -81, 114, -74, 114, -79, 114, -72, 114, -72, 114, -86, 114, -80}).getBytes();
        byte[] r2 = new byte[333];
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r4 >= 333) goto L19;
        r2[r4] = (byte) r4;
        r4 = r4 + 1;
        int r7 = O0oOoOoO0O0O0O0o0O;
        if (O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r7, 92, 7, 1, r7) != 0) goto L4;
        int r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 761464660;
        if (r5 != (-1272625051)) goto L10;
        int r52 = (O0oOoOoO0O0O0O0o0O + 214) & (-2);
    L15:
        int r53 = r52 + 242;
    L13:
        O0oOoOoO0O0O0O0o0O = r53 & (-2);
        goto L4
    L10:
        if (r5 == 194319657) goto L16;
        if (r5 == 761464660) goto L14;
        r53 = O0oOoOoO0O0O0O0o0O + 178;
        goto L13
    L14:
        r52 = O0oOoOoO0O0O0O0o0O;
        goto L15
    L16:
        r53 = O0oOoOoO0O0O0O0o0O + 176;
        goto L13
    L19:
        if (r0.length != 0) goto L21;
        r2 = null;
    L35:
        byte[] r02 = new byte[r11.length];
        int r42 = 0;
        int r6 = 0;
    L37:
        if (r3 >= r11.length) goto L39;
        r42 = (r42 + 1) % 333;
        byte r72 = r2[r42];
        int r8 = r72 & 255;
        r6 = (r6 + r8) % 333;
        r2[r42] = r2[r6];
        r2[r6] = r72;
        r02[r3] = (byte) (r2[((r2[r42] & 255) + r8) % 333] ^ r11[r3]);
        r3 = r3 + 1;
        goto L37
    L39:
        return r02;
    L21:
        int r43 = 0;
        int r62 = 0;
        int r73 = 0;
    L22:
        if (r43 >= 333) goto L35;
        int r82 = r0[r62] & 255;
        byte r9 = r2[r43];
        r73 = ((r82 + (r9 & 255)) + r73) % 333;
        r2[r43] = r2[r73];
        r2[r73] = r9;
        r62 = (r62 + 1) % r0.length;
        r43 = r43 + 1;
        if (((O0oOoOoO0O0O0O0o0O + 1) % 2) != 0) goto L22;
        int r83 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 235491590;
        if (r83 == (-1830827500)) goto L34;
        if (r83 != 235491590) goto L29;
        int r84 = O0oOoOoO0O0O0O0o0O + 118;
    L31:
        O0oOoOoO0O0O0O0o0O = r84 & (-2);
        goto L22
    L29:
        if (r83 == 1569968044) goto L32;
        r84 = O0oOoOoO0O0O0O0o0O + 148;
        goto L31
    L32:
        r84 = O0oOoOoO0O0O0O0o0O + 194;
        goto L31
    L34:
        r84 = ((O0oOoOoO0O0O0O0o0O + 196) & (-2)) + 242;
        goto L31
    }

    public static HashMap o0OoO0oO0oOoO0O0oO() {
        HashMap r0 = new HashMap();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 18411;
        String r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-110, -30, -110, -59, -110, -48, -110, -58, -110, -98, -110, -13, -110, -42, -110, -43, -110, -47, -110, -54});
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-16792);
        r0.put(r1, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-120, -25, -120, -29, -120, -32, -120, -4, -120, -4, -120, -8, -120, -89, -120, -69, -120, -90, -120, -71, -120, -70, -120, -90, -120, -71, -120, -71}));
        return r0;
    }

    public String categoryContent(String r7, String r8, boolean r9, HashMap<String, String> r10) {
        HashMap r92 = new HashMap();
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30476;
        r92.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r0, new byte[]{82, -76, -87, 3, -44, -42, 106, 61}), r8);
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-29281);
        r92.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r02, new byte[]{79, 35, 79, 47, 79, 37, 79, 49}), r7);
        int r03 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6900;
        String r72 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r03, new byte[]{-21, 60, -21, 47, -21, 56, -21, 60});
        int r3 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18449;
        String r2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{80, 20, -88, 72, 84, 120, -86, 111, 85, 116});
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15442;
        r92.put(r72, (String) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r10, r2, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, new byte[0])));
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3498);
        String r73 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{-94, 24, -94, 5, -94, 2, -94, 16});
        int r23 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2655);
        String r24 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r23, new byte[]{65, 105, 32, -19, -112, 37, -56, 80, -28, 98});
        int r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32452);
        r92.put(r73, (String) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r10, r24, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[0])));
        int r25 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23686);
        String r74 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r25, new byte[]{-79, -45, -79, -49, -79, -46, -79, -44, -79, -62, -79, -39});
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10867);
        String r26 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r33, new byte[]{-3, 85, 126, -4, -65, 59, 95, -48, 47, -80, 23, -112});
        int r52 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 19401;
        r92.put(r74, (String) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r10, r26, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[0])));
        int r75 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5323;
        String r76 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r75, new byte[]{36, 39, -110, 78, -55, 112, -28, -5, -14, 55});
        int r04 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24814);
        String r05 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r04, new byte[]{71, 64, 35, -3, -111, -87, -56, -105, 100, 1, -78, 92, -39, 111});
        int r34 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9690;
        r92.put(r76, (String) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r10, r05, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r34, new byte[0])));
        Iterator r77 = r92.entrySet().iterator();
    L4:
        if (r77.hasNext() == false) goto L8;
        if (((String) ((Map.Entry) r77.next()).getValue()).isEmpty() == false) goto L4;
        r77.remove();
        O0oOoOoO0O0O0O0o0O = 38;
        goto L4
    L8:
        StringBuilder r78 = new StringBuilder();
        r78.append(this.O0OoO0OoOoOo0oO0oO);
        JsonObject r79 = O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{7, -49, 7, -128, 7, -110, 7, -118, 7, -54, 7, -107, 7, -114, 7, -105, 7, -57, 7, -97, 7, -40, 7, -59, 7, -102, 7, -126, 7, -118, 7, -64, 7, -111, 7, -97, 7, -106, 7, -127, 7, -101, 7, -100, 7, -110, 7, -111, 7, -111, 7, -107, 7, -114, 7, -98, 7, -114, 7, -52, 7, -50, 7, -49, 7, -8, 7, -9}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11372), r78), r92, o0OoO0oO0oOoO0O0oO())).getAsJsonObject();
        int r93 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26002);
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(r8, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(O0OoO0OoOoOo0oO0oO(r79.getAsJsonArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r93, new byte[]{-70, -19, -70, -23, -70, -1, -70, -21})))), 9999, 90, 999999);
    }

    public String detailContent(List<String> r9) {
        int r0 = 0;
        String r92 = r9.get(0);
        StringBuilder r1 = new StringBuilder();
        r1.append(this.O0OoO0OoOoOo0oO0oO);
        JSONObject r12 = new JSONObject(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.o0oO0oO0O0oO0O0O0o(new byte[]{127, -88, 127, -25, 127, -11, 127, -19, 127, -83, 127, -14, 127, -23, 127, -16, 127, -96, 127, -8, 127, -66, 127, -94, 127, -3, 127, -27, 127, -19, 127, -89, 127, -10, 127, -8, 127, -15, 127, -26, 127, -4, 127, -5, 127, -11, 127, -12, 127, -6, 127, -22, 127, -4, 127, -11, 127, -9, 127, -88, 127, -90, 127, -18, 127, -56, 127, -62, 127, -6, 127, -51, 127, -57, 127, -97}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28297, r1, r92), null, oOo0Oo0oO0Oo0O0Oo0()));
        int r93 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27428;
        JSONObject r94 = r12.getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r93, new byte[]{32, 69, 32, 65, 32, 87, 32, 67}));
        oO0O0O0O0oOoO0O0Oo r13 = new oO0O0O0O0oOoO0O0Oo();
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25083;
        r13.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-37, 83, -38, -8}));
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1527);
        String r33 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[]{20, 87, 20, 74, 20, 77, 20, 95});
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14182);
        r13.o0o0o0O0O0OoO0oOo0(r94.optString(r33, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[0])));
        int r42 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17374);
        String r34 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r42, new byte[]{30, -89, 30, -76, 30, -93, 30, -89});
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7691);
        r13.o0o0o0OoOo0o0oO0oO(r94.optString(r34, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[0])));
        int r43 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22372;
        String r35 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r43, new byte[]{-100, 122, -100, 116, -100, 122, -100, 105, -100, 110, -100, 82, -100, 126, -100, 115, -100, 116});
        int r44 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6581);
        r13.oO0O0O0O0oOoO0O0Oo(r94.optString(r35, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r44, new byte[0])));
        int r45 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8602;
        String r36 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r45, new byte[]{12, 36, 12, 38, 12, 49, 12, 42, 12, 55});
        int r52 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2688);
        r13.o0OoO0o0Oo0o0o0OoO(r94.optString(r36, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r52, new byte[0])));
        int r37 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11470);
        String r38 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r37, new byte[]{81, 107, 81, 103, 81, 102, 81, 124, 81, 109, 81, 102, 81, 124});
        int r46 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26590);
        r13.o0O0oO0O0oO0O0o0Oo(r94.optString(r38, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r46, new byte[0])));
        oOoO0O0O0o0oOoOoO0 r39 = new oOoO0O0O0o0oOoOoO0(0);
        int r47 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24009;
        if (r94.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r47, new byte[]{-42, -101, -42, -100, -42, -126, -42, -99})) == false) goto L25;
        int r48 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18329);
        JSONArray r95 = r94.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r48, new byte[]{-112, -2, -112, -7, -112, -25, -112, -8}));
        ArrayList r2 = new ArrayList();
    L6:
        if (r0 >= r95.length()) goto L24;
        JSONObject r49 = r95.getJSONObject(r0);
        int r53 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5477);
        String r54 = r49.getString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r53, new byte[]{-12, -7, 122, 44, 61, 93}));
        int r7 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-2182);
        if (r54.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r7, new byte[]{-84, -115})) == false) goto L22;
        int r72 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22740);
        if (r54.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r72, new byte[]{-107, 89})) == false) goto L22;
        int r55 = O0oOoOoO0O0O0O0o0O;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r55, 52, 7, 1, r55) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) != 0) goto L23;
        switch((408415215 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1589781086: goto L21;
            case -1381623252: goto L20;
            case 408415215: goto L19;
            case 440151871: goto L18;
            case 554757187: goto L17;
            default: goto L15;
        };
    L15:
        int r410 = O0oOoOoO0O0O0O0o0O + 168;
    L16:
        O0oOoOoO0O0O0O0o0O = r410 & (-2);
        goto L23
    L17:
        r410 = O0oOoOoO0O0O0O0o0O + 160;
        goto L16
    L18:
        r410 = ((O0oOoOoO0O0O0O0o0O + 84) & (-2)) + 76;
        goto L16
    L19:
        r410 = O0oOoOoO0O0O0O0o0O + 16;
        goto L16
    L20:
        r410 = ((O0oOoOoO0O0O0O0o0O + 110) & (-2)) + 114;
        goto L16
    L21:
        r410 = O0oOoOoO0O0O0O0o0O + 12;
    L23:
        r0 = r0 + 1;
    L22:
        o0o0oO0o0O0O0OoOo0 r6 = new o0o0oO0o0O0O0OoOo0();
        r6.o0OoO0oO0oOoO0O0oO = r54;
        int r56 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13931);
        r6.oOo0Oo0oO0Oo0O0Oo0 = r49.getString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r56, new byte[]{31, -96, 31, -90, 31, -69}));
        r2.add(r6);
        goto L23
    L24:
        int r96 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-20261);
        r39.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r96, new byte[]{-117, 66, -125, -125, -77, -59, -79, 107, 109, 31}), r2);
    L25:
        oO0o0O0O0o0o0oOo0o r97 = r39.oOo0Oo0oO0Oo0O0Oo0();
        r13.oO0OoOoO0o0Oo0Oo0o(r97.oOo0Oo0oO0Oo0O0Oo0);
        r13.O0oOoO0O0Oo0OoOo0o(r97.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(r13);
    }

    public String homeContent(boolean r14) {
        StringBuilder r142 = new StringBuilder();
        String r0 = this.O0OoO0OoOoOo0oO0oO;
        switch(((-1715666849) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1715666849: goto L10;
            case -419386795: goto L9;
            case -340564579: goto L8;
            case 558167655: goto L7;
            case 972758436: goto L6;
            default: goto L4;
        };
    L4:
        int r1 = O0oOoOoO0O0O0O0o0O + 138;
    L5:
        O0oOoOoO0O0O0O0o0O = r1 & (-2);
        r142.append(r0);
        JsonObject r143 = O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{6, -82, 6, -32, 6, -15, 6, -24, 6, -81, 6, -15, 6, -23, 6, -15, 6, -82, 6, -9, 6, -77, 6, -81, 6, -9, 6, -18, 6, -27, 6, -82, 6, -32, 6, -17, 6, -27, 6, -13, 6, -18, 6, -24, 6, -27, 6, -11, 6, -8, 6, -15, 6, -28, 6, -14}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28103), r142), null, o0OoO0oO0oOoO0O0oO())).getAsJsonObject();
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 24944;
        JsonArray r144 = r143.getAsJsonArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r02, new byte[]{37, -120, -110, -105, 73, 15, -92, -36}));
        ArrayList r03 = new ArrayList();
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3483;
        String r42 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[]{-99, 3, 105, -114});
        int r7 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32736);
        r03.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r42, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r7, new byte[]{122, -48, -67, 34, 94, -51, -81, 53, -41, -34, 107, -80, 53, -98, 26, -100, -115, 23, 70, -40})));
        int r43 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1513);
        String r44 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r43, new byte[]{-66, 126, -108, 118});
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27362);
        r03.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r44, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r6, new byte[]{79, -64, 79, -63, 79, -36, 79, -37})));
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15141;
        String r45 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r5, new byte[]{-29, 11, 58, -55});
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-12188);
        r03.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r45, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r62, new byte[]{-2, 43, -2, 59, -2, 55, -2, 42, -2, 61})));
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 18476;
        String r46 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r52, new byte[]{109, 24, -74, -38, -37, 40, -19, -39, 118, -76, -69, 18});
        int r63 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21943;
        O0o0oOoOo0oOoO0o0O r3 = new O0o0oOoOo0oOoO0o0O(r46, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r63, new byte[]{56, -68, 56, -95, 56, -65, 56, -72, 56, -87, 56, -77}), r03);
        ArrayList r04 = new ArrayList();
        LinkedHashMap r47 = new LinkedHashMap();
        Iterator r145 = r144.iterator();
    L13:
        if (r145.hasNext() == false) goto L53;
        JsonObject r53 = ((JsonElement) r145.next()).getAsJsonObject();
        String r64 = O0OoO0OoOoOo0oO0oO.OoOo0Oo0Oo0o0o0Oo0(new byte[]{-111, 47, 72, -44, 36, 38, -110, 78, -55, 74, 100, -29, -78, 33}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30257), r53);
        r04.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r64, O0OoO0OoOoOo0oO0oO.OoO0oOoO0O0Oo0oO0o(new byte[]{-73, -102, -73, -106, -73, -100, -73, -120, -73, -75, -73, -123, -73, -119, -73, -124, -73, -125}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-23177), r53), null));
        ArrayList r72 = new ArrayList();
        Iterator r54 = r53.entrySet().iterator();
    L16:
        if (r54.hasNext() == false) goto L50;
        Map.Entry r8 = (Map.Entry) r54.next();
        String r9 = (String) r8.getKey();
        JsonElement r82 = (JsonElement) r8.getValue();
        if (r82.isJsonArray() == false) goto L16;
        JsonArray r83 = r82.getAsJsonArray();
        if (r83.isEmpty() == true) goto L23;
        if (r83.get(0).getAsString().isEmpty() == true) goto L16;
        ArrayList r10 = new ArrayList();
        Iterator r84 = r83.iterator();
    L36:
        if (r84.hasNext() == false) goto L48;
        r10.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(((JsonElement) r84.next()).getAsString()));
        O0oOoOoO0O0O0O0o0O = 22;
        if ((27 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) != 0) goto L36;
        switch(((-831820617) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1629363550: goto L47;
            case -936592110: goto L46;
            case -831820617: goto L45;
            case 1550838508: goto L44;
            case 1793985778: goto L43;
            default: goto L41;
        };
    L41:
        int r11 = O0oOoOoO0O0O0O0o0O + 218;
    L42:
        O0oOoOoO0O0O0O0o0O = r11 & (-2);
        goto L36
    L43:
        r11 = O0oOoOoO0O0O0O0o0O + 58;
        goto L42
    L44:
        r11 = ((O0oOoOoO0O0O0O0o0O + 172) & (-2)) + 136;
        goto L42
    L45:
        r11 = O0oOoOoO0O0O0O0o0O + 184;
        goto L42
    L46:
        r11 = ((O0oOoOoO0O0O0O0o0O + 238) & (-2)) + 8;
        goto L42
    L47:
        r11 = ((O0oOoOoO0O0O0O0o0O + 136) & (-2)) + 134;
        goto L42
    L48:
        O0OoO0OoOoOo0oO0oO.o0o0o0O0O0OoO0oOo0(r9, r9, r10, r72);
        goto L16
    L23:
        if ((((O0oOoOoO0O0O0O0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) != 0) goto L16;
        int r85 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1428804830);
        if (r85 == (-1711109216)) goto L30;
        if (r85 == (-1428804830)) goto L29;
        int r86 = O0oOoOoO0O0O0O0o0O + 224;
    L28:
        O0oOoOoO0O0O0O0o0O = r86 & (-2);
        goto L16
    L29:
        r86 = O0oOoOoO0O0O0O0o0O + 118;
        goto L28
    L30:
        r86 = O0oOoOoO0O0O0O0o0O + 204;
        goto L28
    L50:
        if (r72.isEmpty() == true) goto L13;
        r72.add(r3);
        r47.put(r64, r72);
        goto L13
    L53:
        return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(r04, r47);
    L6:
        r1 = O0oOoOoO0O0O0O0o0O + 148;
        goto L5
    L7:
        r1 = O0oOoOoO0O0O0O0o0O + 38;
        goto L5
    L8:
        r1 = O0oOoOoO0O0O0O0o0O + 114;
        goto L5
    L9:
        r1 = ((O0oOoOoO0O0O0O0o0O + 8) & (-2)) + 66;
        goto L5
    L10:
        r1 = O0oOoOoO0O0O0O0o0O + 144;
        goto L5
    }

    public String homeVideoContent() {
        switch((47044540 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1287909925: goto L10;
            case -581492406: goto L9;
            case -104430200: goto L8;
            case 47044540: goto L7;
            case 246662067: goto L6;
            default: goto L4;
        };
    L4:
        int r0 = O0oOoOoO0O0O0O0o0O + 4;
    L5:
        O0oOoOoO0O0O0O0o0O = r0 & (-2);
        StringBuilder r02 = new StringBuilder();
        r02.append(this.O0OoO0OoOoOo0oO0oO);
        JsonObject r03 = O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-55, 107, -28, -61, -14, 33, -7, 65, 124, -70, -66, 58, -33, 77, -17, -30, 119, -26, 59, -110, 29, -64, -114, -41, -57, 17, -29, -33, -15, -74, -8, -127, 124, 88, -66, 90, -33, 115, -17, -22, 119, -75, 59, -116, 29, -104, 14, -100, 7, 20, -125, -47, -63, -78, -32, -118}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 11450, r02), null, o0OoO0oO0oOoO0O0oO())).getAsJsonObject();
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19393;
        JsonObject r04 = r03.getAsJsonObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-48, -82, -48, -85, -48, -66, -48, -85}));
        int r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22596);
        JsonArray r05 = r04.getAsJsonArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{57, 3, 57, 6, 57, 28, 57, 27}));
        ArrayList r22 = new ArrayList();
        Iterator r06 = r05.iterator();
    L13:
        if (r06.hasNext() == false) goto L26;
        JsonObject r32 = ((JsonElement) r06.next()).getAsJsonObject();
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-815);
        r22.addAll(O0OoO0OoOoOo0oO0oO(r32.getAsJsonArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[]{-94, -105, -94, -109, -94, -118, -94, -116}))));
        O0oOoOoO0O0O0O0o0O = 82;
        if ((9 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) != 0) goto L13;
        switch(((-244774277) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1187287854: goto L24;
            case -244774277: goto L23;
            case -114424021: goto L22;
            case 254997659: goto L21;
            case 2044385379: goto L20;
            default: goto L18;
        };
    L18:
        int r33 = O0oOoOoO0O0O0O0o0O + 50;
    L19:
        O0oOoOoO0O0O0O0o0O = r33 & (-2);
        goto L13
    L20:
        r33 = ((O0oOoOoO0O0O0O0o0O + 182) & (-2)) + 72;
        goto L19
    L21:
        r33 = ((O0oOoOoO0O0O0O0o0O + 244) & (-2)) + 120;
        goto L19
    L22:
        r33 = ((O0oOoOoO0O0O0O0o0O + 40) & (-2)) + 48;
        goto L19
    L23:
        r33 = O0oOoOoO0O0O0O0o0O + 102;
        goto L19
    L24:
        r33 = O0oOoOoO0O0O0O0o0O + 154;
        goto L19
    L26:
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r22);
    L6:
        r0 = ((O0oOoOoO0O0O0O0o0O + 12) & (-2)) + 102;
        goto L5
    L7:
        r0 = O0oOoOoO0O0O0O0o0O + 84;
        goto L5
    L8:
        r0 = ((O0oOoOoO0O0O0O0o0O + 60) & (-2)) + 248;
        goto L5
    L9:
        r0 = ((O0oOoOoO0O0O0O0o0O + 232) & (-2)) + 106;
        goto L5
    L10:
        r0 = O0oOoOoO0O0O0O0o0O + 240;
        goto L5
    }

    public void init(Context r4, String r5) {
        switch((1844497358 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1746998680: goto L10;
            case 472699906: goto L9;
            case 832477769: goto L8;
            case 1844497358: goto L7;
            case 1864327950: goto L6;
            default: goto L4;
        };
    L4:
        int r0 = O0oOoOoO0O0O0O0o0O + 176;
    L5:
        O0oOoOoO0O0O0O0o0O = r0 & (-2);
        super.init(r4, r5);
        this.O0o0oOoOo0oOoO0o0O = r4;
        com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O r42 = new com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0oOoOoO0O0O0O0o0O(20, this);
        switch(((-1337419617) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1973355355: goto L19;
            case -1775617134: goto L18;
            case -1337419617: goto L17;
            case -1225609119: goto L16;
            case 732074208: goto L15;
            default: goto L13;
        };
    L13:
        int r02 = O0oOoOoO0O0O0O0o0O + 250;
    L14:
        O0oOoOoO0O0O0O0o0O = r02 & (-2);
        AwInit.execute(r42);
        if (r5 != null) goto L23;
        return;
    L23:
        switch((1389315228 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1119637058: goto L29;
            case -398185147: goto L28;
            case 165067884: goto L27;
            case 1389315228: goto L26;
            default: goto L24;
        };
    L24:
        int r43 = O0oOoOoO0O0O0O0o0O + 14;
    L25:
        O0oOoOoO0O0O0O0o0O = r43 & (-2);
        if (com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(r5).isEmpty() == true) goto L61;
        int r44 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-749540810);
        if (r44 != (-749540810)) goto L35;
        int r45 = O0oOoOoO0O0O0O0o0O + 46;
    L39:
        O0oOoOoO0O0O0O0o0O = r45 & (-2);
        String r46 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(r5);
        switch(((-640133703) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -679151518: goto L50;
            case -640133703: goto L49;
            case 817035398: goto L48;
            case 1334596968: goto L47;
            default: goto L45;
        };
    L45:
        int r52 = O0oOoOoO0O0O0O0o0O + 204;
    L46:
        O0oOoOoO0O0O0O0o0O = r52 & (-2);
        int r53 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30768);
        String[] r47 = r46.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r53, new byte[]{-37, 32}));
        int r54 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 677114126;
        if (r54 == 94615239) goto L57;
        if (r54 == 677114126) goto L56;
        int r55 = O0oOoOoO0O0O0O0o0O + 174;
    L55:
        O0oOoOoO0O0O0O0o0O = r55 & (-2);
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(r47);
        return;
    L56:
        r55 = O0oOoOoO0O0O0O0o0O + 82;
        goto L55
    L57:
        r55 = ((O0oOoOoO0O0O0O0o0O + 124) & (-2)) + 28;
        goto L55
    L47:
        r52 = O0oOoOoO0O0O0O0o0O + 112;
        goto L46
    L48:
        r52 = O0oOoOoO0O0O0O0o0O + 62;
        goto L46
    L49:
        r52 = O0oOoOoO0O0O0O0o0O + 236;
        goto L46
    L50:
        r52 = ((O0oOoOoO0O0O0O0o0O + 72) & (-2)) + 102;
        goto L46
    L35:
        if (r44 != (-104703443)) goto L37;
        r45 = ((O0oOoOoO0O0O0O0o0O + 56) & (-2)) + 112;
        goto L39
    L37:
        if (r44 == 1428294903) goto L40;
        r45 = O0oOoOoO0O0O0O0o0O + 204;
        goto L39
    L40:
        r45 = O0oOoOoO0O0O0O0o0O + 130;
        goto L39
    L61:
        return;
    L26:
        r43 = O0oOoOoO0O0O0O0o0O + 62;
        goto L25
    L27:
        r43 = O0oOoOoO0O0O0O0o0O + 138;
        goto L25
    L28:
        r43 = ((O0oOoOoO0O0O0O0o0O + 164) & (-2)) + 152;
        goto L25
    L29:
        r43 = ((O0oOoOoO0O0O0O0o0O + 72) & (-2)) + 54;
        goto L25
    L15:
        r02 = ((O0oOoOoO0O0O0O0o0O + 126) & (-2)) + 38;
        goto L14
    L16:
        r02 = O0oOoOoO0O0O0O0o0O + 210;
        goto L14
    L17:
        r02 = O0oOoOoO0O0O0O0o0O + 150;
        goto L14
    L18:
        r02 = ((O0oOoOoO0O0O0O0o0O + 108) & (-2)) + 62;
        goto L14
    L19:
        r02 = O0oOoOoO0O0O0O0o0O + 120;
        goto L14
    L6:
        r0 = ((O0oOoOoO0O0O0O0o0O + 202) & (-2)) + 130;
        goto L5
    L7:
        r0 = O0oOoOoO0O0O0O0o0O + 2;
        goto L5
    L8:
        r0 = ((O0oOoOoO0O0O0O0o0O + 150) & (-2)) + 164;
        goto L5
    L9:
        r0 = ((O0oOoOoO0O0O0O0o0O + 170) & (-2)) + 192;
        goto L5
    L10:
        r0 = ((O0oOoOoO0O0O0O0o0O + 32) & (-2)) + 116;
        goto L5
    }

    public final HashMap oOo0Oo0oO0Oo0O0Oo0() {
        String r0 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0OoOo0oOoO0Oo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-30928), new byte[]{1, -38, 1, -46, 1, -59, 1, -3, 1, -58, 1, -57, 1, -44, 1, -53, 1, -63, 1, -57, 1, -3, 1, -53, 1, -58}));
        if (r0 != null) goto L58;
        StringBuilder r02 = new StringBuilder();
        MediaDrm r3 = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L));     // Catch: Throwable -> L64
        String r4 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(r3.getPropertyByteArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19084, new byte[]{75, -31, 75, -32, 75, -13, 75, -20, 75, -26, 75, -32, 75, -48, 75, -21, 75, -20, 75, -12, 75, -16, 75, -32, 75, -52, 75, -31})));     // Catch: Throwable -> L12
        if (com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12215, new byte[]{88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 53, 88, 73}).equals(r4) == true) goto L14;
        r02.append(r4);     // Catch: Throwable -> L12
    L14:
        r3.release();     // Catch: Throwable -> L64
    L12:
        th = move-exception;
        r3.release();     // Catch: Throwable -> L18
    L20:
        throw th;     // Catch: Throwable -> L64
    L18:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L64
    L21:
        r02.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7459), new byte[]{-92, -73, -92, -74}));
        MediaDrm r42 = new MediaDrm(new UUID(-2129748144642739255L, 8654423357094679310L));     // Catch: Throwable -> L65
        String r5 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(r42.getPropertyByteArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32387), new byte[]{-99, -121, -99, -122, -99, -107, -99, -118, -99, -128, -99, -122, -99, -74, -99, -115, -99, -118, -99, -110, -99, -106, -99, -122, -99, -86, -99, -121})));     // Catch: Throwable -> L27
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 854, new byte[]{-84, -62, -84, -61, -84, -64, -84, -63, -84, -58, -84, -57, -84, -60, -84, -59, -84, -54, -84, -53, -84, -56, -84, -55, -84, -50, -84, -49, -84, -52, -84, -51, -84, -46, -84, -45, -84, -48, -84, -47, -84, -42, -84, -41, -84, -44, -84, -43, -84, -38, -84, -37, -84, -40, -84, -39, -84, -34, -84, -33, -84, -36, -84, -35, -84, -30, -84, -29, -84, -32, -84, -31, -84, -26, -84, -25, -84, -28, -84, -27, -84, -22, -84, -21, -84, -24, -84, -107}).equals(r5) == true) goto L29;
        r02.append(r5);     // Catch: Throwable -> L27
    L29:
        r42.release();     // Catch: Throwable -> L65
    L27:
        th = move-exception;
        r42.release();     // Catch: Throwable -> L33
    L35:
        throw th;     // Catch: Throwable -> L65
    L33:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L65
    L36:
        r02.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15759), new byte[]{10, -77, -123, 27}));
        NetworkInterface r43 = NetworkInterface.getByName(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21641), new byte[]{-93, -40, -93, -55, -93, -43, -93, -116}));     // Catch: Exception -> L66
        if (r43 != null) goto L40;
        r43 = NetworkInterface.getByName(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8362, new byte[]{119, 79, 119, 85, 119, 91, 119, 85, 119, 12}));     // Catch: Exception -> L66
    L40:
        if (r43 == null) goto L47;
        byte[] r44 = r43.getHardwareAddress();     // Catch: Exception -> L66
        if (r44 == null) goto L47;
        StringBuilder r52 = new StringBuilder();     // Catch: Exception -> L66
        int r6 = r44.length;     // Catch: Exception -> L66
        int r7 = 0;
    L44:
        if (r7 >= r6) goto L46;
        r52.append(String.format(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-5550), new byte[]{-78, 112, -78, 100, -78, 101, -78, 14}), new Object[]{Byte.valueOf(r44[r7])}));     // Catch: Exception -> L66
        r7 = r7 + 1;     // Catch: Exception -> L66
        goto L44
    L46:
        r02.append(r52);     // Catch: Exception -> L66
    L47:
        r02.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15985), new byte[]{35, -93, 35, -94}));
        r02.append(((TelephonyManager) this.O0o0oOoOo0oOoO0o0O.getSystemService(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3205, new byte[]{31, 112, 31, 104, 31, 111, 31, 110, 31, 101}))).getDeviceId());     // Catch: Throwable -> L50
    L51:
        r02.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16468), new byte[]{1, 51, 1, 51}));
        r02.append(Build.SERIAL);     // Catch: Exception -> L67
    L53:
        r02.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20643), new byte[]{-13, -29, -13, -29}));
        String r2 = (String) Class.forName(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29748), new byte[]{-109, 57, -55, -62, -28, -78, -14, 25, -7, 90, -4, -13, -2, 41, -1, 8, 127, -4, -65, -70, 95, -54, 47, -95, -105, -128, -53, -113, -27, -118, -14, -102, 121, 18, 60, -17, 30, 45, -113, 64, 71, -25, 35, -82, 17, -105, -120, -122, -60, 16, -30, 89, -15, 109})).getDeclaredMethod(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15756, new byte[]{60, 12, 60, 14, 60, 31}), new Class[]{String.class}).invoke(null, new Object[]{com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1702, new byte[]{83, 69, 83, 88, 83, 25, 83, 85, 83, 66, 83, 94, 83, 91, 83, 83, 83, 25, 83, 81, 83, 94, 83, 89, 83, 80, 83, 82, 83, 69, 83, 71, 83, 69, 83, 94, 83, 89, 83, 67})});     // Catch: Exception -> L68
        if (r2 == null) goto L57;
        r02.append(r2);     // Catch: Exception -> L68
    L57:
        r0 = r02.toString();
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0oOoOo0Oo0Oo0O0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28045, new byte[]{116, -3, 116, -12, 116, -32, 116, -39, 116, -27, 116, -27, 116, -11, 116, -21, 116, -18, 116, -23, 116, -48, 116, -25, 116, -19}), r0);
    L50:
        r02.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 24338, new byte[]{98, 94, 98, 69, 98, 92, 98, 92}));
    L58:
        String r22 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0OoOo0oOoO0Oo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30430, new byte[]{-128, 84, -64, 102, -32, 108, 112, 90, 56, 112, 28, 96, -114, 110, 71, 100, 35, -17, 17, -83, 8, -65, -124, 4, -62, 87, 97, 119, 48, -21, 24, 41}));
        if (r22 != null) goto L62;
        byte[] r32 = new byte[32];
        new Random().nextBytes(r32);
        r22 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(r32);
        com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0oOoOo0Oo0Oo0O0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 2366, new byte[]{118, -121, 118, -114, 118, -102, 118, -93, 118, -119, 118, -101, 118, -105, 118, -100, 118, -104, 118, -101, 118, -86, 118, -128, 118, -100, 118, -103, 118, -108, 118, -98}), r22);
    L62:
        String r33 = String.valueOf(System.currentTimeMillis() / 1000);
        String r45 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26974, new byte[]{-113, -71, 71, -86, -93, -91, -47, -68, -24, -80, 116, 39, 58, 31, 29, 124, -114, -32, -57, 42, 99, -115, 49, -95, -104, -128, 76, 27, 38, 95, 19, 115, -119, -25, 68, -65, 34, 77, 17, 91, 8, -21, -124, 53, 66, 8, 33, 113, -112, -26, 72, 60, -92, 19, -46, 63, -23, 56, -12, -86, -6, 117});
        String r53 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(r0 + r45 + r33).substring(8, 12);
        HashMap r62 = new HashMap();
        r62.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1742), new byte[]{123, 29, 123, 63, 123, 63, 123, 57, 123, 44, 123, 40, 123, 113, 123, 16, 123, 61, 123, 50, 123, 59, 123, 41, 123, 61, 123, 59, 123, 57}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23206), new byte[]{-110, 71, 73, 118, 36, -94, -110, 4, 73, 109, 36, -67, -110, 50, -55, 76, 100, -87, 50, 56, 25, 25, 12, -94, 6, 103, 3, 28}));
        r62.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 20311, new byte[]{-30, 79, -30, 104, -30, 125, -30, 107, -30, 51, -30, 94, -30, 123, -30, 120, -30, 124, -30, 103}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32221), new byte[]{120, -55, 60, 56, -98, 65, -49, 96, -25, -2, -13, -75, 121, -51, -68, -62, 94, 86, 47, 13, -105, -84, 75, -31, -91, -42, -46, -62}));
        r62.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27588), new byte[]{108, -4, 54, 48, -101, 65, 77, -29, 38, -82, 19, 11, -119, -58, -60, -12, 98, 56, -79, 79, 88, -21, 44, 40}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22432), new byte[]{-108, -126, -108, -110, -108, -111, -108, -116, -108, -114, -108, -123, -108, -124, -108, -112, -108, -126, -108, -123, -108, -121, -108, -57, -108, -105, -108, -61, -108, -102, -108, -101, -108, -124, -108, -33, -108, -105, -108, -97, -108, -123, -108, -101, -108, -40, -108, -127, -108, -119, -108, -106, -108, -100, -108, -106, -108, -100, -108, -111, -108, -103, -108, -103, -108, -89}));
        r62.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10503, new byte[]{36, -14, 36, -24, 36, -17, 36, -32, 36, -20}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(O0o0oOoOo0oOoO0o0O(r0.getBytes())));
        r62.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26552, new byte[]{110, -6, 55, 40, 27, -56, 13, -76, -122, -122, 67, 70}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(O0o0oOoOo0oOoO0o0O(r22.getBytes())));
        r62.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-5934), new byte[]{60, -63, 30, 41, -113, 72, 71, -28, -93, -108, 81, -116, -88, -106}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 24937, new byte[]{-86, 125, -86, 100, -86, 110, -86, 117, -86, 120, -86, 111}));
        r62.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-19201), new byte[]{-74, 51, -74, 33, -74, 53, -74, 53, -74, 40, -74, 47, -74, 45}), r45);
        r62.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9919, new byte[]{91, 85, 91, 73, 91, 78, 91, 71, 91, 86, 91, 80, 91, 70, 91, 75, 91, 89}), r33);
        r62.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11194, new byte[]{92, 86, 92, 94, 92, 79, 92, 85}), r53);
        r62.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19578), new byte[]{89, 14, 89, 30, 89, 15, 89, 24, 89, 24, 89, 19, 89, 5}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28454), new byte[]{8, -6, -124, 87, 66, 6, -95, 44}));
        r62.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12573), new byte[]{-12, -34, -12, -49, -12, -35, -12, -53, -12, -52, -12, -58, -12, -46}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2127), new byte[]{105, -68, 105, -68, 105, -71, 105, -69}));
        return r62;
    }

    public String playerContent(String r4, String r5, List<String> r6) {
        StringBuilder r42 = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{97, -14, -80, -71, -40, 18, 108, 67, 54, 35, 27, 35, 13, -87, -122, -80, -61, 79, 97, -56, -80, -88, -40, 11, -20, 66, 118, 109, 59, 35, -99, -24, -50, -90, -25, 21, 115, -97, -71, -75, -36, -33, -18, 3, 119, 3, -69, -78}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29116, r42, r5);
        String r43 = O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{120, -67, 120, -2, 120, -96, 120, -26, 120, -85}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32753), r42);
        if (com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0o0O0oOoOoO0OoOo(r5) == true) goto L9;
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 29548;
        if (r5.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r0, new byte[]{48, -34, -104, 21, 76, 15, -90, 107, 83, 55})) == true) goto L9;
        HashMap r52 = oOo0Oo0oO0Oo0O0Oo0();
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15652);
        r52.remove(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r02, new byte[]{-89, -40, 83, -81, 41, -123, 20, -106, 10, 9, -123, 72, -62, -77, 97, 3, -80, -58, -40, 61, -20, 78, -10, 97, -5, 107, -3, -30, 126, -89}));
        int r03 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 31109;
        r52.remove(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r03, new byte[]{106, -87, 106, -123, 106, -124, 106, -98, 106, -113, 106, -124, 106, -98, 106, -57, 106, -66, 106, -109, 106, -102, 106, -113}));
        O0oOoOoO0O0O0O0o0O r62 = new O0oOoOoO0O0O0O0o0O();
        r62.o0OoOoOo0O0OoOoOo0(0);
        r62.o0o0o0O0O0OoO0oOo0(r43);
        r62.oO0o0O0O0o0o0oOo0o(r52);
        return r62.toString();
    L9:
        HashMap r44 = new HashMap();
        int r04 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 739;
        String r63 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r04, new byte[]{-57, 96, -57, 71, -57, 82, -57, 68, -57, 28, -57, 113, -57, 84, -57, 87, -57, 83, -57, 72});
        int r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17894);
        r44.put(r63, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{114, -34, 114, -45, 114, -46, 114, -112, 114, -54, 114, -52, 114, -50, 114, -40, 114, -101, 114, -25, 114, -61, 114, -61, 114, -45, 114, -15, 114, -61, 114, -62, 114, -126, 114, -99, 114, -127, 114, -104, 114, -121, 114, -104, 114, -117, 114, -126, 114, -23, 114, -51, 114, -55, 114, -45, 114, -39, 114, -101, 114, -30, 114, -52, 114, -7, 114, -18, 114, -16, 114, -9, 114, -3, 114, -72, 114, -86, 114, -85, 114, -68, 114, -76, 114, -46, 114, -18, 114, -2, 114, -64, 114, -1, 114, -13, 114, -12, 114, -23, 114, -3, 114, -62, 114, -32, 114, -22, 114, -92, 114, -72, 114, -85, 114, -75, 114, -77, 114, -88, 114, -77}));
        O0oOoOoO0O0O0O0o0O r64 = new O0oOoOoO0O0O0O0o0O();
        r64.o0OoOoOo0O0OoOoOo0(0);
        r64.o0o0o0O0O0OoO0oOo0(r5);
        r64.oO0o0O0O0o0o0oOo0o(r44);
        return r64.toString();
    }

    public String searchContent(String r4, boolean r5, String r6) {
        StringBuilder r52 = new StringBuilder();
        r52.append(this.O0OoO0OoOoOo0oO0oO);
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8764;
        r52.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{89, -124, 89, -53, 89, -39, 89, -63, 89, -127, 89, -34, 89, -59, 89, -36, 89, -116, 89, -44, 89, -109, 89, -114, 89, -47, 89, -55, 89, -63, 89, -117, 89, -38, 89, -44, 89, -35, 89, -54, 89, -48, 89, -41, 89, -39, 89, -49, 89, -42, 89, -45, 89, -61, 89, -45, 89, -33, 89, -121, 89, -123, 89, -124, 89, -77, 89, -68, 89, -74, 89, -8, 89, -18, 89, -23, 89, -24, 89, -79}));
        r52.append(r6);
        JsonObject r42 = O0O0o0OoOo0oO0oO0o.o0o0o0oOoO0oOo0OoO(com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{43, 34, -107, -11, 74, -91, -91, 93}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29836), r52, r4), null, o0OoO0oO0oOoO0O0oO())).getAsJsonObject();
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-177);
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(r6, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(O0OoO0OoOoOo0oO0oO(r42.getAsJsonArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[]{-99, 6, -99, 2, -99, 20, -99, 0})))), 999, 90, 999);
    }

    public String searchContent(String r3, boolean r4) {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11869);
        return searchContent(r3, r4, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r0, new byte[]{-47, 4}));
    }
}
