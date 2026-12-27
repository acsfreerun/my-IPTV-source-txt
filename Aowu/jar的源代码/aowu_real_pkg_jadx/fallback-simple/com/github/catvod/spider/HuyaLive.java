package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.O0OoOoO0OoO0o0O0Oo;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0o0oO0o0Oo0Oo;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0o0O0oOoOoO0OoOo;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class HuyaLive extends Spider {
    public static int O0o0oOoOo0oOoO0o0O = 1444101846;
    public JSONObject O0OoO0OoOoOo0oO0oO;

    public HuyaLive() {
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9360);
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{-57, 125, -57, 96, -57, 99, -57, 102, -57, 98, -57, 42, -57, 60, -57, 61, -57, 113, -57, 117, -57, 105, -57, 123, -57, 55, -57, 123, -57, 127, -57, 116, -57, 43, -57, 108, -57, 114, -57, 127, -57, 96, -57, 46, -57, 96, -57, 109, -57, 96});
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11315;
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{83, -97, 83, -125, 83, -125, 83, -121, 83, -124, 83, -51, 83, -40, 83, -40, 83, -128, 83, -128, 83, -128, 83, -39, 83, -97, 83, -126, 83, -114, 83, -106, 83, -39, 83, -108, 83, -104, 83, -102});
        StringBuilder r0 = new StringBuilder(75);
        r0.append("嚺嚪嚣嚵嚽囟嚣嚜嚔嚟嚗嚎嚍囓囏囍囒囓囐囑囖囕囍嚺嚫嚻嚸囁嚞嚌嚳嚈嚪嚶囶囦囦囮囤囥囪囫图嚶嚸嚹嚵嚾嚫嚢嚬囨嚙嚔嚀嚎团嚿嚺嚨嚠嚼囪囿嚜嚀嚅嚟嚆嚙嚁嚌嚃嚍嚑");
        String r02 = r0.toString();
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26428, r02);
    }

    public static String O0OoO0OoOoOo0oO0oO(JSONObject r12, ArrayList r13) {
        ArrayList r0 = new ArrayList();
        int r1 = r13.size();
        int r3 = 0;
    L4:
        if (r3 >= r1) goto L6;
        Object r5 = r13.get(r3);
        r3 = r3 + 1;
        JSONObject r52 = (JSONObject) r5;
        JSONObject r6 = new JSONObject();
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3016);
        String r7 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r8, new byte[]{120, 96, 120, 102, 120, 111, 120, 84, 120, 126, 120, 118, 120, 96});
        int r9 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11722);
        r6.put(r7, r12.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r9, new byte[]{88, 125, 88, 77, 88, 106, 88, 96, 88, 90, 88, 119, 88, 126, 88, 107})));
        int r82 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17504);
        String r72 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r82, new byte[]{29, 39, 29, 34, 29, 37, 29, 46, 29, 2, 29, 37, 29, 47, 29, 46, 29, 51});
        int r92 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17824;
        r6.put(r72, r12.optInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r92, new byte[]{103, -55, -77, -100, 89, -127, 44, -102, 22, 31, 11, 116, 5, -16, 2, -85, -127, 2, -64, -53})));
        int r83 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22686);
        String r73 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r83, new byte[]{43, 80, 21, -27, -118, -70, -59, 1, 98, -45, -79, 52, 88, -30, -84, 55, -42, 70, -21, 112});
        int r84 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24170;
        r6.put(r73, r12.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r84, new byte[]{32, 45, 16, 124, 8, 99, 4, 121, 2, 96, 1, 99, 0, -20, -128, 14, 64, 65, -96, 125, 80, 109})));
        int r93 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15840;
        String r85 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r93, new byte[]{-2, 56, -2, 59, -2, 47, -2, 56, -2, 41, -2, 35, -2, 58, -2, 42, -2, 50, -2, 20, -2, 43, -2, 39});
        int r94 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4178;
        r6.put(r85, r12.optLong(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r94, new byte[]{-83, -126, -83, -66, -83, -100, -83, -117, -83, -99, -83, -117, -83, -128, -83, -102, -83, -117, -83, -100, -83, -69, -83, -121, -83, -118})));
        int r86 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7298);
        String r87 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r86, new byte[]{-7, 71, -7, 76, -7, 69, -7, 74, -7, 74, -7, 65, -7, 72, -7, 109, -7, 64});
        int r10 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14868;
        r6.put(r87, r12.optLong(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r10, new byte[]{11, -112, 11, -65, 11, -108, 11, -99, 11, -110, 11, -110, 11, -103, 11, -112, 11, -75, 11, -104})));
        int r95 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 22006;
        String r88 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r95, new byte[]{-96, -78, -96, -76, -96, -93, -96, -126, -96, -87, -96, -96, -96, -81, -96, -81, -96, -92, -96, -83, -96, -120, -96, -91});
        int r102 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10014);
        r6.put(r88, r12.optLong(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r102, new byte[]{20, -16, 10, 29, 5, 82, -126, -15, -63, 10, 96, -52, 48, 51, 24, 71, -116, 122, -58, 111, -29, 105, 113, -53, 56, -91})));
        int r96 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16301;
        String r89 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r96, new byte[]{124, 40, 124, 34, 124, 56, 124, 27, 124, 60, 124, 34});
        int r103 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30870);
        r6.put(r89, r12.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r103, new byte[]{-81, -60, -81, -16, -81, -39, -81, -62, -81, -26, -81, -64, -81, -35})));
        int r97 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19154;
        String r810 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r97, new byte[]{-19, -14, -19, -7, -19, -32, -19, -42, -19, -2, -19, -27, -19, -5, -19, -48, -19, -13, -19, -7, -19, -5});
        int r104 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10854;
        r6.put(r810, r12.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r104, new byte[]{-1, -35, -1, -24, -1, -62, -1, -40, -1, -17, -1, -64, -1, -38, -1, -57, -1, -19, -1, -63, -1, -54, -1, -53})));
        int r98 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28097);
        String r811 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r98, new byte[]{10, -17, 10, -21, 10, -12, 10, -46, 10, -11, 10, -21});
        int r105 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18115;
        r6.put(r811, r12.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r105, new byte[]{-39, -95, -39, -102, -39, -66, -39, -95, -39, -121, -39, -96, -39, -66})));
        int r99 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 19552;
        String r812 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r99, new byte[]{-113, 67, -113, 70, -113, 90, -113, 105, -113, 65, -113, 90, -113, 68, -113, 111, -113, 76, -113, 70, -113, 68});
        int r106 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8140;
        r6.put(r812, r12.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r106, new byte[]{-124, 83, -124, 105, -124, 78, -124, 80, -124, 101, -124, 75, -124, 82, -124, 78, -124, 107, -124, 70, -124, 78, -124, 78})));
        int r910 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4781;
        String r813 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r910, new byte[]{65, 19, 32, -47, 16, 40, 8, 124, -124, 118, 66, 127, 33, 96});
        int r107 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26110;
        r6.put(r813, r52.optInt(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r107, new byte[]{-102, -113, -102, -91, -102, -115, -102, -111, -102, -80, -102, -126, -102, -108, -102, -124}), 0));
        int r911 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13931;
        String r814 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r911, new byte[]{-107, 84, 74, -14, 37, 57, -110, -12, 73, 50, -92, -35, -46, 49, -23, 100, 116, -12, 58, 39, -99, 64});
        int r912 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-3753);
        String r913 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r912, new byte[]{-71, 90, -71, 109, -71, 64, -71, 90, -71, 89, -71, 69, -71, 72, -71, 80, -71, 103, -71, 72, -71, 68, -71, 76});
        int r11 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10679;
        r6.put(r814, r52.optString(r913, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r11, new byte[]{23, -88, 49, 13})));
        StringBuilder r815 = new StringBuilder();
        int r914 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17323);
        String r74 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r914, new byte[]{-111, -48, 72, -107, -92, 1, 82, 71, 41, 106, -108, -31, -54, 39, -27, 90, 114, -33, -71, 41, -36, -55, 110, 55});
        int r915 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8750;
        r815.append(r52.optString(r74, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r915, new byte[]{-119, -97, 24, 59})));
        int r53 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5884;
        r815.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r53, new byte[]{-19, 38}));
        r815.append(oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(r6.toString().getBytes()));
        r0.add(r815.toString());
        goto L4
    L6:
        int r132 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16227);
        return TextUtils.join(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r132, new byte[]{6, -20}), r0);
    }

    public static void o0OoO0oO0oOoO0O0oO(ArrayList r4, LinkedHashMap r5, JSONArray r6) {
        int r0 = 0;
    L3:
        if (r6 == null) goto L16;
        if (r0 >= r6.length()) goto L23;
        JSONObject r1 = r6.optJSONObject(r0);
        if (r1 == null) goto L15;
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15367);
        String r2 = r1.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{-51, -34, -51, -24, -51, -58, -51, -35, -51, -39, -51, -60, -51, -54, -51, -45, -51, -21, -51, -59, -51, -54, -51, -61}));
        if (r2.isEmpty() == true) goto L15;
        if (r5.containsKey(r2) == true) goto L15;
        r5.put(r2, Boolean.TRUE);
        r4.add(r1);
    L15:
        r0 = r0 + 1;
        goto L3
    L23:
        return;
    }

    public String categoryContent(String r7, String r8, boolean r9, HashMap<String, String> r10) {
        int r92 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8685;
        String r72 = (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r10, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r92, new byte[]{-8, 26, -8, 21, -8, 27}), this.O0OoO0OoOoOo0oO0oO.optString(r7));
        StringBuilder r93 = new StringBuilder();
        int r102 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();
        int r103 = r102 ^ 1240;
        r93.append(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(r103, O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(79, "虯䍷ꇵ킰栓됊\uda37\ued23盱무\uddd6滾㜀ᯁඣ蚌䍘⇘邲젃\ue418\uf278祬볥\ude2b\uef44瞾㮸鶌亂Ꝇ폑\ue9e3璣㨞鵍컸\ue702珎릠\udc9d\uee52睞㯲鷳亀꜖反ꦐ咇ꨁ핞\uead1\uf527竔봧\udeeb\uef2d\uf7fa箴㶍Ẑ轜䟉⎿ᆈࢶ萗쉑愣タ顡䱄♰鍥짡\ue48b爅㤍")));
        r93.append(r72);
        JSONObject r94 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{113, 90, -72, -50, -36, 62, -18, 72, 119, 114, 59, -74}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22079, r93, r8), null, null));
        int r104 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3197;
        JSONObject r73 = r94.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r104, new byte[]{30, 99, 15, 98, -121, -11, -61, -95}));
        int r105 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29617;
        JSONArray r74 = r73.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r105, new byte[]{109, -6, 54, -82, -101, 19, -51, -46, 102, -86}));
        ArrayList r95 = new ArrayList();
        int r0 = 0;
    L4:
        if (r0 >= r74.length()) goto L10;
        JSONObject r1 = r74.getJSONObject(r0);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r2 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26678;
        r2.OoO0oOoO0O0Oo0oO0o(r1.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{7, 69, 7, 70, 7, 88, 7, 80, 7, 88, 7, 92, 7, 86, 7, 96, 7, 82, 7, 83, 7, 82})));
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29095);
        r2.oO0o0o0O0O0oOoOo0o(r1.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r32, new byte[]{-124, -2, 66, 37, 33, 81, -112, -32, 72, 38, 36, 64, 18, 103, 9, 106, 4, -16, -126, 43, 65, 78, 32, -2})));
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8324);
        r2.o0Oo0o0O0o0o0o0O0o(r1.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r5, new byte[]{-37, 98, -37, 115, -37, 97, -37, 119, -37, 112, -37, 122, -37, 100, -37, 126, -37, 118, -37, 108})));
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5278);
        String r12 = r1.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[]{-115, 27, 70, -40, -93, 47, 81, -52, 40, -70, -108, 40, -54, 90, -27, 111, -14, -29, -7, 50}));
        if (r12.isEmpty() == true) goto L8;
        r2.oO0oO0oOo0oO0oO0Oo(oO0O0O0O0oOoO0O0Oo.o0OoOoOo0O0OoOoOo0(Integer.parseInt(r12)));
    L8:
        r95.add(r2);
        r0 = r0 + 1;
        goto L4
    L10:
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(r8, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(r95), 0, 0, 0);
    }

    public String detailContent(List<String> r17) {
        String r1 = r17.get(0);
        StringBuilder r2 = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{-63, 26, -32, -51, -16, 40, 120, 94, -68, 100, 94, 49, 47, 42, 23, -83, 11, -84, -123, -112, -62, -34, -31, 16, 112, -55, -72, 39, 92, 78, 46, 57, 23, 104, 11, -22, 5, -81, 2, -50, 1, 19, -128, -39, 64, 63, 32, 70, -112, 114, 72, 37, 36, 117, 18, 106, 9, 113, -124, -65, 66, 45, 33, 29, -112, -36, 72, 33, -92, 82, 82, 119, 41, 47, 20, -32, -118, 45, 69, 28, 34, -32, 17, 58, -120, -53, 68, 52, 34, 64, -111, 120, -56, -17, -28, 23, 114, 77, -71, 126, -36, -27, -18, 98, -9, 80, -5, -2, -3, -89, -2, -119, 127, 27, -65, -35, -33, -31}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17414, r2, r1);
        String r12 = O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{26, -57, 13, 3, -122, -48, 67, 51, 33, -39, -112, -124, 72, 14, -92, 86, -46, 104, -23, 104, -12, -14, -6, 126, -3, 16}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9198, r2);
        O0OoOoO0OoO0o0O0Oo r3 = new O0OoOoO0OoO0o0O0Oo();
        r3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6676), new byte[]{-63, -95, -63, -122, -63, -109, -63, -123, -63, -35, -63, -80, -63, -107, -63, -106, -63, -110, -63, -119}), com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7923), O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(125, "\ude45\uef6b\uf7f8箨붌\ude9c\uef19瞓믫巁⻇靛쮕斉㊆ᤙ賟옲\ue359\uf1e4磫㰫鹦켹枽㏶駍䳁♃ጜ觉䒦ꈉ턅梭㑷ᨆ൫蚿䍰ꆋ탱\ue829瑄㩪鵡컣\ue714\uf3c4禲㲣ḝཎ\u07b2菻䇔ꃄ偗ꠏ퐨樯딯嫈괉훴\ueb1d痤㫸鵊仙ꜳ폆榳듋\uda32\ued5f盾묥巈껺흉\uebf7疲몟崙⻖霸쮁\ue5e6狟륍\udc94湭뜀\udba7淥㛕魒췪\ue6bd猈맖\udca9渄㜙ᮮ\u0dfe蛑䍝↊郪䡎ꑲ퉿楪뒩\uda72\ued15皨㭦鶔仼❙鎚䧪")));
        r3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4635), new byte[]{-37, -94, -37, -98, -37, -122, -37, -119, -37, -128, -37, -122}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23899, new byte[]{-24, 90, -24, 71, -24, 68, -24, 65, -24, 69, -24, 13, -24, 27, -24, 26, -24, 77, -24, 76, -24, 79, -24, 23, -24, 86, -24, 74, -24, 69, -24, 92, -24, 12, -24, 64, -24, 79, -24, 76}));
        int r4 = 14;
        r3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4467), new byte[]{18, -98, 18, -87, 18, -86, 18, -87, 18, -66, 18, -87, 18, -66}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-25955), new byte[]{-54, -119, 101, 4, -78, -52, 89, 44, 44, -35, -106, 109, 75, 4, -91, -70, 82, -67, -87, 18, -44, -59, -22, 119, 117, 68, -70, -29, -35, 50, 110, -60, -73, 124, 91, -54, -83, -69, -42, -121, 107, 90}));
        JSONObject r22 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r12, null, r3)).getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16118), new byte[]{51, 112, 51, 117, 51, 96, 51, 117}));
        JSONObject r32 = r22.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30005), new byte[]{-32, 125, -32, 126, -32, 96, -32, 104, -32, 96, -32, 100, -32, 110, -32, 67, -32, 107, -32, 98, -32, 104}));
        JSONObject r7 = r22.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20449, new byte[]{-108, -111, -108, -106, -108, -112, -108, -121, -108, -125, -108, -113}));
        JSONObject r23 = r22.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-24436), new byte[]{70, -65, -93, 0, -47, -62, 104, -65, -76, 41, 90, 87, 45, 111, 22, -20}));
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r9 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        if (r32 == null) goto L5;
        r9.o0OoO0o0Oo0o0o0OoO(r32.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15167), new byte[]{57, -1, -100, -95, -50, 7, 103, 89})));
    L5:
        if (r7 != null) goto L7;
        O0o0oOoOo0oOoO0o0O = 42;
        JSONArray r33 = null;
    L8:
        int r6 = 6;
        if (r7 == null) goto L11;
        JSONObject r122 = r7.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1178, new byte[]{51, 38, 51, 45, 51, 52}));
    L23:
        if (r122 != null) goto L35;
        int r14 = O0o0oOoOo0oOoO0o0O;
        if (O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r14, 112, 7, 1, r14) == 0) goto L27;
    L34:
        JSONArray r123 = null;
    L36:
        ArrayList r142 = new ArrayList();
        LinkedHashMap r15 = new LinkedHashMap();
        if (r23 == null) goto L42;
        String r24 = r23.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14269), new byte[]{-88, 45, -88, 38, -88, 59, -88, 29, -88, 46, -88, 59, -88, 42, -88, 6, -88, 33, -88, 41, -88, 32}));
        if (r24.isEmpty() == true) goto L42;
        o0OoO0oO0oOoO0O0oO(r142, r15, new JSONArray(r24));
    L42:
        if (r142.isEmpty() == false) goto L50;
        if (r7 == null) goto L50;
        JSONObject r25 = r7.optJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-18769), new byte[]{14, 56, 14, 50, 14, 40}));
        if (r25 != null) goto L47;
        JSONArray r26 = null;
    L48:
        o0OoO0oO0oOoO0O0oO(r142, r15, r26);
        goto L50
    L47:
        r26 = r25.optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17944, new byte[]{117, 53, 117, 39, 117, 49, 117, 33, 117, 2, 117, 48, 117, 51, 117, 33, 117, 54}));
    L50:
        if (r142.isEmpty() == false) goto L52;
        JSONObject r27 = new JSONObject();
        r27.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 27963, new byte[]{2, 14, 2, 57, 2, 20, 2, 14, 2, 13, 2, 17, 2, 28, 2, 4, 2, 51, 2, 28, 2, 16, 2, 24}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29346), new byte[]{81, -120, 116, 48}));
        r27.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13323), new byte[]{10, 109, -123, 64, 66, -24, -95, 52, 80, -14, -88, 49, 84, 92, 42, 113}), 0);
        r142.add(r27);
    L52:
        ArrayList r28 = new ArrayList();
        ArrayList r5 = new ArrayList();
        if (r123 == null) goto L89;
        int r72 = 0;
        int r11 = 0;
    L56:
        if (r72 >= r123.length()) goto L90;
        JSONObject r13 = r123.optJSONObject(r72);
        if (r13 == null) goto L88;
        byte[] r152 = new byte[r6];
        r152 = {x05ae: FILL_ARRAY_DATA  (LINE:1455), data: [-42, 1, -42, 6, -42, 24} // fill-array;
        if (r13.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21326, r152)).isEmpty() == true) goto L88;
        byte[] r153 = new byte[r4];
        r153 = {x05b6: FILL_ARRAY_DATA  (LINE:1463), data: [74, 2, 37, 84, -110, -10, -55, 24, 100, -33, 50, 35, -103, 76} // fill-array;
        String r62 = r13.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12489), r153));
        if (r33 == null) goto L76;
        int r132 = 0;
    L68:
        if (r132 >= r33.length()) goto L76;
        JSONObject r154 = r33.optJSONObject(r132);
        if (r154 == null) goto L75;
        if (r62.equals(r154.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18603), new byte[]{-31, -101, -31, -86, -31, -114, -31, -123, -31, -72, -31, -108, -31, -98, -31, -118}))) == false) goto L75;
    L77:
        if (r154 == null) goto L88;
        String r0 = r154.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28719), new byte[]{-116, 33, 70, 106, -93, 112, -47, -28, -24, -111, 116, 27, -70, 65, 93, 125}));
        if (r123.length() > 1) goto L82;
        String r02 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10462), new byte[]{36, 93, -8, 41, 39, 22, 59, -69});
    L87:
        r28.add(r02);
        r5.add(O0OoO0OoOoOo0oO0oO(r154, r142));
        r11 = r11 + 1;
        goto L88
    L82:
        String r42 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24083), new byte[]{118, 47, 30, -120, 27, -34, -22, 71});
        if (r0.isEmpty() == false) goto L85;
        String r03 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 30742, new byte[0]);
    L86:
        r02 = r42.concat(r03);
        goto L87
    L85:
        r03 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21414, new byte[]{106, -22}).concat(r0);
    L75:
        r132 = r132 + 1;
    L76:
        r154 = null;
    L88:
        r72 = r72 + 1;
        r4 = 14;
        r6 = 6;
    L90:
        if (r11 != 0) goto L108;
        if (r33 == null) goto L108;
        int r63 = 0;
    L94:
        if (r63 >= r33.length()) goto L108;
        JSONObject r04 = r33.optJSONObject(r63);
        if (r04 == null) goto L107;
        String r43 = r04.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26665, new byte[]{120, 58, 60, 103, 30, 118, 15, 103, 7, -48, -125, -69, 65, -111, 32, -107}));
        if (r33.length() > 1) goto L101;
        String r44 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20113, new byte[]{62, -110, -30, -25, 61, -37, 33, 119});
    L106:
        r28.add(r44);
        r5.add(O0OoO0OoOoOo0oO0oO(r04, r142));
        goto L107
    L101:
        String r73 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32144), new byte[]{-6, -62, 88, -2, 56, -27, 123, -38});
        if (r43.isEmpty() == false) goto L104;
        String r45 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1138), new byte[0]);
    L105:
        r44 = r73.concat(r45);
        goto L106
    L104:
        r45 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5242), new byte[]{105, 66}).concat(r43);
    L107:
        r63 = r63 + 1;
    L108:
        r9.oO0OoOoO0o0Oo0Oo0o(TextUtils.join(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28240), new byte[]{98, 88, -79, 26, -40, -69}), r28));
        r9.O0oOoO0O0Oo0OoOo0o(TextUtils.join(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24197), new byte[]{49, 13, -104, -80, -52, 110}), r5));
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(r9);
    L89:
        r11 = 0;
        goto L90
    L27:
        switch(((-198658401) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -796697177: goto L33;
            case -631351658: goto L32;
            case -198658401: goto L31;
            case 1767508528: goto L30;
            default: goto L28;
        };
    L28:
        int r124 = O0o0oOoOo0oOoO0o0O + 90;
    L29:
        O0o0oOoOo0oOoO0o0O = r124 & (-2);
        goto L34
    L30:
        r124 = ((O0o0oOoOo0oOoO0o0O + 202) & (-2)) + 166;
        goto L29
    L31:
        r124 = O0o0oOoOo0oOoO0o0O + 34;
        goto L29
    L32:
        r124 = O0o0oOoOo0oOoO0o0O + 28;
        goto L29
    L33:
        r124 = O0o0oOoOo0oOoO0o0O + 134;
        goto L29
    L35:
        r123 = r122.optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-191), new byte[]{-127, 1, -127, 24, -127, 2, -127, 27, -127, 1, -127, 37, -127, 3, -127, 5, -127, 1}));
        goto L36
    L11:
        if ((((O0o0oOoOo0oOoO0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) goto L13;
    L20:
        r122 = null;
        goto L23
    L13:
        switch((887919837 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -1740517763: goto L19;
            case -762243217: goto L18;
            case 683950199: goto L17;
            case 887919837: goto L16;
            default: goto L14;
        };
    L14:
        int r125 = O0o0oOoOo0oOoO0o0O + 246;
    L15:
        O0o0oOoOo0oOoO0o0O = r125 & (-2);
        goto L20
    L16:
        r125 = O0o0oOoOo0oOoO0o0O + 206;
        goto L15
    L17:
        r125 = O0o0oOoOo0oOoO0o0O + 120;
        goto L15
    L18:
        r125 = O0o0oOoOo0oOoO0o0O + 236;
        goto L15
    L19:
        r125 = ((O0o0oOoOo0oOoO0o0O + 246) & (-2)) + 210;
        goto L15
    L7:
        r33 = r7.optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1273), new byte[]{9, 64, 9, 66, 9, 83, 9, 68, 9, 117, 9, 83, 9, 65, 9, 68, 9, 71, 9, 98, 9, 70, 9, 79, 9, 65, 9, 99, 9, 69, 9, 94, 9, 70}));
        goto L8
    }

    public String homeContent(boolean r13) {
        ArrayList r132 = new ArrayList();
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27011;
        String r12 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{118, -3});
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6602);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO r0 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r12, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r3, new byte[]{9, 120, 24, 16, 12, -11, 20, -86}), null);
        int r14 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1712477548;
        if (r14 != (-1530608753)) goto L5;
        int r15 = O0o0oOoOo0oOoO0o0O + 210;
    L8:
        O0o0oOoOo0oOoO0o0O = r15 & (-2);
        r132.add(r0);
        switch(((-1967540199) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1967540199: goto L19;
            case -1644693466: goto L18;
            case -1406676135: goto L17;
            case 1719348013: goto L16;
            default: goto L14;
        };
    L14:
        int r16 = O0o0oOoOo0oOoO0o0O + 60;
    L15:
        O0o0oOoOo0oOoO0o0O = r16 & (-2);
        int r17 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4466);
        String r18 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r17, new byte[]{14, -77});
        byte[] r6 = {125, -16, -31, -27, -120, -1, 118, 5};
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27086;
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-182356588);
        if (r7 == (-1452158390)) goto L26;
        if (r7 == (-182356588)) goto L25;
        int r72 = O0o0oOoOo0oOoO0o0O + 150;
    L24:
        O0o0oOoOo0oOoO0o0O = r72 & (-2);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO r02 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r18, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r32, r6), null);
        switch((1781449426 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case 438258085: goto L34;
            case 469281748: goto L33;
            case 1781449426: goto L32;
            case 1893697849: goto L31;
            default: goto L29;
        };
    L29:
        int r19 = O0o0oOoOo0oOoO0o0O + 238;
    L30:
        O0o0oOoOo0oOoO0o0O = r19 & (-2);
        r132.add(r02);
        int r33 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31713);
        String r110 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r33, new byte[]{92, -71});
        byte[] r34 = {82, -97, 102, -16, 113, 39, 111, -14};
        int r62 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9246;
        int r73 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1269624807);
        if (r73 != (-1269624807)) goto L38;
        int r74 = O0o0oOoOo0oOoO0o0O + 18;
    L40:
        O0o0oOoOo0oOoO0o0O = r74 & (-2);
        r132.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r110, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r62, r34), null));
        int r111 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 893400346;
        if (r111 == (-1930405400)) goto L49;
        if (r111 == 893400346) goto L48;
        int r112 = O0o0oOoOo0oOoO0o0O + 212;
    L47:
        O0o0oOoOo0oOoO0o0O = r112 & (-2);
        byte[] r2 = {59, -41};
        int r113 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22723);
        int r35 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1864996456);
        if (r35 != (-1864996456)) goto L53;
        int r36 = O0o0oOoOo0oOoO0o0O + 216;
    L57:
        O0o0oOoOo0oOoO0o0O = r36 & (-2);
        String r114 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r113, r2);
        int r37 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17740);
        r132.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r114, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r37, new byte[]{41, -28, 119, -70, 69, -36, -39, 74}), null));
        this.O0OoO0OoOoOo0oO0oO = new JSONObject();
        LinkedHashMap r03 = new LinkedHashMap();
        ConcurrentHashMap r38 = new ConcurrentHashMap();
        CountDownLatch r5 = new CountDownLatch(r132.size());
        int r115 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 149797029;
        if (r115 == (-1948292120)) goto L70;
        if (r115 != 149797029) goto L65;
        int r116 = O0o0oOoOo0oOoO0o0O + 50;
    L67:
        O0o0oOoOo0oOoO0o0O = r116 & (-2);
        int r75 = r132.size();
        int r8 = 0;
        int r117 = 0;
    L73:
        if (r117 >= r75) goto L84;
        int r10 = r117 + 1;
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO r4 = (com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO) r132.get(r117);
        AwInit.O0o0oOoOo0oOoO0o0O.execute(new com.github.catvod.spider.merge.Oo0O0O0o0oOoO0o0Oo.o0OoO0oO0oOoO0O0oO(this, r38, r4, r5, 4));
        int r118 = O0o0oOoOo0oOoO0o0O;
        if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(r118, 58, 7, 1, r118) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) != 0) goto L81;
        int r119 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29362264);
        if (r119 == (-598629504)) goto L83;
        if (r119 == (-29362264)) goto L82;
        int r120 = O0o0oOoOo0oOoO0o0O + 144;
    L80:
        O0o0oOoOo0oOoO0o0O = r120 & (-2);
        goto L81
    L82:
        r120 = O0o0oOoOo0oOoO0o0O + 108;
        goto L80
    L83:
        r120 = O0o0oOoOo0oOoO0o0O + 246;
    L81:
        r117 = r10;
        goto L73
    L84:
        r5.await();
        int r121 = r132.size();
    L85:
        if (r8 >= r121) goto L100;
        Object r22 = r132.get(r8);
        r8 = r8 + 1;
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO r23 = (com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO) r22;
        if (r38.containsKey(r23.o0OoO0oO0oOoO0O0oO()) == false) goto L89;
        r03.put(r23.o0OoO0oO0oOoO0O0oO(), (List) r38.get(r23.o0OoO0oO0oOoO0O0oO()));
    L89:
        O0o0oOoOo0oOoO0o0O = 80;
        if ((com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7) != 0) goto L85;
        int r24 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1854872664);
        if (r24 != (-1854872664)) goto L94;
        int r25 = O0o0oOoOo0oOoO0o0O + 182;
    L96:
        O0o0oOoOo0oOoO0o0O = r25 & (-2);
        goto L85
    L94:
        if (r24 == (-495041177)) goto L97;
        r25 = O0o0oOoOo0oOoO0o0O + 252;
        goto L96
    L97:
        r25 = O0o0oOoOo0oOoO0o0O + 184;
        goto L96
    L100:
        return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(r132, r03);
    L65:
        if (r115 == 1948010287) goto L68;
        r116 = O0o0oOoOo0oOoO0o0O + 100;
        goto L67
    L68:
        r116 = O0o0oOoOo0oOoO0o0O + 172;
        goto L67
    L70:
        r116 = ((O0o0oOoOo0oOoO0o0O + 118) & (-2)) + 242;
        goto L67
    L53:
        if (r35 != (-1404930234)) goto L55;
        r36 = ((O0o0oOoOo0oOoO0o0O + 218) & (-2)) + 82;
        goto L57
    L55:
        if (r35 == 1929200884) goto L58;
        r36 = O0o0oOoOo0oOoO0o0O + 136;
        goto L57
    L58:
        r36 = O0o0oOoOo0oOoO0o0O + 180;
        goto L57
    L48:
        r112 = O0o0oOoOo0oOoO0o0O + 198;
        goto L47
    L49:
        r112 = ((O0o0oOoOo0oOoO0o0O + 162) & (-2)) + 170;
        goto L47
    L38:
        if (r73 == 1944684426) goto L41;
        r74 = O0o0oOoOo0oOoO0o0O + 126;
        goto L40
    L41:
        r74 = ((O0o0oOoOo0oOoO0o0O + 220) & (-2)) + 160;
        goto L40
    L31:
        r19 = O0o0oOoOo0oOoO0o0O + 110;
        goto L30
    L32:
        r19 = O0o0oOoOo0oOoO0o0O + 170;
        goto L30
    L33:
        r19 = ((O0o0oOoOo0oOoO0o0O + 162) & (-2)) + 48;
        goto L30
    L34:
        r19 = O0o0oOoOo0oOoO0o0O + 132;
        goto L30
    L25:
        r72 = O0o0oOoOo0oOoO0o0O + 204;
        goto L24
    L26:
        r72 = ((O0o0oOoOo0oOoO0o0O + 216) & (-2)) + 138;
        goto L24
    L16:
        r16 = ((O0o0oOoOo0oOoO0o0O + 72) & (-2)) + 154;
        goto L15
    L17:
        r16 = O0o0oOoOo0oOoO0o0O + 160;
        goto L15
    L18:
        r16 = O0o0oOoOo0oOoO0o0O + 104;
        goto L15
    L19:
        r16 = O0o0oOoOo0oOoO0o0O + 218;
        goto L15
    L5:
        if (r14 == (-125453732)) goto L10;
        if (r14 == 1712477548) goto L9;
        r15 = O0o0oOoOo0oOoO0o0O + 46;
        goto L8
    L9:
        r15 = O0o0oOoOo0oOoO0o0O + 162;
        goto L8
    L10:
        r15 = O0o0oOoOo0oOoO0o0O + 88;
        goto L8
    }

    public void init(Context r3, String r4) {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1510835859);
        if (r0 != (-1510835859)) goto L5;
        int r02 = O0o0oOoOo0oOoO0o0O + 118;
    L7:
        O0o0oOoOo0oOoO0o0O = r02 & (-2);
        super.init(r3, r4);
        return;
    L5:
        if (r0 == (-320490690)) goto L8;
        r02 = O0o0oOoOo0oOoO0o0O + 240;
        goto L7
    L8:
        r02 = ((O0o0oOoOo0oOoO0o0O + 68) & (-2)) + 210;
        goto L7
    }

    public String liveContent(String r2) {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2377);
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[0]);
    }

    public final O0o0oOoOo0oOoO0o0O oOo0Oo0oO0Oo0O0Oo0(String r11) {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 101518763;
        if (r0 == (-1123737201)) goto L8;
        if (r0 == 101518763) goto L7;
        int r02 = O0o0oOoOo0oOoO0o0O + 224;
    L6:
        O0o0oOoOo0oOoO0o0O = r02 & (-2);
        StringBuilder r03 = new StringBuilder();
        byte[] r1 = {85, 114, -86, -7, -43, 50, -22, -45, 117, 34, -70, -110, 93, 123, -82, -123, 87, 57, 43, -61, 21, -93, 10, -113, 5, 91, -126, -39, 65, 57, -96, -64, -48, 121, 104, 67, -76, 96, 90, 115, -83, 100, 86, -84, 43, 34, -107, -49, -54, -67, 101, 71, 50, -40, 25, 51, -116, -37, 70, 51, -93, 72, -47, -6, 104, -92, -76, 3, -38, 91, -19, 126, 118, -93, 59, 33, -99, -62, 78, -68, -89, 13, 83, -101, 41, -72, -108, -104, 74, 5, 37, 72, -110, -47, -55, 39, 100, -47, -78, 54, -39, 22, -20, -10, -10, 63, -5, 86, -3, -31, 126, -99, 63, 29, 31, -62, -113, -68, 71, -47};
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27782;
        switch((167250335 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1381042878: goto L16;
            case -540186566: goto L15;
            case 167250335: goto L14;
            case 1902390592: goto L13;
            default: goto L11;
        };
    L11:
        int r3 = O0o0oOoOo0oOoO0o0O + 196;
    L12:
        O0o0oOoOo0oOoO0o0O = r3 & (-2);
        r03.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, r1));
        switch(((-172834031) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -2002758318: goto L25;
            case -1644553157: goto L24;
            case -416614314: goto L23;
            case -172834031: goto L22;
            case 466027668: goto L21;
            default: goto L19;
        };
    L19:
        int r12 = O0o0oOoOo0oOoO0o0O + 216;
    L20:
        O0o0oOoOo0oOoO0o0O = r12 & (-2);
        r03.append(r11);
        int r13 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-918014221);
        if (r13 != (-918014221)) goto L29;
        int r14 = O0o0oOoOo0oOoO0o0O + 158;
    L33:
        O0o0oOoOo0oOoO0o0O = r14 & (-2);
        String r04 = r03.toString();
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 397903599;
        if (r15 != (-1510951949)) goto L40;
        int r16 = ((O0o0oOoOo0oOoO0o0O + 146) & (-2)) + 194;
    L43:
        O0o0oOoOo0oOoO0o0O = r16 & (-2);
        JSONObject r17 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r04, null, null));
        byte[] r05 = {-56, 106, 100, 102, 50, 119, -103, 96};
        int r32 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17140);
        switch(((-894119585) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O())) {
            case -894119585: goto L55;
            case -697188795: goto L54;
            case -626650132: goto L53;
            case 148041530: goto L52;
            case 932285552: goto L51;
            default: goto L49;
        };
    L49:
        int r4 = O0o0oOoOo0oOoO0o0O + 86;
    L50:
        O0o0oOoOo0oOoO0o0O = r4 & (-2);
        JSONArray r06 = r17.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r32, r05));
        ArrayList r18 = new ArrayList();
        int r33 = 0;
    L58:
        if (r06 == null) goto L111;
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1493911567;
        if (r5 == 1296454037) goto L65;
        if (r5 == 1493911567) goto L64;
        int r52 = O0o0oOoOo0oOoO0o0O + 138;
    L63:
        O0o0oOoOo0oOoO0o0O = r52 & (-2);
        if (r33 >= r06.length()) goto L111;
        JSONObject r53 = r06.optJSONObject(r33);
        if (r53 != null) goto L80;
        int r42 = O0o0oOoOo0oOoO0o0O;
        int r6 = r42 + 80;
        if ((com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ ((((r6 * (r42 + 80)) * 7) - 1) - r42)) == 0) goto L73;
    L98:
        r33 = r33 + 1;
        if ((((O0o0oOoOo0oOoO0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) != 0) goto L58;
        int r43 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-543721038);
        if (r43 == (-1960824942)) goto L109;
        if (r43 != (-543721038)) goto L104;
        int r44 = O0o0oOoOo0oOoO0o0O + 120;
    L106:
        O0o0oOoOo0oOoO0o0O = r44 & (-2);
        goto L58
    L104:
        if (r43 == 1498607918) goto L107;
        r44 = O0o0oOoOo0oOoO0o0O + 42;
        goto L106
    L107:
        r44 = O0o0oOoOo0oOoO0o0O + 32;
        goto L106
    L109:
        r44 = O0o0oOoOo0oOoO0o0O + 66;
        goto L106
    L73:
        switch((1496203058 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -2141318525: goto L79;
            case 311235632: goto L78;
            case 810787894: goto L77;
            case 1496203058: goto L76;
            default: goto L74;
        };
    L74:
        int r45 = O0o0oOoOo0oOoO0o0O + 206;
    L75:
        O0o0oOoOo0oOoO0o0O = r45 & (-2);
        goto L98
    L76:
        r45 = O0o0oOoOo0oOoO0o0O + 134;
        goto L75
    L77:
        r45 = ((O0o0oOoOo0oOoO0o0O + 66) & (-2)) + 72;
        goto L75
    L78:
        r45 = ((O0o0oOoOo0oOoO0o0O + 184) & (-2)) + 176;
        goto L75
    L79:
        r45 = ((O0o0oOoOo0oOoO0o0O + 220) & (-2)) + 94;
        goto L75
    L80:
        long r62 = (long) r53.optDouble(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28301), new byte[]{33, 122, -112, -25, 72, 35}), 0.0d);
        String r46 = r53.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24919, new byte[]{-52, 33, -52, 38, -52, 41, -52, 32, -52, 4, -52, 54, -52, 44, -52, 45, -52, 0, -52, 46, -52, 33, -52, 40}));
        if (r62 <= 0) goto L98;
        if (r46.isEmpty() == false) goto L95;
        int r47 = O0o0oOoOo0oOoO0o0O;
        int r63 = r47 + 18;
        if ((com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ ((((r63 * (r47 + 18)) * 7) - 1) - r47)) != 0) goto L98;
        switch((394636835 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -349551246: goto L94;
            case -313379286: goto L93;
            case -35120963: goto L92;
            case 394636835: goto L91;
            case 927658683: goto L90;
            default: goto L88;
        };
    L88:
        int r48 = O0o0oOoOo0oOoO0o0O + 140;
    L89:
        O0o0oOoOo0oOoO0o0O = r48 & (-2);
        goto L98
    L90:
        r48 = ((O0o0oOoOo0oOoO0o0O + 60) & (-2)) + 138;
        goto L89
    L91:
        r48 = O0o0oOoOo0oOoO0o0O + 50;
        goto L89
    L92:
        r48 = O0o0oOoOo0oOoO0o0O + 222;
        goto L89
    L93:
        r48 = ((O0o0oOoOo0oOoO0o0O + 32) & (-2)) + 40;
        goto L89
    L94:
        r48 = ((O0o0oOoOo0oOoO0o0O + 102) & (-2)) + 240;
        goto L89
    L95:
        if (r33 != 0) goto L97;
        this.O0OoO0OoOoOo0oO0oO.put(r11, String.valueOf(r62));
    L97:
        r18.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r46, String.valueOf(r62)));
        goto L98
    L64:
        r52 = O0o0oOoOo0oOoO0o0O + 46;
        goto L63
    L65:
        r52 = O0o0oOoOo0oOoO0o0O + 100;
    L111:
        return new O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 147, new byte[]{-10, 27, -5, 87, -3, -5}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26145), new byte[]{-63, 23, -63, 25, -63, 20}), r18);
    L51:
        r4 = O0o0oOoOo0oOoO0o0O + 30;
        goto L50
    L52:
        r4 = O0o0oOoOo0oOoO0o0O + 220;
        goto L50
    L53:
        r4 = ((O0o0oOoOo0oOoO0o0O + 106) & (-2)) + 240;
        goto L50
    L54:
        r4 = ((O0o0oOoOo0oOoO0o0O + 102) & (-2)) + 8;
        goto L50
    L55:
        r4 = O0o0oOoOo0oOoO0o0O + 112;
        goto L50
    L40:
        if (r15 == (-17497802)) goto L45;
        if (r15 == 397903599) goto L44;
        r16 = O0o0oOoOo0oOoO0o0O + 34;
        goto L43
    L44:
        r16 = O0o0oOoOo0oOoO0o0O + 76;
        goto L43
    L45:
        r16 = ((O0o0oOoOo0oOoO0o0O + 210) & (-2)) + 174;
        goto L43
    L29:
        if (r13 != 517714364) goto L31;
        r14 = ((O0o0oOoOo0oOoO0o0O + 30) & (-2)) + 250;
        goto L33
    L31:
        if (r13 == 1723453198) goto L34;
        r14 = O0o0oOoOo0oOoO0o0O + 24;
        goto L33
    L34:
        r14 = ((O0o0oOoOo0oOoO0o0O + 74) & (-2)) + 64;
        goto L33
    L21:
        r12 = ((O0o0oOoOo0oOoO0o0O + 240) & (-2)) + 200;
        goto L20
    L22:
        r12 = O0o0oOoOo0oOoO0o0O + 144;
        goto L20
    L23:
        r12 = ((O0o0oOoOo0oOoO0o0O + 20) & (-2)) + 24;
        goto L20
    L24:
        r12 = ((O0o0oOoOo0oOoO0o0O + 126) & (-2)) + 142;
        goto L20
    L25:
        r12 = O0o0oOoOo0oOoO0o0O + 136;
        goto L20
    L13:
        r3 = ((O0o0oOoOo0oOoO0o0O + 36) & (-2)) + 30;
        goto L12
    L14:
        r3 = O0o0oOoOo0oOoO0o0O + 128;
        goto L12
    L15:
        r3 = ((O0o0oOoOo0oOoO0o0O + 190) & (-2)) + 220;
        goto L12
    L16:
        r3 = ((O0o0oOoOo0oOoO0o0O + 100) & (-2)) + 68;
        goto L12
    L7:
        r02 = O0o0oOoOo0oOoO0o0O + 188;
        goto L6
    L8:
        r02 = ((O0o0oOoOo0oOoO0o0O + 206) & (-2)) + 38;
        goto L6
    }

    public String playerContent(String r29, String r30, List<String> r31) {
        JSONObject r0 = new JSONObject(oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(r30));
        String r2 = r0.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30951), new byte[]{73, -73, 73, -79, 73, -76, 73, -94, 73, -95, 73, -84, 73, -116, 73, -94, 73, -95, 73, -88}));
        long r4 = r0.optLong(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6917, new byte[]{-19, -36, -10, -92, -5, 14, -3, -58, -2, -65, -1, 3, 127, -62, 63, -66, 31, -97, 15, -93, 7, -110, -125, -103}));
        int r6 = r0.optInt(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10231), new byte[]{54, 8, 54, 2, 54, 28, 54, 59, 54, 15, 54, 27, 54, 9}), 0);
        String r9 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22506, new byte[]{-102, -79, -102, -83, -102, -83, -102, -87, -102, -29, -102, -10, -102, -10, -102, -82, -102, -84, -102, -87, -102, -9, -102, -79, -102, -84, -102, -96, -102, -72, -102, -9, -102, -70, -102, -74, -102, -76});
        byte[] r10 = MyCrypto.huyaWup(r2.getBytes(), oO0Oo0o0oO0o0Oo0Oo.o0o0oO0o0O0O0OoOo0());
        O0OoOoO0OoO0o0O0Oo r11 = new O0OoOoO0OoO0o0O0Oo();
        r11.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7552), new byte[]{30, -61, 30, -28, 30, -15, 30, -25, 30, -65, 30, -46, 30, -9, 30, -12, 30, -16, 30, -21}), com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26347), O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(75, "勤ﵧﻌ＋￬\ufffbﾾﾝ羔㾙ᾑ辈䞌⏓ᇌ࣏яȏį肿쁷怑〸顗책\ue652獑릨岰⸃靯쯽\ue5b4犃㥕\u1c8e蹬䜗ꎧ击⣕鑂쨟\ue573狨㤡\u1ccaา蝁䏵ꆦ탌\ue82d\uf46a縉絅㺯ἷ迓䞱⎆ᆇࣜяȐ脬삺\ue069瀓㠿鰽츽\ue73b玷맩")));
        r11.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14045, new byte[]{-113, 44, -113, 16, -113, 8, -113, 7, -113, 14, -113, 8}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11288), new byte[]{-1, -12, -1, -23, -1, -22, -1, -17, -1, -21, -1, -93, -1, -75, -1, -76, -1, -7, -1, -69, -1, -2, -1, -30, -1, -23, -1, -16, -1, -68, -1, -16, -1, -29, -1, -32}));
        r11.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15439), new byte[]{-54, 109, -27, 120, 114, -27, 57, 49, 28, -57, -114, 63, -57, 92, 99, -71, -79, -98, -40, -100, -20, 2, -10, 92}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26958), new byte[]{99, -101, 49, -115, 24, -114, -116, 19, 70, 86, 35, 124, -111, -18, -56, -77, 100, 10, 50, 94, 25, 118, -116, -93, 70, 62, -93, 14, 81, -26, -88, -67, -44, 20}));
        r11.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11770, new byte[]{-119, -73, -60, -105, -30, 31, -15, 89, -8, -20, 124, 42, -66, 85}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-491), new byte[]{50, 29, 50, 1, 50, 1, 50, 5, 50, 6, 50, 79, 50, 90, 50, 90, 50, 24, 50, 91, 50, 29, 50, 0, 50, 12, 50, 20, 50, 91, 50, 22, 50, 26, 50, 24, 50, 90}));
        byte[] r92 = O0O0o0OoOo0oO0oO0o.oOo0oOoOo0Oo0Oo0O0(r9, r10, r11).O0OoO0OoOoOo0oO0oO;
        if (r92 != null) goto L5;
        r92 = new byte[0];
    L5:
        String r102 = new String(MyCrypto.huyaWs(r92, oO0Oo0o0oO0o0Oo0Oo.o0o0oO0o0O0O0OoOo0()), StandardCharsets.UTF_8);
        LinkedHashMap r93 = new LinkedHashMap();
        String[] r13 = r102.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7828), new byte[]{6, 68}));
        int r14 = r13.length;
        int r15 = 0;
    L7:
        if (r15 >= r14) goto L17;
        String r7 = r13[r15];
        if (r7.isEmpty() == true) goto L15;
        int r3 = r7.indexOf(61);
        if (r3 >= 0) goto L14;
        r93.put(r7, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3480, new byte[0]));
        goto L15
    L14:
        r93.put(r7.substring(0, r3), r7.substring(r3 + 1));
    L15:
        r15 = r15 + 1;
        goto L7
    L17:
        if (r93.containsKey(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31199), new byte[]{56, -104, 56, -110})) == false) goto L46;
        String r1 = (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r93, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18192), new byte[]{-66, 126, -66, 105, -66, 100, -66, 109, -66, 120}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5685), new byte[]{-125, -93, -125, -65, -125, -80, -125, -87, -125, -112, -125, -66, -125, -82, -125, -109, -125, -90, -125, -70, -125, -92}));
        int r103 = Integer.parseInt((String) r93.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20237), new byte[]{-86, 53})));     // Catch: Exception -> L22
    L24:
        if (r103 != 103) goto L26;
        boolean r132 = true;
    L27:
        long r142 = System.currentTimeMillis() + r4;
        StringBuilder r8 = new StringBuilder();
        r8.append(r142);
        r8.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15796, new byte[]{79, -82}));
        r8.append(r1);
        r8.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14643), new byte[]{-96, -17}));
        r8.append(r103);
        String r32 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(r8.toString());
        long r18 = r4 & 4294967295L;
        long r72 = (r4 & (-4294967296L)) | (((r18 << 8) | (r18 >>> 24)) & 4294967295L);
        if (r132 == false) goto L30;
        long r22 = r4;
    L31:
        String r112 = oO0O0O0O0oOoO0O0Oo.oOo0Oo0oO0Oo0O0Oo0((String) r93.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18951), new byte[]{-71, 26, -36, -45})));
        String r42 = oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(r112).split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13885), new byte[]{-87, -109}))[0];
        String r5 = (String) r93.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28466), new byte[]{-100, -75, 78, 18, 39, 100, -109, -15, -55, -95, 100, -125}));
        StringBuilder r43 = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r42);
        r43.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8605), new byte[]{-2, 28}));
        r43.append(r22);
        r43.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8916, new byte[]{-119, 29}));
        r43.append(r2);
        r43.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14465, new byte[]{35, 51}));
        r43.append(r32);
        r43.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6352, new byte[]{-69, 109}));
        r43.append(r5);
        String r33 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(r43.toString());
        Random r44 = new Random();
        String r45 = String.valueOf((long) (((r44.nextDouble() + (((long) ((r44.nextDouble() + Long.parseLong(r5, 16)) * 1000.0d)) % 10000000000L)) * 1000.0d) % 4.294967295E9d));
        LinkedHashMap r73 = new LinkedHashMap();
        r73.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16099), new byte[]{29, 116, 29, 112, 29, 80, 29, 102, 29, 96, 29, 113, 29, 102, 29, 119}), r33);
        r73.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7963, new byte[]{113, -48, -72, -96, -36, 61, -18, 93, 119, 119, -69, -24}), r5);
        r73.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17443, new byte[]{100, 19, -78, 85, -39, 105, -20, -27, 118, 34}), String.valueOf(r142));
        r73.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4193, new byte[]{12, 118, 6, 126, -125, 124, 65, -14, 32, -92}), r1);
        r73.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30917), new byte[]{13, -112, 13, -126, 13, -106}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22903), new byte[]{64, -26}));
        r73.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10186), new byte[]{82, 124, 82, 105}), (String) r93.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27113, new byte[]{-72, -113, -72, -101})));
        r73.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14011, new byte[]{69, 56, 34, -62}), oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(r112));
        r73.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17424, new byte[]{125, 112}), String.valueOf(r103));
        if (r132 == false) goto L34;
        r73.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14908, new byte[]{91, -95, 91, -67, 91, -80}), String.valueOf(r4));
        r73.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21291), new byte[]{-103, -122, 76, -116, -90, 21, -45, 90}), r45);
    L35:
        StringBuilder r12 = new StringBuilder();
        Iterator r34 = r73.entrySet().iterator();
    L37:
        if (r34.hasNext() == false) goto L45;
        Map.Entry r46 = (Map.Entry) r34.next();
        if (r46.getValue() == null) goto L37;
        if (r12.length() <= 0) goto L44;
        r12.append('&');
    L44:
        r12.append((String) r46.getKey());
        r12.append('=');
        r12.append((String) r46.getValue());
        goto L37
    L45:
        r102 = r12.toString();
        goto L46
    L34:
        r73.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14952, new byte[]{-112, 78}), String.valueOf(r72));
        goto L35
    L30:
        r22 = r72;
        goto L31
    L26:
        r132 = false;
    L22:
        r103 = 0;
    L46:
        StringBuilder r16 = new StringBuilder();
        r16.append(r0.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-8958), new byte[]{37, 13, 37, 6, 37, 31, 37, 61, 37, 29, 37, 2})));
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{16, -87}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16229), r16, r2);
        r16.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11438, new byte[]{115, 10, 115, 67, 115, 74, 115, 81, 115, 31}));
        r16.append(r102);
        String r02 = O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{59, -35, 59, -103, 59, -106, 59, -100, 59, -102, 59, -99, 59, -64, 59, -50, 59, -59, 59, -58}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11893), r16);
        if (r6 <= 0) goto L49;
        r02 = O0OoO0OoOoOo0oO0oO.o0Oo0o0O0o0o0o0O0o(new byte[]{-30, 24, -30, 76, -30, 95, -30, 74, -30, 87, -30, 81, -30, 3}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29508, O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(r02), r6);
    L49:
        HashMap r17 = new HashMap();
        r17.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-27582), new byte[]{-20, -52, -20, -53, -20, -34, -20, -56, -20, -112, -20, -35, -20, -40, -20, -37, -20, -33, -20, -60}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8270), O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(75, "\u0d45ൕ൜ൊൂഠ൜ൣ൫ൠ൨൱൲ബരലഭബയമഩപല\u0d45ൔൄോൡ൳ൌ൷ൕ\u0d49ഉങങ\u0d11ഛചകഔഁ\u0d49േെൊുൔ൝\u0d53ഗ൦൫ൿ൱ഝീ\u0d45ൗൟൃകഀൣൿൺൠ൹൦ൾ൳ർ൲൮")));
        r17.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22959), new byte[]{24, -44, -116, 47, -58, 71, -29, 112, 113, -30, 56, -85}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5481), new byte[]{-8, -4, -4, 62, -2, 81, -1, 98, 127, -6, 63, -2, -97, -51, -49, -34, 103, -113, 51, -117, -103, -119, -52, -47, 102, 23, 51, 74, 25, -26, -116, -82, -58, 73, -29, 80, 113, -10, 56, -95}));
        O0oOoOoO0O0O0O0o0O r23 = new O0oOoOoO0O0O0O0o0O();
        r23.o0o0o0O0O0OoO0oOo0(r02);
        r23.oO0o0O0O0o0o0oOo0o(r17);
        return r23.toString();
    }

    public String searchContent(String r19, boolean r20, String r21) {
        if (r21.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18552), new byte[]{65, 74})) == false) goto L5;
        StringBuilder r2 = new StringBuilder();
        r2.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8332, new byte[]{33, 57, 33, 37, 33, 37, 33, 33, 33, 34, 33, 107, 33, 126, 33, 126, 33, 34, 33, 52, 33, 48, 33, 35, 33, 50, 33, 57, 33, 127, 33, 50, 33, 53, 33, 63, 33, 127, 33, 57, 33, 36, 33, 40, 33, 48, 33, 127, 33, 50, 33, 62, 33, 60, 33, 110, 33, 60, 33, 108, 33, 2, 33, 52, 33, 48, 33, 35, 33, 50, 33, 57, 33, 119, 33, 53, 33, 62, 33, 108, 33, 54, 33, 52, 33, 37, 33, 2, 33, 52, 33, 48, 33, 35, 33, 50, 33, 57, 33, 18, 33, 62, 33, 63, 33, 37, 33, 52, 33, 63, 33, 37, 33, 119, 33, 32, 33, 108}));
        r2.append(oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(r19));
        r2.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24718), new byte[]{-89, 53, -45, -4, 105, -83, -76, -122, -38, 76, 109, 8, 54, -70, 27, 56, 13, -102, -122, -25, -61, 79, -31, -64, 112, -93, -72, 29, 92, 11, 46, 54, 23, 56, -117, -96, -59, -81, -30, -120, 113, 6, -72, -35, 92, 47, 46, 90, -105, 118, 75, -1, 37, -96, 18, -33, -119, 65, 68, -98, 34, 46, 17, 65, -120, -32, 68, 56, 34, 24, -111, 32, 72, -71, 36, 98, -110, 81, -55, 101, -28, -23, -14, 54, -7, 86, -4, -84, -2, 120}));
        String r4 = null;
        JSONObject r22 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(r2.toString(), null, null)).optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28368, new byte[]{2, 65, 1, 124, 0, -1, 0, 54, -128, 76, 64, 127, -96, 123, -48, 97}));
        int r5 = 8;
        if (r22 != null) goto L9;
        JSONArray r6 = null;
    L10:
        if (r22 != null) goto L12;
        JSONArray r1 = null;
    L13:
        ArrayList r23 = new ArrayList();
        int r7 = 0;
    L15:
        if (r7 >= r6.length()) goto L42;
        JSONObject r8 = r6.getJSONObject(r7);
        String r9 = r8.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27232, new byte[]{-87, 0, -87, 7, -87, 8, -87, 1, -87, 60, -87, 17, -87, 2, -87, 18, -87, 10, -87, 11, -87, 3, -87, 31, -87, 3, -87, 5, -87, 29}));
        String r10 = r8.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13582, new byte[]{42, -48, 42, -41, 42, -40, 42, -47, 42, -20, 42, -37, 42, -33, 42, -60, 42, -51, 42, -47, 42, -39, 42, -55, 42, -40, 42, -50, 42, -48, 42, -41, 42, -55}));
        if (r10.isEmpty() == false) goto L19;
        r10 = r8.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20920, new byte[]{34, -81, 34, -88, 34, -89, 34, -82, 34, -109, 34, -65, 34, -95, 34, -96, 34, -83, 34, -113, 34, -93, 34, -82, 34, -95}));
    L19:
        long r11 = r8.optLong(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7770, new byte[]{-87, -64, -87, -35, -87, -45}));
        byte[] r14 = new byte[r5];
        r14 = {x02f2: FILL_ARRAY_DATA  (LINE:755), data: [-21, 72, -21, 72, -21, 88, -21, 85} // fill-array;
        long r13 = r8.optLong(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8936, r14));
        if (r1 != null) goto L22;
        String r3 = r4;
    L35:
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r42 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        if (r3 != null) goto L38;
    L39:
        r3 = r8.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11265, new byte[]{-14, 107, 121, 99, 60, -23, -98, 46, -49, 126, 103, -7, 51, -84}));
    L40:
        r42.OoO0oOoO0O0Oo0oO0o(r3);
        r42.oO0o0o0O0O0oOoOo0o(r10);
        r42.o0Oo0o0O0o0o0o0O0o(r9);
        r42.oO0oO0oOo0oO0oO0Oo(oO0O0O0O0oOoO0O0Oo.o0OoOoOo0O0OoOoOo0(r8.optInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1045, new byte[]{114, 92, -71, 124, -36, -29, 110, 34, 55, 124, 27, -27, -115, -89, -58, -112, 99, 19, -79, -43, -40, -125, 108, 13, -74, 88, -37, 110, 109, -29, -74, -78}), 0)));
        r23.add(r42);
        r7 = r7 + 1;
        r4 = null;
        r5 = 8;
        goto L15
    L38:
        if (r3.isEmpty() == false) goto L40;
    L22:
        int r15 = 0;
    L24:
        if (r15 >= r1.length()) goto L34;
        JSONObject r43 = r1.optJSONObject(r15);
        if (r43 == null) goto L33;
        if (r43.optLong(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10017, new byte[]{-41, -9, 107, -88, -75, -124})) != r11) goto L33;
        if (r43.optLong(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10798, new byte[]{111, -97, 111, -97, 111, -113, 111, -126})) != r13) goto L33;
        r3 = r43.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20355), new byte[]{-74, -68, -74, -96, -74, -93, -74, -96, -74, -107, -74, -94, -74, -84}));
    L33:
        r15 = r15 + 1;
        goto L24
    L34:
        r3 = null;
        goto L35
    L42:
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(r21, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(r23), 0, 20, 0);
    L12:
        r1 = r22.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31477), new byte[]{111, -29})).optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13390, new byte[]{-79, -34, -79, -43, -79, -39, -79, -55}));
        goto L13
    L9:
        r6 = r22.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23197), new byte[]{43, 18})).optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19682), new byte[]{115, -49, 115, -59, 115, -54, 115, -37}));
        goto L10
    L5:
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 167, new byte[0]);
    }

    public String searchContent(String r3, boolean r4) {
        int r1 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11385);
        return searchContent(r3, r4, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{116, 20}));
    }
}
