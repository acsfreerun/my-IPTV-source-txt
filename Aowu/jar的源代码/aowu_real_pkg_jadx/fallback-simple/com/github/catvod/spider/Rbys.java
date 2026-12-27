package com.github.catvod.spider;

import android.content.Context;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0o0oO0o0O0O0OoOo0;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0o0O0oOoOoO0OoOo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Rbys extends Spider {
    public static int O0o0oOoOo0oOoO0o0O = 525310392;
    public String O0OoO0OoOoOo0oO0oO;

    public Rbys() {
    }

    public static ArrayList O0OoO0OoOoOo0oO0oO(JSONArray r8) {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= r8.length()) goto L23;
        JSONObject r2 = r8.getJSONObject(r1);
        int r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16171;
        String r4 = r2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r5, new byte[]{106, -16, 106, -24, 106, -32, 106, -38, 106, -21, 106, -25}));
        if (r4.isEmpty() == true) goto L13;
        int r7 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15047);
        if (r4.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r7, new byte[]{81, 31})) == true) goto L13;
        oO0O0O0O0oOoO0O0Oo r52 = new oO0O0O0O0oOoO0O0Oo();
        r52.OoO0oOoO0O0Oo0oO0o(r4);
        int r72 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15462);
        r52.oO0o0o0O0O0oOoOo0o(r2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r72, new byte[]{11, -72, 11, -96, 11, -88, 11, -110, 11, -92, 11, -86, 11, -91, 11, -84})));
        int r73 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4820);
        String r42 = r2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r73, new byte[]{83, 28, 83, 5, 83, 14, 83, 53, 83, 26, 83, 3, 83, 9}));
        if (r42.isEmpty() == false) goto L12;
        int r74 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17442;
        r42 = r2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r74, new byte[]{3, 15, 3, 23, 3, 31, 3, 37, 3, 13, 3, 21, 3, 28, 3, 33, 3, 5, 3, 24, 3, 6, 3, 31, 3, 23}));
    L12:
        r52.o0Oo0o0O0o0o0o0O0o(r42);
        int r75 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20192);
        r52.oO0oO0oOo0oO0oO0Oo(r2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r75, new byte[]{-30, 98, -15, 101, -8, -31, 124, 29, 62, 83, 31, 117, 15, -27, -121, -91, -61, -112, -31, -102, 112, -117})));
        r0.add(r52);
    L13:
        r1 = r1 + 1;
        int r43 = O0o0oOoOo0oOoO0o0O;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r43, 90, 7, 1, r43) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) != 0) goto L4;
        switch(((-1190547280) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1190547280: goto L22;
            case -413678278: goto L21;
            case 209587458: goto L20;
            case 1146616709: goto L19;
            default: goto L17;
        };
    L17:
        int r22 = O0o0oOoOo0oOoO0o0O + 34;
    L18:
        O0o0oOoOo0oOoO0o0O = r22 & (-2);
        goto L4
    L19:
        r22 = O0o0oOoOo0oOoO0o0O + 238;
        goto L18
    L20:
        r22 = ((O0o0oOoOo0oOoO0o0O + 24) & (-2)) + 250;
        goto L18
    L21:
        r22 = ((O0o0oOoOo0oOoO0o0O + 12) & (-2)) + 254;
        goto L18
    L22:
        r22 = O0o0oOoOo0oOoO0o0O + 16;
        goto L18
    L23:
        return r0;
    }

    public static HashMap o0OoO0oO0oOoO0O0oO(HashMap r7) {
        switch(((-1510309718) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1732663438: goto L9;
            case -1533039590: goto L8;
            case -1510309718: goto L7;
            case 84547930: goto L6;
            default: goto L4;
        };
    L4:
        int r0 = O0o0oOoOo0oOoO0o0O + 100;
    L5:
        O0o0oOoOo0oOoO0o0O = r0 & (-2);
        long r02 = System.currentTimeMillis() / 1000;
        switch((1163766905 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1164834496: goto L17;
            case -758631267: goto L16;
            case 810225729: goto L15;
            case 1163766905: goto L14;
            default: goto L12;
        };
    L12:
        int r2 = O0o0oOoOo0oOoO0o0O + 38;
    L13:
        O0o0oOoOo0oOoO0o0O = r2 & (-2);
        String r03 = String.valueOf(r02);
        StringBuilder r1 = new StringBuilder();
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-993);
        String r3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{36, 76, 36, 28, 36, 11, 36, 75, 36, 25, 36, 21, 36, 31, 36, 73, 36, 8, 36, 9, 36, 67, 36, 78, 36, 2, 36, 31, 36, 18, 36, 18, 36, 73, 36, 17, 36, 72, 36, 73, 36, 11, 36, 24, 36, 2, 36, 11, 36, 8, 36, 24, 36, 20, 36, 24, 36, 79, 36, 12, 36, 77, 36, 24, 36, 76, 36, 28, 36, 78, 36, 8, 36, 11, 36, 23});
        switch(((-1453914193) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1775071444: goto L26;
            case -1453914193: goto L25;
            case -749631888: goto L24;
            case 674467819: goto L23;
            case 2067414686: goto L22;
            default: goto L20;
        };
    L20:
        int r42 = O0o0oOoOo0oOoO0o0O + 188;
    L21:
        O0o0oOoOo0oOoO0o0O = r42 & (-2);
        r1.append(r3);
        r1.append(r03);
        String r12 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(r1.toString());
        HashMap r32 = new HashMap();
        switch((962376241 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -91023242: goto L35;
            case 254905267: goto L34;
            case 962376241: goto L33;
            case 1720693077: goto L32;
            default: goto L29;
        };
    L29:
        int r22 = O0o0oOoOo0oOoO0o0O + 160;
    L30:
        int r23 = r22 & (-2);
    L31:
        O0o0oOoOo0oOoO0o0O = r23;
        byte[] r43 = {70, -115, 70, -106, 70, -101, 70, -109};
        int r24 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13640);
        switch((1750125963 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case 368194967: goto L44;
            case 837245203: goto L43;
            case 1683233474: goto L42;
            case 1750125963: goto L41;
            case 2022563132: goto L40;
            default: goto L38;
        };
    L38:
        int r5 = O0o0oOoOo0oOoO0o0O + 212;
    L39:
        O0o0oOoOo0oOoO0o0O = r5 & (-2);
        String r25 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r24, r43);
        switch(((-578326360) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1320756054: goto L53;
            case -756296593: goto L52;
            case -587693275: goto L51;
            case -578326360: goto L50;
            case -163654490: goto L49;
            default: goto L47;
        };
    L47:
        int r44 = O0o0oOoOo0oOoO0o0O + 114;
    L48:
        O0o0oOoOo0oOoO0o0O = r44 & (-2);
        r32.put(r25, r12);
        byte[] r13 = {-11, -117, 122, -106, 61, 18, 30, -38, 15, 44, -121, -37, 67, -74, 33, -122, -112, -123};
        int r26 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1099259517;
        if (r26 == (-1431562826)) goto L60;
        if (r26 == 1099259517) goto L59;
        int r27 = O0o0oOoOo0oOoO0o0O + 198;
    L58:
        O0o0oOoOo0oOoO0o0O = r27 & (-2);
        String r14 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22331, r13);
        int r28 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-822324457);
        if (r28 != (-822324457)) goto L64;
        int r29 = O0o0oOoOo0oOoO0o0O + 74;
    L68:
        O0o0oOoOo0oOoO0o0O = r29 & (-2);
        r32.put(r14, r03);
        if (r7 == null) goto L75;
        r32.putAll(r7);
    L75:
        return r32;
    L64:
        if (r28 != 608456241) goto L66;
        r29 = ((O0o0oOoOo0oOoO0o0O + 222) & (-2)) + 132;
        goto L68
    L66:
        if (r28 == 1491024425) goto L69;
        r29 = O0o0oOoOo0oOoO0o0O + 190;
        goto L68
    L69:
        r29 = O0o0oOoOo0oOoO0o0O + 158;
        goto L68
    L59:
        r27 = O0o0oOoOo0oOoO0o0O + 28;
        goto L58
    L60:
        r27 = ((O0o0oOoOo0oOoO0o0O + 248) & (-2)) + 20;
        goto L58
    L49:
        r44 = ((O0o0oOoOo0oOoO0o0O + 26) & (-2)) + 44;
        goto L48
    L50:
        r44 = O0o0oOoOo0oOoO0o0O + 228;
        goto L48
    L51:
        r44 = ((O0o0oOoOo0oOoO0o0O + 36) & (-2)) + 12;
        goto L48
    L52:
        r44 = O0o0oOoOo0oOoO0o0O + 64;
        goto L48
    L53:
        r44 = O0o0oOoOo0oOoO0o0O + 168;
        goto L48
    L40:
        r5 = ((O0o0oOoOo0oOoO0o0O + 216) & (-2)) + 246;
        goto L39
    L41:
        r5 = O0o0oOoOo0oOoO0o0O + 254;
        goto L39
    L42:
        r5 = ((O0o0oOoOo0oOoO0o0O + 50) & (-2)) + 150;
        goto L39
    L43:
        r5 = ((O0o0oOoOo0oOoO0o0O + 108) & (-2)) + 82;
        goto L39
    L44:
        r5 = O0o0oOoOo0oOoO0o0O + 180;
        goto L39
    L32:
        r23 = (O0o0oOoOo0oOoO0o0O + 76) & (-2);
        goto L31
    L33:
        r22 = O0o0oOoOo0oOoO0o0O + 138;
        goto L30
    L34:
        r22 = ((O0o0oOoOo0oOoO0o0O + 144) & (-2)) + 228;
        goto L30
    L35:
        r22 = O0o0oOoOo0oOoO0o0O + 26;
        goto L30
    L22:
        r42 = O0o0oOoOo0oOoO0o0O + 116;
        goto L21
    L23:
        r42 = ((O0o0oOoOo0oOoO0o0O + 172) & (-2)) + 82;
        goto L21
    L24:
        r42 = O0o0oOoOo0oOoO0o0O + 50;
        goto L21
    L25:
        r42 = O0o0oOoOo0oOoO0o0O + 68;
        goto L21
    L26:
        r42 = ((O0o0oOoOo0oOoO0o0O + 2) & (-2)) + 134;
        goto L21
    L14:
        r2 = O0o0oOoOo0oOoO0o0O + 88;
        goto L13
    L15:
        r2 = ((O0o0oOoOo0oOoO0o0O + 94) & (-2)) + 120;
        goto L13
    L16:
        r2 = O0o0oOoOo0oOoO0o0O + 10;
        goto L13
    L17:
        r2 = O0o0oOoOo0oOoO0o0O + 172;
        goto L13
    L6:
        r0 = ((O0o0oOoOo0oOoO0o0O + 34) & (-2)) + 204;
        goto L5
    L7:
        r0 = O0o0oOoOo0oOoO0o0O + 94;
        goto L5
    L8:
        r0 = O0o0oOoOo0oOoO0o0O + 122;
        goto L5
    L9:
        r0 = ((O0o0oOoOo0oOoO0o0O + 232) & (-2)) + 126;
        goto L5
    }

    public static HashMap oOo0Oo0oO0Oo0O0Oo0() {
        HashMap r0 = new HashMap();
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1045012935;
        if (r1 == (-378210231)) goto L11;
        if (r1 != 1045012935) goto L6;
        int r12 = O0o0oOoOo0oOoO0o0O + 84;
    L8:
        O0o0oOoOo0oOoO0o0O = r12 & (-2);
        byte[] r2 = {-89, -22, -89, -51, -89, -40, -89, -50, -89, -106, -89, -5, -89, -34, -89, -35, -89, -39, -89, -62};
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10809);
        switch((1589239874 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -849931161: goto L19;
            case 526458459: goto L18;
            case 645272763: goto L17;
            case 1589239874: goto L16;
            default: goto L14;
        };
    L14:
        int r3 = O0o0oOoOo0oOoO0o0O + 218;
    L15:
        O0o0oOoOo0oOoO0o0O = r3 & (-2);
        String r14 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r13, r2);
        int r22 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29720);
        r0.put(r14, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{-89, 67, -89, 70, -89, 70, -89, 91, -89, 92, -89, 89, -89, 7, -89, 68, -89, 79, -89, 66, -89, 73, -89, 8, -89, 74, -89, 68, -89, 67, -89, 80, -89, 83, -89, 83, -89, 82, -89, 69, -89, 65}));
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 12251;
        String r16 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r15, new byte[]{-102, 22, -102, 53, -102, 54, -102, 49, -102, 35, -102, 38, -102, 124, -102, 28, -102, 62, -102, 48, -102, 58, -102, 41, -102, 58, -102, 61, -102, 60});
        byte[] r23 = {61, 2, 61, 16, 61, 85, 61, 59, 61, 54, 61, 84, 61, 2, 61, 16, 61, 67, 61, 9, 61, 69, 61, 72, 61, 86, 61, 64};
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13961;
        int r4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1777988994);
        if (r4 != (-1777988994)) goto L23;
        int r42 = O0o0oOoOo0oOoO0o0O + 230;
    L27:
        O0o0oOoOo0oOoO0o0O = r42 & (-2);
        r0.put(r16, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, r23));
        return r0;
    L23:
        if (r4 != (-1147066513)) goto L25;
        r42 = O0o0oOoOo0oOoO0o0O + 236;
        goto L27
    L25:
        if (r4 == (-664193655)) goto L28;
        r42 = O0o0oOoOo0oOoO0o0O + 180;
        goto L27
    L28:
        r42 = O0o0oOoOo0oOoO0o0O + 206;
        goto L27
    L16:
        r3 = O0o0oOoOo0oOoO0o0O;
        goto L15
    L17:
        r3 = O0o0oOoOo0oOoO0o0O + 32;
        goto L15
    L18:
        r3 = ((O0o0oOoOo0oOoO0o0O + 108) & (-2)) + 128;
        goto L15
    L19:
        r3 = ((O0o0oOoOo0oOoO0o0O + 156) & (-2)) + 14;
        goto L15
    L6:
        if (r1 == 1753467149) goto L9;
        r12 = O0o0oOoOo0oOoO0o0O + 22;
        goto L8
    L9:
        r12 = ((O0o0oOoOo0oOoO0o0O + 120) & (-2)) + 170;
        goto L8
    L11:
        r12 = O0o0oOoOo0oOoO0o0O + 168;
        goto L8
    }

    public String categoryContent(String r7, String r8, boolean r9, HashMap<String, String> r10) {
        HashMap r92 = new HashMap();
        int r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14407);
        r92.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{73, -111, 73, -99, 73, -105, 73, -125, 73, -66, 73, -119, 73, -121}), r7);
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17947;
        String r1 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r22, new byte[]{-35, 18, -18, -42, 119, 50, -69, -58, 93, -93});
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22230);
        r92.put(r1, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{1, -102, 1, -104}));
        int r32 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 32439;
        r92.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r32, new byte[]{19, -23, 19, -7, 19, -4, 19, -1}), r8);
        Iterator<Map.Entry<String, String>> r102 = r10.entrySet().iterator();
    L4:
        if (r102.hasNext() == false) goto L19;
        Map.Entry<String, String> r23 = r102.next();
        String r33 = r23.getKey();
        int r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20776);
        if (r33.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r5, new byte[]{-30, 51, -30, 47, -30, 32, -30, 48, -30, 60, -30, 55})) == false) goto L8;
        int r34 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-8235);
        r33 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r34, new byte[]{-109, -107, -109, -102, -109, -105, -109, -123, -109, -123});
    L8:
        r92.put(r33, r23.getValue());
        int r35 = O0o0oOoOo0oOoO0o0O;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r35, 70, 7, 1, r35) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) != 0) goto L4;
        switch((78820484 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1101374479: goto L18;
            case -356210803: goto L17;
            case 78820484: goto L16;
            case 1346143381: goto L15;
            case 1557428052: goto L14;
            default: goto L12;
        };
    L12:
        int r24 = O0o0oOoOo0oOoO0o0O + 218;
    L13:
        O0o0oOoOo0oOoO0o0O = r24 & (-2);
        goto L4
    L14:
        r24 = ((O0o0oOoOo0oOoO0o0O + 162) & (-2)) + 94;
        goto L13
    L15:
        r24 = O0o0oOoOo0oOoO0o0O + 22;
        goto L13
    L16:
        r24 = O0o0oOoOo0oOoO0o0O + 14;
        goto L13
    L17:
        r24 = ((O0o0oOoOo0oOoO0o0O + 160) & (-2)) + 212;
        goto L13
    L18:
        r24 = ((O0o0oOoOo0oOoO0o0O + 64) & (-2)) + 204;
        goto L13
    L19:
        StringBuilder r72 = new StringBuilder();
        r72.append(this.O0OoO0OoOoOo0oO0oO);
        JSONObject r93 = new JSONObject(O0O0o0OoOo0oO0oO0o.oO0o0o0OoOo0oO0o0O(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{90, 31, 90, 70, 90, 3, 90, 31, 90, 88, 90, 95, 90, 93, 90, 85, 90, 31, 90, 68, 90, 73, 90, 64, 90, 85, 90, 111, 90, 67, 90, 85, 90, 81, 90, 66, 90, 83, 90, 88}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24943), r72), o0OoO0oO0oOoO0O0oO(r92), oOo0Oo0oO0Oo0O0Oo0()).o0OoO0oO0oOoO0O0oO());
        int r103 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3814;
        JSONObject r73 = r93.getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r103, new byte[]{-37, 3, -37, 6, -37, 19, -37, 6}));
        int r94 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14379);
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(r8, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(O0OoO0OoOoOo0oO0oO(r73.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r94, new byte[]{-111, -27, -111, -31, -111, -8, -111, -2})))), 9999, 90, 999999);
    }

    public String detailContent(List<String> r17) {
        HashMap r1 = new HashMap();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17655);
        r1.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{79, -107, 79, -116, 79, -121, 79, -68, 79, -118, 79, -121}), r17.get(0));
        StringBuilder r22 = new StringBuilder();
        r22.append(this.O0OoO0OoOoOo0oO0oO);
        JSONObject r23 = new JSONObject(O0O0o0OoOo0oO0oO0o.oO0o0o0OoOo0oO0o0O(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{14, 19, 14, 74, 14, 15, 14, 19, 14, 84, 14, 83, 14, 81, 14, 89, 14, 19, 14, 74, 14, 83, 14, 88, 14, 99, 14, 88, 14, 89, 14, 72, 14, 93, 14, 85, 14, 80, 14, 79}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 4483, r22), o0OoO0oO0oOoO0O0oO(r1), oOo0Oo0oO0Oo0O0Oo0()).o0OoO0oO0oOoO0O0oO());
        int r12 = 8;
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2405;
        JSONObject r24 = r23.getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{-64, -64, -64, -60, -64, -46, -64, -58}));
        oO0O0O0O0oOoO0O0Oo r5 = new oO0O0O0O0oOoO0O0Oo();
        r5.OoO0oOoO0O0Oo0oO0o(r17.get(0));
        int r62 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15548);
        r5.oO0o0o0O0O0oOoOo0o(r24.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r62, new byte[]{-83, 40, -83, 49, -83, 58, -83, 1, -83, 48, -83, 63, -83, 51, -83, 59})));
        int r63 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28073);
        r5.oO0O0O0O0oOoO0O0Oo(r24.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r63, new byte[]{-124, -8, 66, 63, -95, 83, 80, -12, -88, 23, -44, 74, 106, 115, 53, 100, 26, -31})));
        int r64 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13014);
        r5.o0o0o0O0O0OoO0oOo0(r24.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r64, new byte[]{127, 90, 127, 67, 127, 72, 127, 115, 127, 85, 127, 73, 127, 77, 127, 94})));
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7639;
        r5.o0o0o0OoOo0o0oO0oO(r24.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r0, new byte[]{-86, 6, -86, 31, -86, 20, -86, 47, -86, 17, -86, 2, -86, 21, -86, 17})));
        int r65 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24647;
        r5.oO0oO0oOo0oO0oO0Oo(r24.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r65, new byte[]{-19, 34, -19, 58, -19, 50, -19, 8, -19, 34, -19, 52, -19, 63, -19, 50, -19, 46, -19, 54, -19, 45})));
        int r66 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10452;
        r5.o0OoO0o0Oo0o0o0OoO(r24.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r66, new byte[]{-91, 1, -46, -44, -23, 57, -12, -15, -6, 54, 125, 72, -66, -31, 95, 37, -81, -41})));
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16985;
        r5.o0OoOoOo0O0OoOoOo0(r24.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r02, new byte[]{-13, 120, -13, 96, -13, 104, -13, 82, -13, 110, -13, 98, -13, 122, -13, 108, -13, 101, -13, 115, -13, 107, -13, 119})));
        int r67 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13838;
        String r03 = r24.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r67, new byte[]{41, -57, 41, -33, 41, -41, 41, -19, 41, -42, 41, -37, 41, -39, 41, -62, 41, -36, 41, -42, 41, -49}));
        if (r03.isEmpty() == true) goto L5;
        r5.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(r03).oO0Oo0o0oO0o0Oo0Oo());
    L5:
        int r04 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13244);
        JSONArray r05 = r24.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r04, new byte[]{-94, 54, -94, 47, -94, 36, -94, 31, -94, 48, -94, 44, -94, 33, -94, 57, -94, 31, -94, 44, -94, 41, -94, 51, -94, 52}));
        oOoO0O0O0o0oOoOoO0 r25 = new oOoO0O0O0o0oOoOoO0(0);
        int r68 = 0;
    L7:
        if (r68 >= r05.length()) goto L32;
        JSONObject r7 = r05.getJSONObject(r68);
        byte[] r8 = new byte[r12];
        r8 = {x03fc: FILL_ARRAY_DATA  (LINE:1021), data: [-63, -114, 96, -104, 48, 27, 24, 90} // fill-array;
        String r82 = r7.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22792, r8));
        StringBuilder r9 = new StringBuilder();
        int r11 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9560;
        r9.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r11, new byte[]{-47, 3, 90, 49}));
        r68 = r68 + 1;
        r9.append(r68);
        int r10 = 2;
        int r122 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11500);
        r9.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r122, new byte[]{29, 6}));
        r9.append(r82);
        String r83 = O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{13, -55}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11888), r9);
        byte[] r92 = new byte[r12];
        r92 = {x0416: FILL_ARRAY_DATA  (LINE:1047), data: [122, -72, 122, -66, 122, -93, 122, -67} // fill-array;
        JSONArray r93 = r7.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10065), r92));
        ArrayList r112 = new ArrayList();
        int r123 = 0;
    L10:
        if (r123 >= r93.length()) goto L22;
        JSONObject r13 = r93.getJSONObject(r123);
        JSONObject r14 = new JSONObject();
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29930);
        String r16 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r15, new byte[]{65, -23, 65, -18, 65, -16});
        int r152 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 23489;
        r14.put(r16, r13.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r152, new byte[]{-64, -97, -64, -104, -64, -122})));
        byte[] r18 = new byte[r10];
        r18 = {x042e: FILL_ARRAY_DATA  (LINE:1071), data: [-38, -70} // fill-array;
        String r19 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18885, r18);
        int r153 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1394;
        r14.put(r19, r7.optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r153, new byte[]{-30, -37, -30, -53, -30, -37, -30, -37, -30, -54, -30, -15, -30, -40, -30, -34, -30, -49, -30, -47})));
        byte[] r110 = new byte[r10];
        r110 = {x0442: FILL_ARRAY_DATA  (LINE:1091), data: [-70, -74} // fill-array;
        String r111 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 19833, r110);
        int r154 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 24742;
        r14.put(r111, r7.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r154, new byte[]{53, -119, 53, -98, 53, -99, 53, -98, 53, -119, 53, -98, 53, -119})));
        byte[] r113 = new byte[r10];
        r113 = {x0454: FILL_ARRAY_DATA  (LINE:1109), data: [-66, 14} // fill-array;
        String r114 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1444), r113);
        int r155 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27573);
        r14.put(r114, r7.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r155, new byte[]{-28, -118, -28, -98})));
        o0o0oO0o0O0O0OoOo0 r115 = new o0o0oO0o0O0O0OoOo0();
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22666;
        r115.o0OoO0oO0oOoO0O0oO = r13.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r3, new byte[]{67, 70, 33, -11, -112, -89, -56, 0}));
        r115.oOo0Oo0oO0Oo0O0Oo0 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(r14.toString().getBytes());
        r112.add(r115);
        r123 = r123 + 1;
        O0o0oOoOo0oOoO0o0O = 122;
        if ((28 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) != 0) goto L21;
        int r116 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 573660510;
        if (r116 != 573660510) goto L16;
        int r117 = O0o0oOoOo0oOoO0o0O + 148;
    L18:
        O0o0oOoOo0oOoO0o0O = r117 & (-2);
        goto L21
    L16:
        if (r116 == 783255097) goto L19;
        r117 = O0o0oOoOo0oOoO0o0O + 92;
        goto L18
    L19:
        r117 = ((O0o0oOoOo0oOoO0o0O + 136) & (-2)) + 200;
    L21:
        r10 = 2;
        goto L10
    L22:
        r25.o0OoO0oO0oOoO0O0oO(r83, r112);
        O0o0oOoOo0oOoO0o0O = 24;
        if ((40 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) != 0) goto L31;
        switch(((-1091964503) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1314908087: goto L30;
            case -1091964503: goto L26;
            case 948565165: goto L29;
            case 1928292715: goto L28;
            default: goto L26;
        };
    L26:
        int r118 = O0o0oOoOo0oOoO0o0O + 134;
    L27:
        O0o0oOoOo0oOoO0o0O = r118 & (-2);
        goto L31
    L28:
        r118 = O0o0oOoOo0oOoO0o0O + 118;
        goto L27
    L29:
        r118 = ((O0o0oOoOo0oOoO0o0O + 174) & (-2)) + 128;
        goto L27
    L30:
        r118 = ((O0o0oOoOo0oOoO0o0O + 248) & (-2)) + 34;
    L31:
        r12 = 8;
        goto L7
    L32:
        oO0o0O0O0o0o0oOo0o r06 = r25.oOo0Oo0oO0Oo0O0Oo0();
        r5.oO0OoOoO0o0Oo0Oo0o(r06.oOo0Oo0oO0Oo0O0Oo0);
        r5.O0oOoO0O0Oo0OoOo0o(r06.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(r5);
    }

    public String homeContent(boolean r20) {
        int r1 = 18;
        switch(((-658793325) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -658793325: goto L9;
            case 67053348: goto L8;
            case 1617796794: goto L7;
            case 1780094274: goto L6;
            default: goto L4;
        };
    L4:
        int r0 = O0o0oOoOo0oOoO0o0O + 18;
    L5:
        O0o0oOoOo0oOoO0o0O = r0 & (-2);
        StringBuilder r02 = new StringBuilder();
        r02.append(this.O0OoO0OoOoOo0oO0oO);
        byte[] r3 = {22, 74, -117, 68, -59, -86, 98, -29, 49, 18, 24, -54, 12, 41, 6, 73, -125, 57, -63, -1, 96, -86, 48, 18, -104, 110, 76, 108, -90, 117, 83, 118, -87, -26};
        int r4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4742);
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1878291871;
        if (r5 == 577434681) goto L16;
        if (r5 == 1878291871) goto L15;
        int r52 = O0o0oOoOo0oOoO0o0O + 214;
    L14:
        O0o0oOoOo0oOoO0o0O = r52 & (-2);
        String r32 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, r3);
        int r53 = 2;
        switch(((-1173864721) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1541272743: goto L24;
            case -1173864721: goto L23;
            case -317283957: goto L22;
            case -62853099: goto L21;
            default: goto L19;
        };
    L19:
        int r42 = O0o0oOoOo0oOoO0o0O + 166;
    L20:
        O0o0oOoOo0oOoO0o0O = r42 & (-2);
        r02.append(r32);
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1085691814;
        if (r33 != (-1227134543)) goto L28;
        int r34 = O0o0oOoOo0oOoO0o0O + 44;
    L31:
        O0o0oOoOo0oOoO0o0O = r34 & (-2);
        String r35 = null;
        JSONObject r43 = new JSONObject(O0O0o0OoOo0oO0oO0o.oO0o0o0OoOo0oO0o0O(r02.toString(), o0OoO0oO0oOoO0O0oO(null), oOo0Oo0oO0Oo0O0Oo0()).o0OoO0oO0oOoO0O0oO());
        int r7 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5692;
        JSONObject r44 = r43.getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r7, new byte[]{-46, 89, 105, 127, 52, -5, -102, 38}));
        int r6 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14290;
        JSONArray r03 = r44.getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r6, new byte[]{-112, 2, -112, 6, -112, 31, -112, 25}));
        ArrayList r45 = new ArrayList();
        LinkedHashMap r62 = new LinkedHashMap();
        int r8 = 0;
    L37:
        if (r8 >= r03.length()) goto L91;
        JSONObject r9 = r03.getJSONObject(r8);
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12097);
        String r11 = r9.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[]{-51, -50, 102, -92, -77, 30, -39, -46, -20, -124, 118, 4, 59, 82}));
        byte[] r122 = new byte[r1];
        r122 = {x02de: FILL_ARRAY_DATA  (LINE:735), data: [-33, 28, -33, 16, -33, 26, -33, 14, -33, 51, -33, 3, -33, 15, -33, 2, -33, 5} // fill-array;
        r45.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r11, r9.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17460), r122)), r35));
        ArrayList r123 = new ArrayList();
        Iterator<String> r13 = r9.keys();
    L40:
        if (r13.hasNext() == false) goto L75;
        String r14 = r13.next();
        Object r15 = r9.get(r14);
        if ((r15 instanceof JSONArray) == false) goto L62;
        JSONArray r16 = (JSONArray) r15;
        if (r16.length() <= r53) goto L62;
        ArrayList r36 = new ArrayList();
        int r54 = 0;
    L47:
        if (r54 >= r16.length()) goto L58;
        String r72 = r16.optString(r54);
        if (r72 == null) goto L56;
        if (r72.isEmpty() == true) goto L56;
        int r152 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1532);
        if (r72.equals(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r152, new byte[]{50, -91, 33, 14})) == true) goto L56;
        r36.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r72, r72));
    L56:
        r54 = r54 + 1;
        goto L47
    L58:
        if (r36.isEmpty() == true) goto L62;
        O0OoO0OoOoOo0oO0oO.o0o0o0O0O0OoO0oOo0(r14, r14, r36, r123);
    L62:
        if ((((O0o0oOoOo0oOoO0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) != 0) goto L67;
        switch(((-570152431) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -1944338731: goto L73;
            case -570152431: goto L72;
            case -307273829: goto L70;
            case 26891838: goto L69;
            case 1876033016: goto L68;
            default: goto L65;
        };
    L65:
        int r17 = O0o0oOoOo0oOoO0o0O + 20;
    L66:
        O0o0oOoOo0oOoO0o0O = r17 & (-2);
        goto L67
    L68:
        r17 = O0o0oOoOo0oOoO0o0O + 14;
        goto L66
    L69:
        r17 = ((O0o0oOoOo0oOoO0o0O + 212) & (-2)) + 36;
        goto L66
    L70:
        int r18 = (O0o0oOoOo0oOoO0o0O + 52) & (-2);
    L71:
        r17 = r18 + 182;
        goto L66
    L72:
        r17 = O0o0oOoOo0oOoO0o0O + 10;
        goto L66
    L73:
        r18 = O0o0oOoOo0oOoO0o0O;
    L67:
        r53 = 2;
        goto L40
    L75:
        if (r123.isEmpty() == true) goto L77;
        r62.put(r11, r123);
    L77:
        r8 = r8 + 1;
        O0o0oOoOo0oOoO0o0O = 20;
        if ((com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22) != 0) goto L89;
        int r19 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1620598767);
        if (r19 == (-1775031449)) goto L88;
        if (r19 != (-1620598767)) goto L83;
        int r110 = O0o0oOoOo0oOoO0o0O + 96;
    L85:
        O0o0oOoOo0oOoO0o0O = r110 & (-2);
        goto L89
    L83:
        if (r19 == 374362375) goto L86;
        r110 = O0o0oOoOo0oOoO0o0O + 32;
        goto L85
    L86:
        r110 = ((O0o0oOoOo0oOoO0o0O + 158) & (-2)) + 126;
        goto L85
    L88:
        r110 = ((O0o0oOoOo0oOoO0o0O + 126) & (-2)) + 80;
    L89:
        r1 = 18;
        r35 = null;
        r53 = 2;
        goto L37
    L91:
        return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(r45, r62);
    L28:
        if (r33 == 142535609) goto L33;
        if (r33 == 1085691814) goto L32;
        r34 = O0o0oOoOo0oOoO0o0O + 242;
        goto L31
    L32:
        r34 = O0o0oOoOo0oOoO0o0O + 60;
        goto L31
    L33:
        r34 = O0o0oOoOo0oOoO0o0O + 98;
        goto L31
    L21:
        r42 = O0o0oOoOo0oOoO0o0O + 2;
        goto L20
    L22:
        r42 = O0o0oOoOo0oOoO0o0O + 16;
        goto L20
    L23:
        r42 = O0o0oOoOo0oOoO0o0O + 116;
        goto L20
    L24:
        r42 = O0o0oOoOo0oOoO0o0O + 70;
        goto L20
    L15:
        r52 = O0o0oOoOo0oOoO0o0O + 62;
        goto L14
    L16:
        r52 = ((O0o0oOoOo0oOoO0o0O + 102) & (-2)) + 128;
        goto L14
    L6:
        r0 = ((O0o0oOoOo0oOoO0o0O + 128) & (-2)) + 176;
        goto L5
    L7:
        r0 = O0o0oOoOo0oOoO0o0O + 118;
        goto L5
    L8:
        r0 = ((O0o0oOoOo0oOoO0o0O + 234) & (-2)) + 150;
        goto L5
    L9:
        r0 = O0o0oOoOo0oOoO0o0O + 240;
        goto L5
    }

    public String homeVideoContent() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.O0OoO0OoOoOo0oO0oO);
        JSONObject r1 = new JSONObject(O0O0o0OoOo0oO0oO0o.oO0o0o0OoOo0oO0o0O(O0OoO0OoOoOo0oO0oO.Oo0O0o0oO0o0oOoOo0(new byte[]{121, -93, 121, -6, 121, -65, 121, -93, 121, -8, 121, -11, 121, -4, 121, -23, 121, -93, 121, -8, 121, -26, 121, -45, 121, -6, 121, -29, 121, -24}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9821), r0), o0OoO0oO0oOoO0O0oO(null), oOo0Oo0oO0Oo0O0Oo0()).o0OoO0oO0oOoO0O0oO());
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12934);
        JSONObject r12 = r1.getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{-59, 87, -59, 83, -59, 69, -59, 81}));
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16724);
        JSONArray r22 = r12.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{105, -66, -76, -113, -38, 30}));
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 12112;
        JSONArray r02 = r12.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r32, new byte[]{-94, -34, -47, 54, 104, -61, -76, 38}));
        ArrayList r13 = new ArrayList();
        if (r22 == null) goto L5;
        r13.addAll(O0OoO0OoOoOo0oO0oO(r22));
    L5:
        if (r02 == null) goto L8;
        r13.addAll(O0OoO0OoOoOo0oO0oO(r02));
    L8:
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(r13);
    }

    public void init(Context r4, String r5) {
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1981547784;
        if (r0 != (-431380111)) goto L5;
        int r02 = ((O0o0oOoOo0oOoO0o0O + 10) & (-2)) + 200;
    L8:
        O0o0oOoOo0oOoO0o0O = r02 & (-2);
        super.init(r4, r5);
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(r5);
        return;
    L5:
        if (r0 == 719938735) goto L10;
        if (r0 == 1981547784) goto L9;
        r02 = O0o0oOoOo0oOoO0o0O + 74;
        goto L8
    L9:
        r02 = O0o0oOoOo0oOoO0o0O + 32;
        goto L8
    L10:
        r02 = ((O0o0oOoOo0oOoO0o0O + 242) & (-2)) + 68;
        goto L8
    }

    public String playerContent(String r8, String r9, List<String> r10) {
        JSONObject r82 = new JSONObject(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(r9));
        String r102 = r82.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7545), new byte[]{16, -28, 16, -30, 16, -1}));
        HashMap r0 = new HashMap();
        if (r82.has(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4313), new byte[]{71, 23})) == false) goto L8;
        if (r82.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 3385, new byte[]{124, -126})).isEmpty() == true) goto L8;
        r0.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22489), new byte[]{105, -36, 52, -94, 26, 5, 13, 84, 6, -22, -125, 41, 65, -44}), r82.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5544, new byte[]{71, -122})));
    L8:
        if (r82.has(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18201), new byte[]{33, -117})) == false) goto L13;
        if (r82.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22046), new byte[]{-84, 24})).isEmpty() == true) goto L13;
        r0.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19582, new byte[]{-77, 96, -77, 71, -77, 82, -77, 68, -77, 28, -77, 113, -77, 84, -77, 87, -77, 83, -77, 72}), r82.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18138, new byte[]{-15, -15})));
    L13:
        if (com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0o0O0oOoOoO0OoOo(r102) == false) goto L15;
    L37:
        O0oOoOoO0O0O0O0o0O r83 = new O0oOoOoO0O0O0O0o0O();
        r83.o0OoOoOo0O0OoOoOo0(0);
        r83.o0o0o0O0O0OoO0oOo0(r102);
        r83.oO0o0O0O0o0o0oOo0o(r0);
        return r83.toString();
    L15:
        if (r82.has(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5278), new byte[]{-115, 31})) == false) goto L37;
        if ((r82.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8267), new byte[]{73, -87})) instanceof JSONArray) == false) goto L37;
        JSONArray r84 = r82.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24673), new byte[]{71, 76}));
    L35:
        e = e;
    L36:
        e.printStackTrace();
        goto L37
    L20:
        if (r84.length() <= 0) goto L37;
        int r1 = 0;
    L22:
        if (r1 >= r84.length()) goto L37;
        JSONObject r5 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r84.optString(r1) + r102, null, r0));     // Catch: Exception -> L35
        String r2 = r5.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26952, new byte[]{25, -115, 12, -114, -122, 18}));     // Catch: Exception -> L35
        if (r2.isEmpty() == false) goto L41;
        r1 = r1 + 1;
        goto L22
    L41:
        String r85 = r5.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16405, new byte[]{105, 19, 105, 6}));     // Catch: Exception -> L31
        if (r85.isEmpty() == true) goto L33;
        r0.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31724), new byte[]{80, -102, 80, -67, 80, -88, 80, -66, 80, -26, 80, -117, 80, -82, 80, -83, 80, -87, 80, -78}), r85);     // Catch: Exception -> L31
    L33:
        r102 = r2;
    L31:
        e = e;
        r102 = r2;
        goto L36
    }

    public String searchContent(String r4, boolean r5, String r6) {
        HashMap r52 = new HashMap();
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4785;
        String r0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{115, 43, 115, 47, 115, 40, 115, 45, 115, 55});
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 5250;
        r52.put(r0, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[]{19, 73, 19, 75}));
        int r2 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7797);
        r52.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{17, -92, 17, -75, 17, -77, 17, -79}), r6);
        int r22 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8325;
        r52.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{41, 124, 41, 115, 41, 108, 41, 99, 41, 124, 41, 96, 41, 117}), r4);
        StringBuilder r42 = new StringBuilder();
        r42.append(this.O0OoO0OoOoOo0oO0oO);
        JSONObject r53 = new JSONObject(O0O0o0OoOo0oO0oO0o.oO0o0o0OoOo0oO0o0O(O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{-89, 64, -89, 24, -89, 94, -89, 67, -89, 3, -89, 5, -89, 4, -89, 13, -89, 72, -89, 21, -89, 0, -89, 5, -89, 17, -89, 1, -89, 9}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27748, r42), o0OoO0oO0oOoO0O0oO(r52), oOo0Oo0oO0Oo0O0Oo0()).o0OoO0oO0oOoO0O0oO());
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 30546;
        JSONObject r43 = r53.getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r13, new byte[]{-54, 68, -54, 65, -54, 84, -54, 65}));
        int r02 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14100);
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(r6, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(O0OoO0OoOoOo0oO0oO(r43.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r02, new byte[]{-110, -25, 73, 44, 36, -47, -110, 37})))), 0, 0, 0);
    }

    public String searchContent(String r3, boolean r4) {
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3298);
        return searchContent(r3, r4, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{-3, 120}));
    }
}
