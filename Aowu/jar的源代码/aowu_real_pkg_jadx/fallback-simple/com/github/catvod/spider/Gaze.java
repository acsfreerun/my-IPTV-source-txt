package com.github.catvod.spider;

import android.content.Context;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.crawler.SpiderDebug;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0o0oO0o0O0O0OoOo0;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import com.github.catvod.spider.merge.o0o0O0oOo0o0o0O0O0.OoO0oO0O0oO0O0oO0o;
import com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0Oo0o0oO0o0Oo0Oo;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oO0o0O0O0o0o0oOo0o;
import com.github.catvod.spider.merge.oOoOo0oOo0OoO0oOo0.oOoO0O0O0o0oOoOoO0;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Gaze extends Spider {
    public static String O0o0oOoOo0oOoO0o0O = null;
    public static int O0oOoOoO0O0O0O0o0O = 1127004196;
    public LinkedHashMap O0OoO0OoOoOo0oO0oO;

    static {
        int r0 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26274);
        O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r0, new byte[]{8, 107, -124, 117, -62, 116, 97, 112, 48, -13, 24, 122, 12, 15, -122, 63, 67, 111, -95, -27, -48, -72, 104, 4, 52, 30, -102, 106, -51, 105, 102, -30});
    }

    public Gaze() {
        this.O0OoO0OoOoOo0oO0oO = oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(O0o0oOoOo0oOoO0o0O);
    }

    public static String o0OoO0oO0oOoO0O0oO(String r6) {
        if (r6.isEmpty() == false) goto L5;
        return r6;
    L5:
        StringBuilder r0 = new StringBuilder();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8307);
        String[] r62 = r6.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r2, new byte[]{35, -107}));
        int r1 = r62.length;
        int r22 = 0;
    L6:
        if (r22 >= r1) goto L18;
        String r3 = r62[r22].trim();
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3457;
        if (r3.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[]{12, 49, 12, 23, 12, 63, 12, 35, 12, 41, 12, 113})) == true) goto L16;
        int r42 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17489;
        if (r3.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r42, new byte[]{-106, 33, 75, 115, -91, -30, -46, -92, 105, 14, -76, -41, -38, 55, 109, 17})) == true) goto L16;
        if (r0.length() <= 0) goto L15;
        int r43 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11676;
        r0.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r43, new byte[]{-17, -19, -9, -53}));
    L15:
        r0.append(r3);
    L16:
        r22 = r22 + 1;
        goto L6
    L18:
        return r0.toString();
    }

    public static byte[] oOo0Oo0oO0Oo0O0Oo0(JSONObject r2) {
        String r22 = oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(r2.toString().getBytes(StandardCharsets.UTF_8));
        int r1 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21212);
        return oO0Oo0o0oO0o0Oo0Oo.O0OoO0OoOoOo0oO0oO(r22, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r1, new byte[]{104, 109, -76, 100, 90, 120, 45, 100}), null);
    }

    public static Object[] proxy(Map<String, String> r9) {
        String r92 = O0o0oOoOo0oOoO0o0O + oO0O0O0O0oOoO0O0Oo.O0oOoOoO0O0O0O0o0O(r9.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14930), new byte[]{101, -125, 101, -123, 101, -104})));
        String[] r2 = r92.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1798, new byte[]{18, -69}));
        String r22 = oO0O0O0O0oOoO0O0Oo.oOo0Oo0oO0Oo0O0Oo0(r2[r2.length - 1].replace(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25706), new byte[]{-63, 78}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23783, new byte[]{-84, 63, -42, 63, -21, 68})));
        byte[] r93 = O0O0o0OoOo0oO0oO0o.O0OoO0oO0oO0o0o0o0(r92, Collections.singletonMap(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23396), new byte[]{-44, -118, -22, 28, 117, 82, -70, -23, 93, 96, -82, -25, 87, 52, -85, -52, -43, -70, -22, -98}), com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15859), O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(125, "ᄳᄑᄄᄗᄒᄒᄟᅑᅋᅐᅎᅞᅖᄩᄗᄐᄚᄑᄉᄍᅞᄰᄪᅞᅏᅎᅐᅎᅅᅞᄩᄗᄐᅈᅊᅅᅞᄆᅈᅊᅗᅞᄿᄎᄎᄒᄛᄩᄛᄜᄵᄗᄊᅑᅋᅍᅉᅐᅍᅈᅞᅖᄵᄶᄪᄳᄲᅒᅞᄒᄗᄕᄛᅞᄹᄛᄝᄕᄑᅗᅞᄽᄖᄌᄑᄓᄛᅑᅏᅊᅆᅐᅎᅐᅎᅐᅎᅞᄭᄟᄘᄟᄌᄗᅑᅋᅍᅉᅐᅍᅈᅞᄻᄚᄙᅑᅏᅊᅆᅐᅎᅐᅎᅐᅎ")))).body().bytes();
        JSONObject r3 = new JSONObject();
        r3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8665, new byte[]{-112, 62, -112, 39, -112, 56, -112, 34, -112, 36, -112, 34, -112, 38, -112, 42, -112, 40, -112, 37}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28386), new byte[]{81, -116, 81, -128, 81, -128}));
        r3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13159, new byte[]{-28, -13, -28, -4, -28, -16, -28, -8}), r22);
        r3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29870, new byte[]{-15, 114, -8, -22, 124, 49, 62, 67}), oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(r93));
        return new Object[]{200, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28285, new byte[]{-115, 92, -115, 77, -115, 77, -115, 81, -115, 84, -115, 94, -115, 92, -115, 73, -115, 84, -115, 82, -115, 83, -115, 18, -115, 75, -115, 83, -115, 89, -115, 19, -115, 92, -115, 77, -115, 77, -115, 81, -115, 88, -115, 19, -115, 80, -115, 77, -115, 88, -115, 90, -115, 72, -115, 79, -115, 81}), new ByteArrayInputStream(oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(oOo0Oo0oO0Oo0O0Oo0(r3)))};
    }

    public final HashMap O0OoO0OoOoOo0oO0oO() {
        HashMap r0 = new HashMap(this.O0OoO0OoOoOo0oO0oO);
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18179;
        String r1 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r2, new byte[]{69, -80, 34, -106, -111, 18, -56, -54, -28, 58, -14, 65, 121, 99, 60, -90, 30, 17, 15, 91, -121, -31, -61, -83});
        int r3 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 4492;
        r0.put(r1, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{16, 82, 16, 67, 16, 67, 16, 95, 16, 90, 16, 80, 16, 82, 16, 71, 16, 90, 16, 92, 16, 93, 16, 28, 16, 75, 16, 30, 16, 68, 16, 68, 16, 68, 16, 30, 16, 85, 16, 92, 16, 65, 16, 94, 16, 30, 16, 70, 16, 65, 16, 95, 16, 86, 16, 93, 16, 80, 16, 92, 16, 87, 16, 86, 16, 87, 16, 8, 16, 19, 16, 80, 16, 91, 16, 82, 16, 65, 16, 64, 16, 86, 16, 71, 16, 14, 16, 102, 16, 103, 16, 117, 16, 30, 16, 11}));
        int r12 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31690);
        r0.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r12, new byte[]{14, -19, 14, -48, 14, -53, 14, -59, 14, -53, 14, -52}), O0o0oOoOo0oOoO0o0O);
        return r0;
    }

    public String categoryContent(String r8, String r9, boolean r10, HashMap<String, String> r11) {
        HashMap r102 = new HashMap();
        int r2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21035);
        r102.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r2, new byte[]{-5, 48, -5, 58, -5, 48, -5, 44, -5, 52}), r8);
        int r82 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30291;
        String r83 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r82, new byte[]{-115, 7, 70, -42, -93, 53, -47, -40, 104, -72, -76, 31, -38, 71, -19, 99});
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4484;
        String r12 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r1, new byte[]{26, 25, 26, 22, 26, 25, 26, 2, 26, 30, 26, 5, 26, 0, 26, 10});
        int r4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5459;
        r102.put(r83, (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r11, r12, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r4, new byte[]{-80, -53, -80, -57, -80, -60})));
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23231;
        String r84 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r13, new byte[]{61, -30, 61, -9, 61, -15, 61, -55, 61, -9, 61, -28, 61, -28, 61, -51, 61, -53});
        int r42 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11207;
        String r3 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r42, new byte[]{-73, -112, 91, -118, -83, -98, 86, -104});
        int r43 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19354;
        r102.put(r84, (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r11, r3, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r43, new byte[]{124, -65, 124, -77, 124, -80})));
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 30115;
        r102.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r32, new byte[]{42, -92, 42, -75, 42, -77, 42, -79}), r9);
        int r92 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17961;
        String r85 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r92, new byte[]{13, 74, 13, 86, 13, 75, 13, 77});
        int r93 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19576);
        String r94 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r93, new byte[]{69, 0, 69, 28, 69, 1, 69, 7});
        int r44 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25291;
        r102.put(r85, (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r11, r94, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r44, new byte[]{-97, 71, -49, -23, 103, -88, 51, -121, 25, -121, 12, -100, -122, 8, -61, 87, -31, -14, -16, -86})));
        int r95 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6993;
        String r86 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r95, new byte[]{57, -25, -100, -81, -50, 3, 103, 69, -77, -11});
        int r33 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25534;
        String r96 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r33, new byte[]{106, -24, 53, 40, -102, -64, -51, 36, -26, -59});
        int r45 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13516;
        r102.put(r86, (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r11, r96, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r45, new byte[]{-81, 23, -81, 27, -81, 24})));
        int r97 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29428);
        String r87 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r97, new byte[]{105, -79, 105, -83, 105, -77, 105, -86, 105, -92});
        int r14 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16727;
        String r98 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r14, new byte[]{-20, 117, -20, 108, -20, 97, -20, 124});
        int r15 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28978;
        r102.put(r87, (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r11, r98, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r15, new byte[0])));
        int r88 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21930);
        String r89 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r88, new byte[]{-6, -88, -6, -75, -6, -78, -6, -96, -6, -90});
        int r99 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19432);
        String r910 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r99, new byte[]{88, -12, -84, 35, -42, 66, 107, 99, -75, -5});
        int r16 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18498);
        r102.put(r89, (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(r11, r910, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r16, new byte[]{55, 99, 55, 111, 55, 108})));
        StringBuilder r810 = new StringBuilder();
        r810.append(O0o0oOoOo0oOoO0o0O);
        JSONObject r911 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-27, 29, -14, -1, 121, 37, 60, -54, 30, 39, -113, 76, -57, -26, -29, -107, -15, -120, -8, -99, -4, 15, -2, 85, -1, 123, 127, -29, -65, -82, 95, -112, 47, -123}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24784), r810), O0OoO0OoOoOo0oO0oO(), r102).o0OoO0oO0oOoO0O0oO());
        int r811 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-710);
        JSONArray r812 = r911.optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r811, new byte[]{111, 49, 111, 48, 111, 53, 111, 47, 111, 40}));
        ArrayList r912 = new ArrayList();
        int r103 = 0;
    L4:
        if (r103 >= r812.length()) goto L6;
        JSONObject r112 = r812.getJSONObject(r103);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r17 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        int r5 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8932;
        r17.OoO0oOoO0O0Oo0oO0o(r112.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r5, new byte[]{-112, 8, -56, 91, -28, 125})));
        int r52 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32373);
        r17.oO0o0o0O0O0oOoOo0o(r112.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r52, new byte[]{107, 47, 107, 51, 107, 45, 107, 52, 107, 58})));
        int r53 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30058);
        r17.o0Oo0o0O0o0o0o0O0o(r112.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r53, new byte[]{64, 124, 64, 112, 64, 105, 64, 122, 64, 109, 64, 64, 64, 118, 64, 114, 64, 120})));
        StringBuilder r46 = new StringBuilder();
        int r54 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24260);
        r46.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r54, new byte[]{-77, -92, 75, 1, -64, -8}));
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17944);
        r46.append(r112.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r6, new byte[]{-82, 31, 87, 78, -85, -1, 85, -85, -86, -126})));
        r17.oO0oO0oOo0oO0oO0Oo(r46.toString());
        r912.add(r17);
        r103 = r103 + 1;
        goto L4
    L6:
        O0oOoOoO0O0O0O0o0O r813 = new O0oOoOoO0O0O0O0o0O();
        r813.Oo0O0o0oO0o0oOoOo0(r912);
        r813.o0o0o0OoOo0o0oO0oO(1, 0, 0, 0);
        return r813.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String detailContent(List<String> r12) {
        StringBuilder r0 = new StringBuilder();
        r0.append(O0o0oOoOo0oOoO0o0O);
        int r3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21718;
        r0.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r3, new byte[]{-31, -52, -31, -109, -31, -113, -31, -126, -31, -102, -31, -52}));
        int r2 = 0;
        r0.append(r12.get(0));
        O0o0oOoOo0oOoO0o0O r122 = O0O0o0OoOo0oO0oO0o.OoO0O0OoOo0oOoO0Oo(r0.toString(), null, this.O0OoO0OoOoOo0oO0oO);
        Map r02 = r122.O0o0oOoOo0oOoO0o0O;
        int r4 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14475);
        List r03 = (List) r02.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r4, new byte[]{12, 27, -122, 65, 67, 102, 33, -92, 16, -121, -120, 13, -60, 94, 98, 115, -79, 101, 88, -29}));
        if (r03 == null) goto L5;
        LinkedHashMap r32 = this.O0OoO0OoOoOo0oO0oO;
        int r42 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23519;
        String r43 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r42, new byte[]{-105, -62, -53, -81, 101, -113, -78, -101, -39, 17, 108, -39});
        LinkedHashMap r5 = this.O0OoO0OoOoOo0oO0oO;
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15946;
        r32.put(r43, o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oO0o0o0O0O0oOoOo0o((String) r5.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r7, new byte[]{-80, 109, -40, 120, 108, 100, 54, 110, 27, 107, 13, -28})), r03)));
    L5:
        String r123 = r122.o0OoO0oO0oOoO0O0oO();
        oO0o0O0O0o0o0oOo0o r04 = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(r123);
        JSONObject r33 = new JSONObject();
        int r52 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25620;
        oOoO0O0O0o0oOoOoO0 r44 = r04.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r52, new byte[]{79, 124, 79, 109, 79, 127, 79, 101, 79, 123, 79, 126, 79, 82, 79, 123, 79, 117, 79, 101, 79, 47, 79, 57, 79, 60, 79, 111, 79, 104, 79, 100, 79, 34, 79, 67}));
        if (r44 == null) goto L20;
        int r34 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28252;
        String r35 = r44.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r34, new byte[]{-114, 6, -57, 72, 99, -2}));
        JSONObject r45 = new JSONObject();
        int r8 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4808;
        String r36 = r35.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r8, new byte[]{-92, 31, -46, 30}), 2)[1];
        int r82 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17162;
        String[] r37 = r36.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r82, new byte[]{78, 61}));
        int r72 = 0;
    L9:
        if (r72 >= r37.length) goto L19;
        String r83 = r37[r72];
        if (r72 != (r37.length - 1)) goto L13;
        int r9 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16320;
        r45.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r9, new byte[]{-90, 72, -90, 74, -90, 79, -90, 79}), r83);
    L18:
        r72 = r72 + 1;
        goto L9
    L13:
        int r92 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1854;
        if (r83.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r92, new byte[]{88, -112})) == false) goto L18;
        int r10 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23454;
        String[] r84 = r83.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r10, new byte[]{86, -100}));
        if (r84.length != 2) goto L18;
        r45.put(r84[0], r84[1]);
        goto L18
    L19:
        r33 = r45;
    L20:
        int r85 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10245;
        Matcher r124 = Pattern.compile(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r85, new byte[]{-12, 67, -6, 109, -3, 101, 126, -10, -65, 35, -33, -62, -17, -68, 119, -115, 59, -88, 29, -119, 14, -41, 7, 67, -125, -29, 65, -84, -96, -59, 80, 44, -88, 28, -44, 63, -22, 83, 117, 47, 58, -40, -99, 31, -50, -121, -25, 114, 115, -11, 57, -1, -100, -61, 78, 46, -89, 29, 83, -65, -87, -109})).matcher(r123);
        if (r124.find() == false) goto L23;
        int r86 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5728;
        r33.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r86, new byte[]{-49, -78, -49, -91, -49, -78, -49, -78, -49, -68, -49, -75}), r124.group(1));
    L23:
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo r125 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        int r6 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18122);
        oOoO0O0O0o0oOoOoO0 r62 = r04.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r6, new byte[]{51, -10, 51, -86, 51, -73, 51, -81, 51, -10, 51, -68, 51, -11, 51, -66, 51, -76, 51, -67, 51, -96, 51, -10, 51, -88, 51, -11, 51, -22}));
        if (r62 == null) goto L42;
        int r87 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26537);
        OoO0oO0O0oO0O0oO0o r73 = r62.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r87, new byte[]{1, -25, -128, -19, -64, 3, 96, 81, -80, 124, -40, 107, 108, 99, -74, 45, -37, 103, -19, -14, 118, -91, 59, 19, -99, -40, -50, -11, -25, 11, -13, -60, 121, -66, 60, -120, 30, 24, 15, 21, -121, -1, -61, -81, 97, -125, -80, -108, 88, 28, -84, 17, -42, 115, 107, 123, -75, -12}));
        if (r73.isEmpty() == true) goto L28;
        r125.oO0o0O0oOoOoO0OoOo(r73.O0oOoOoO0O0O0O0o0O().trim());
    L28:
        int r88 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4706;
        OoO0oO0O0oO0O0oO0o r74 = r62.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r88, new byte[]{-49, -78, -49, -17}));
        if (r74.isEmpty() == false) goto L31;
    L33:
        int r75 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 30325;
        oOoO0O0O0o0oOoOoO0 r46 = r62.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r75, new byte[]{-85, 24, -43, -110, -22, -68, 117, 14, 58, -45, -99, 60, 78, -56, 39, 120, -109, -55, -55, -76, 100, -114, 50, 18, -103, 95, 76, -80, -90, 62, 83, 85, -87, -6, -44, -92, 106, 5, 53, 64, -102, -32, 77, 98, 38, -60, 19, 50, -119, -51, -60, -77, -30, 15, 113, 24, -72, -9, -36, 57, -18, 85}));
        if (r46 == null) goto L36;
        r125.o0o0o0OoOo0o0oO0oO(r46.oO0Oo0o0oO0o0Oo0Oo().trim());
    L36:
        int r76 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2986);
        oOoO0O0O0o0oOoOoO0 r47 = r62.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r76, new byte[]{-92, 12, -92, 66, -92, 13, -92, 15, -92, 13, -92, 15, -92, 14, -92, 68, -92, 7, -92, 5, -92, 3, -92, 1, -92, 4, -92, 77, -92, 16, -92, 7, -92, 30, -92, 19, -92, 17, -92, 26, -92, 24, -92, 10, -92, 2, -92, 84, -92, 23, -92, 21, -92, 19, -92, 17, -92, 20, -92, 93, -92, 30, -92, 6, -92, 62}));
        if (r47 == null) goto L39;
        r125.o0o0o0O0O0OoO0oOo0(r47.oO0Oo0o0oO0o0Oo0Oo().trim());
    L39:
        int r53 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29010;
        if (r62.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r53, new byte[]{-52, 92})) == null) goto L42;
        r125.o0O0oO0O0oO0O0o0Oo(r62.oO0Oo0o0oO0o0Oo0Oo().trim());
        goto L42
    L31:
        if (r74.O0o0oOoOo0oOoO0o0O() == null) goto L33;
        r125.oO0oO0oOo0oO0oO0Oo(r74.O0o0oOoOo0oOoO0o0O().oO0Oo0o0oO0o0Oo0Oo().trim());
    L42:
        ArrayList r48 = new ArrayList();
        int r63 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31789);
        OoO0oO0O0oO0O0oO0o r05 = r04.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r63, new byte[]{-39, 36, -39, 100, -39, 113, -39, 106, -39, 100, -39, 112, -39, 110, -39, 117, -39, 127, -39, 46, -39, 51, -39, 44, -39, 37, -39, 121, -39, 107, -39, 124, -39, 121, -39, 59, -39, 119, -39, 120, -39, 124, -39, 113, -39, 122}));
    L44:
        if (r2 >= r05.size()) goto L46;
        o0o0oO0o0O0O0OoOo0 r54 = new o0o0oO0o0O0O0OoOo0();
        JSONObject r64 = new JSONObject(r33.toString());
        int r77 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15692);
        String r78 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r77, new byte[]{86, -111, 86, -111, 86, -125});
        oOoO0O0O0o0oOoOoO0 r89 = (oOoO0O0O0o0oOoOoO0) r05.get(r2);
        int r93 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20527;
        oOoO0O0O0o0oOoOoO0 r810 = r89.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r93, new byte[]{13, 62, 13, 40, 13, 42, 13, 43, 13, 55, 13, 55}));
        int r94 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32648);
        r64.put(r78, r810.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r94, new byte[]{-106, -128, -106, -123, -106, -112, -106, -123, -106, -55, -106, -105, -106, -106, -106, -121})));
        byte[] r65 = r64.toString().getBytes();
        String[] r79 = oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO;
        r54.oOo0Oo0oO0Oo0O0Oo0 = Base64.encodeToString(r65, 10);
        r54.o0OoO0oO0oOoO0O0oO = ((oOoO0O0O0o0oOoOoO0) r05.get(r2)).oO0Oo0o0oO0o0Oo0Oo().trim();
        r48.add(r54);
        r2 = r2 + 1;
        goto L44
    L46:
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0 r06 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0(0);
        int r22 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19732);
        r06.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r22, new byte[]{-57, 23, 27, 98, -60, 94, -40, -14}), r48);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o r07 = r06.oOo0Oo0oO0Oo0O0Oo0();
        r125.oO0OoOoO0o0Oo0Oo0o(r07.oOo0Oo0oO0Oo0O0Oo0);
        r125.O0oOoO0O0Oo0OoOo0o(r07.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(r125);
    }

    public String homeContent(boolean r19) {
        int r2 = 14;
        switch(((-848074169) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1247937685: goto L10;
            case -848074169: goto L9;
            case 920612478: goto L8;
            case 999607707: goto L7;
            case 1708108094: goto L6;
            default: goto L4;
        };
    L4:
        int r1 = O0oOoOoO0O0O0O0o0O + 144;
    L5:
        O0oOoOoO0O0O0O0o0O = r1 & (-2);
        this.O0OoO0OoOoOo0oO0oO.remove(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7436, new byte[]{6, -90, 6, -117, 6, -120, 6, -115, 6, -120, 6, -123}));
        ArrayList r12 = new ArrayList();
        LinkedHashMap r3 = new LinkedHashMap();
        StringBuilder r4 = new StringBuilder();
        r4.append(O0o0oOoOo0oOoO0o0O);
        O0o0oOoOo0oOoO0o0O r42 = O0O0o0OoOo0oO0oO0o.OoO0O0OoOo0oOoO0Oo(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-43, 126, -22, -50, 117, 61, -70, -58, 93, 33, 46, -49, 23, 39}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12456, r4), null, this.O0OoO0OoOoOo0oO0oO);
        int r5 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-355696073);
        if (r5 != (-355696073)) goto L14;
        int r52 = O0oOoOoO0O0O0O0o0O + 142;
    L16:
        O0oOoOoO0O0O0O0o0O = r52 & (-2);
        String r53 = r42.o0OoO0oO0oOoO0O0oO();
        byte[] r8 = {60, -29, 60, -83, 60, -93, 60, -90, 60, -92, 60, -92, 60, -80, 60, -80, 60, -21, 60, -111, 60, -67, 60, -27, 60, -14, 60, -107, 60, -71, 60, -31, 60, -120, 60, -82, 60, -118, 60, -92, 60, -6, 60, -10, 60, -6, 60, -120, 60, -126, 60, -6, 60, -125, 60, -12, 60, -15, 60, -2, 60, -122, 60, -88, 60, -50, 60, -33};
        int r7 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1309;
        int r9 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1100262167;
        if (r9 == (-1615756428)) goto L25;
        if (r9 == 1100262167) goto L24;
        int r92 = O0oOoOoO0O0O0O0o0O + 20;
    L23:
        O0oOoOoO0O0O0O0o0O = r92 & (-2);
        Matcher r54 = Pattern.compile(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r7, r8)).matcher(r53);
        if (r54.find() == false) goto L29;
        String r55 = r54.group(1);
        this.O0OoO0OoOoOo0oO0oO.put(r55, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8529, new byte[]{-128, -94, -128, -94, -128, -92, -128, -14, -128, -10, -128, -9, -128, -11, -128, -9, -128, -82, -128, -15, -128, -4, -128, -88, -128, -6, -128, -1, -128, -86, -128, -83, -128, -24, -128, -28, -128, -25, -128, -28, -128, -27, -128, -32, -128, -31, -128, -32, -128, -20, -128, -20, -128, -65, -128, -22, -128, -24, -128, -71, -128, -67, -128, -71, -128, -45, -128, -121, -128, -124, -128, -126, -128, -123, -128, -47, -128, -53, -128, -42, -128, -48, -128, -47}));
    L29:
        StringBuilder r56 = new StringBuilder();
        r56.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5153), new byte[]{-87, -77, -87, -65, -87, -72, -87, -68, -87, -70, -87, -84, -87, -82, -87, -26}));
        r56.append(this.O0OoO0OoOoOo0oO0oO);
        SpiderDebug.log(r56.toString());
        List r57 = (List) r42.O0o0oOoOo0oOoO0o0O.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15166), new byte[]{-70, -61, 93, 45, -82, -48, 87, 127, 43, -22, -107, -69, -54, -123, 101, 30, -78, -45, 89, 56}));
        if (r57 == null) goto L32;
        this.O0OoO0OoOoOo0oO0oO.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11172), new byte[]{-84, -116, -42, 8, -21, 92, 117, -14, 58, -91, 29, 3}), o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oO0o0o0O0O0oOoOo0o((String) this.O0OoO0OoOoOo0oO0oO.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15486), new byte[]{59, -107, 59, -72, 59, -69, 59, -66, 59, -69, 59, -74})), r57)));
    L32:
        oO0o0O0O0o0o0oOo0o r43 = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(r42.o0OoO0oO0oOoO0O0oO());
        int r93 = 8;
        List r58 = Arrays.asList(new String[]{com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2560, new byte[]{96, 82, 48, 124, -104, 96, -52, 114, 102, 109, -77, 117, -39, -14, 108, -71}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31072), new byte[]{58, 19, 58, 11, 58, 29, 58, 26}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20616), new byte[]{-71, -55, -71, -43, -71, -56, -71, -50}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 31730, new byte[]{-122, -32, -122, -4, -122, -8, -122, -21, -122, -22}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14375), new byte[]{-109, -85, -109, -90, -109, -88, -109, -65, -109, -89})});
        ArrayList r72 = new ArrayList();
        Iterator r59 = r58.iterator();
    L33:
        int r11 = 0;
        if (r59.hasNext() == false) goto L90;
        String r10 = (String) r59.next();
        ArrayList r122 = new ArrayList();
        if (r10.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13935), new byte[]{23, -88, 23, -75, 23, -78, 23, -96, 23, -90})) == false) goto L52;
        int r112 = 2026;
    L39:
        if (r112 <= 2014) goto L41;
        r122.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(String.valueOf(r112)));
        r112 = r112 - 1;
        goto L39
    L41:
        O0oOoOoO0O0O0O0o0O = r2;
        if ((55 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) != 0) goto L78;
        int r113 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1806792006);
        if (r113 != (-1806792006)) goto L46;
        int r114 = O0oOoOoO0O0O0O0o0O + r93;
    L48:
        O0oOoOoO0O0O0O0o0O = r114 & (-2);
        goto L78
    L46:
        if (r113 == 469034774) goto L50;
        r114 = O0oOoOoO0O0O0O0o0O + 130;
        goto L48
    L50:
        r114 = O0oOoOoO0O0O0O0o0O + 52;
    L78:
        O0OoO0OoOoOo0oO0oO.o0o0o0O0O0OoO0oOo0(r10, r10, r122, r72);
        if ((((O0oOoOoO0O0O0O0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) != 0) goto L84;
        switch((1663491226 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -2046287956: goto L89;
            case -297250590: goto L88;
            case -268045049: goto L87;
            case 1209325477: goto L86;
            case 1663491226: goto L85;
            default: goto L82;
        };
    L82:
        int r22 = O0oOoOoO0O0O0O0o0O + 70;
    L83:
        O0oOoOoO0O0O0O0o0O = r22 & (-2);
        goto L84
    L85:
        r22 = O0oOoOoO0O0O0O0o0O + 176;
        goto L83
    L86:
        r22 = O0oOoOoO0O0O0O0o0O + 110;
        goto L83
    L87:
        r22 = ((O0oOoOoO0O0O0O0o0O + 250) & (-2)) + 160;
        goto L83
    L88:
        r22 = O0oOoOoO0O0O0O0o0O + 236;
        goto L83
    L89:
        r22 = ((O0oOoOoO0O0O0O0o0O + 148) & (-2)) + 38;
    L84:
        r2 = 14;
        r93 = 8;
        goto L33
    L52:
        StringBuilder r13 = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{72, -93}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10564), r13, r10);
        r13.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22775), new byte[]{83, -5, 83, -27, 83, -5, 83, -11, 83, -67, 83, -78, 83, -73, 83, -81, 83, -66, 83, -87, 83, -10, 83, -78, 83, -81, 83, -66, 83, -74, 83, -5, 83, -27, 83, -5, 83, -70}));
        OoO0oO0O0oO0O0oO0o r132 = r43.o0OoOo0O0o0OoOoOoO(r13.toString());
        int r14 = r132.size();
    L53:
        if (r11 >= r14) goto L78;
        Object r15 = r132.get(r11);
        r11 = r11 + 1;
        oOoO0O0O0o0oOoOoO0 r152 = (oOoO0O0O0o0oOoOoO0) r15;
        String r23 = r152.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16437, new byte[]{41, 2, 41, 6, 41, 16, 41, 4, 41, 79, 41, 5, 41, 9, 41, 13, 41, 26, 41, 10, 41, 30}));
        if (r23.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22862, new byte[]{-58, 78, -58, 66, -58, 65})) == true) goto L57;
        r122.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(r152.oO0Oo0o0oO0o0Oo0Oo().trim(), r23));
        O0oOoOoO0O0O0O0o0O = 92;
        if ((com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 58) != 0) goto L53;
        int r24 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2098118376);
        if (r24 != (-2098118376)) goto L73;
        int r25 = O0oOoOoO0O0O0O0o0O + 138;
    L75:
        O0oOoOoO0O0O0O0o0O = r25 & (-2);
        goto L53
    L73:
        if (r24 == (-24289349)) goto L76;
        r25 = O0oOoOoO0O0O0O0o0O + 8;
        goto L75
    L76:
        r25 = O0oOoOoO0O0O0O0o0O + 122;
        goto L75
    L57:
        if ((((O0oOoOoO0O0O0O0o0O + 1) % 2) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) != 0) goto L53;
        switch((1805860362 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo())) {
            case -1342807390: goto L67;
            case -1157267420: goto L66;
            case 648437668: goto L65;
            case 1423087947: goto L64;
            case 1805860362: goto L63;
            default: goto L60;
        };
    L60:
        int r26 = O0oOoOoO0O0O0O0o0O + 12;
    L61:
        O0oOoOoO0O0O0O0o0O = r26 & (-2);
        goto L53
    L63:
        r26 = O0oOoOoO0O0O0O0o0O + 230;
        goto L61
    L64:
        r26 = O0oOoOoO0O0O0O0o0O + 34;
        goto L61
    L65:
        r26 = ((O0oOoOoO0O0O0O0o0O + 242) & (-2)) + 50;
        goto L61
    L66:
        r26 = ((O0oOoOoO0O0O0O0o0O + 250) & (-2)) + 174;
        goto L61
    L67:
        r26 = O0oOoOoO0O0O0O0o0O + 90;
        goto L61
    L90:
        OoO0oO0O0oO0O0oO0o r27 = r43.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4425), new byte[]{102, -40, 102, -101, 102, -112, 102, -103, 102, -124, 102, -101, 102, -42, 102, -56, 102, -42, 102, -40, 102, -112, 102, -97, 102, -102, 102, -126, 102, -109, 102, -124, 102, -37, 102, -97, 102, -126, 102, -109, 102, -101, 102, -42, 102, -56, 102, -42, 102, -105}));
        int r44 = r27.size();
    L91:
        if (r11 >= r44) goto L97;
        Object r510 = r27.get(r11);
        r11 = r11 + 1;
        oOoO0O0O0o0oOoOoO0 r511 = (oOoO0O0O0o0oOoOoO0) r510;
        String r82 = r511.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27032, new byte[]{-55, -7, 100, -84}));
        if (r82.isEmpty() == true) goto L91;
        r12.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(r82, r511.oO0Oo0o0oO0o0Oo0Oo().trim(), null));
        r3.put(r82, r72);
        goto L91
    L97:
        return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(r12, r3);
    L24:
        r92 = O0oOoOoO0O0O0O0o0O + 56;
        goto L23
    L25:
        r92 = O0oOoOoO0O0O0O0o0O + 188;
        goto L23
    L14:
        if (r5 == (-262611711)) goto L17;
        r52 = O0oOoOoO0O0O0O0o0O + 186;
        goto L16
    L17:
        r52 = ((O0oOoOoO0O0O0O0o0O + 186) & (-2)) + 52;
        goto L16
    L6:
        r1 = O0oOoOoO0O0O0O0o0O + 156;
        goto L5
    L7:
        r1 = O0oOoOoO0O0O0O0o0O + 14;
        goto L5
    L8:
        r1 = O0oOoOoO0O0O0O0o0O + 30;
        goto L5
    L9:
        r1 = O0oOoOoO0O0O0O0o0O + 210;
        goto L5
    L10:
        r1 = O0oOoOoO0O0O0O0o0O + 220;
        goto L5
    }

    public void init(Context r4, String r5) {
        super.init(r4, r5);
        switch((773340794 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO())) {
            case -1752623630: goto L10;
            case -1196367999: goto L9;
            case 773340794: goto L8;
            case 984365975: goto L7;
            case 1614219816: goto L6;
            default: goto L4;
        };
    L4:
        int r42 = O0oOoOoO0O0O0O0o0O + 222;
    L5:
        O0oOoOoO0O0O0O0o0O = r42 & (-2);
        String r43 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(r5);
        switch(((-1958757430) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o())) {
            case -1958757430: goto L18;
            case 612144021: goto L17;
            case 901381052: goto L16;
            case 1279742638: goto L15;
            default: goto L13;
        };
    L13:
        int r0 = O0oOoOoO0O0O0O0o0O + 144;
    L14:
        O0oOoOoO0O0O0O0o0O = r0 & (-2);
        if (r43.isEmpty() == true) goto L40;
        String r44 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(r5);
        int r52 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 749474920;
        if (r52 != (-1410365656)) goto L24;
        int r53 = ((O0oOoOoO0O0O0O0o0O + 232) & (-2)) + 196;
    L27:
        O0oOoOoO0O0O0O0o0O = r53 & (-2);
        byte[] r02 = {45, -50};
        int r54 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3683);
        switch((434259045 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0())) {
            case -349437356: goto L38;
            case 434259045: goto L37;
            case 1044168297: goto L36;
            case 1864992925: goto L35;
            default: goto L33;
        };
    L33:
        int r1 = O0oOoOoO0O0O0O0o0O + 26;
    L34:
        O0oOoOoO0O0O0O0o0O = r1 & (-2);
        O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(r44.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r54, r02)));
        goto L40
    L35:
        r1 = O0oOoOoO0O0O0O0o0O + 230;
        goto L34
    L36:
        r1 = ((O0oOoOoO0O0O0O0o0O + 218) & (-2)) + 216;
        goto L34
    L37:
        r1 = O0oOoOoO0O0O0O0o0O + 128;
        goto L34
    L38:
        r1 = O0oOoOoO0O0O0O0o0O + 68;
        goto L34
    L24:
        if (r52 == (-882180164)) goto L29;
        if (r52 == 749474920) goto L28;
        r53 = O0oOoOoO0O0O0O0o0O + 100;
        goto L27
    L28:
        r53 = O0oOoOoO0O0O0O0o0O + 216;
        goto L27
    L29:
        r53 = ((O0oOoOoO0O0O0O0o0O + 234) & (-2)) + 168;
    L40:
        this.O0OoO0OoOoOo0oO0oO = oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(O0o0oOoOo0oOoO0o0O);
        return;
    L15:
        r0 = O0oOoOoO0O0O0O0o0O + 120;
        goto L14
    L16:
        r0 = ((O0oOoOoO0O0O0O0o0O + 164) & (-2)) + 66;
        goto L14
    L17:
        r0 = ((O0oOoOoO0O0O0O0o0O + 146) & (-2)) + 174;
        goto L14
    L18:
        r0 = O0oOoOoO0O0O0O0o0O + 86;
        goto L14
    L6:
        r42 = ((O0oOoOoO0O0O0O0o0O + 80) & (-2)) + 230;
        goto L5
    L7:
        r42 = O0oOoOoO0O0O0O0o0O + 138;
        goto L5
    L8:
        r42 = O0oOoOoO0O0O0O0o0O + 56;
        goto L5
    L9:
        r42 = ((O0oOoOoO0O0O0O0o0O + 94) & (-2)) + 26;
        goto L5
    L10:
        r42 = ((O0oOoOoO0O0O0O0o0O + 162) & (-2)) + 114;
        goto L5
    }

    public String playerContent(String r17, String r18, List<String> r19) {
        JSONObject r0 = new JSONObject(oO0O0O0O0oOoO0O0Oo.O0oOoOoO0O0O0O0o0O(r18));
        JSONObject r1 = new JSONObject();
        int r4 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12850;
        String r3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r4, new byte[]{79, -67, 79, -91, 79, -71, 79, -94, 79, -93, 79, -92, 79, -93, 79, -82, 79, -93, 79, -81});
        int r5 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-9343);
        r1.put(r3, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r5, new byte[]{37, -106, 37, -122}));
        int r32 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20644);
        String r33 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r32, new byte[]{-111, 80, 72, -5, -92, 57, -46, 71});
        int r7 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20221);
        r1.put(r33, r0.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r7, new byte[]{81, -114, 81, -113, 81, -98})));
        String r34 = new String(oOo0Oo0oO0Oo0O0Oo0(r1), StandardCharsets.UTF_8);
        int r6 = 0;
        if (r34.isEmpty() == false) goto L6;
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4379;
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r12, new byte[0]);
    L6:
        int r72 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13530;
        if (r34.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r72, new byte[]{-91, 11, -46, -41, 105, 33, 52, -56, 26, 37, -115, 116, -58, -29, 99, 103, -79, -27, -40, -115, 108, 0, -74, 90, 91, 124, -83, -30})) == false) goto L9;
        StringBuilder r02 = new StringBuilder();
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17573);
        r02.append(Proxy.getProxyUrlDo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r13, new byte[]{-100, 100, 78, 112, -89, 114, -45, -31})));
        int r14 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-7667);
        r02.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r14, new byte[]{4, 60, 4, 110, 4, 106, 4, 117, 4, 35}));
        r02.append(Base64.encodeToString(r34.getBytes(), 10));
        r34 = r02.toString();
    L33:
        O0oOoOoO0O0O0O0o0O r03 = new O0oOoOoO0O0O0O0o0O();
        r03.o0o0o0O0O0OoO0oOo0(r34);
        int r15 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9290);
        String r16 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r15, new byte[]{65, 96, -96, -23, -48, 40, -24, 84, 116, 62, -70, 72, 93, 99, -82, -25, 87, 47, -85, -44});
        String r2 = O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(125, "謪謉謟謍謏謎謀譏譚譀譝譌譃謽謀謆謓謙謂謇譓謼謥譐譎譎譓譌譀譚謮謑謩議譱譿譣謺護譴警譮謌謼謻謦謬謟謲謴謞謽謧譽譤譣譨議譮譪譻譲謒謐譳譫譩謈謃譎譈譋譊謎譪證譈譁譆謁謗譵譝譆譜譟譔謟謎謊謅謒謋謔謉謖謷謦譖譥譥譣譳譩謠謻謾謻謥謹謿謨譒譲譲謻謢謦謩謾謯謰謭謲謫");
        r03.oO0o0O0O0o0o0oOo0o(Collections.singletonMap(r16, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22218, r2)));
        return r03.toString();
    L9:
        int r110 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9173;
        if (r34.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r110, new byte[]{-112, 109, -112, 98, -112, 97, -112, 123, -112, 106, -112, 32, -112, 63, -112, 54, -112, 55, -112, 32, -112, 109, -112, 96})) == true) goto L15;
        int r8 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1970;
        if (r34.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r8, new byte[]{96, 8, 96, 6, 96, 0, 96, 8, 96, 53, 96, 2, 96, 12})) == false) goto L33;
        int r111 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25908;
        if (r34.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r111, new byte[]{20, 4, 20, 3, 20, 15, 20, 11, 20, 14, 20, 27})) == false) goto L33;
    L15:
        HashMap r112 = O0OoO0OoOoOo0oO0oO();
        int r9 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23570;
        String r82 = r0.getString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r9, new byte[]{97, 93, 97, 95, 97, 90, 97, 90}));
        int r92 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30395);
        String[] r83 = r82.split(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r92, new byte[]{-1, -71}), 2);
        String r93 = r83[0];
        String r84 = r83[1];
        StringBuilder r11 = new StringBuilder();
        int r122 = 0;
    L17:
        if (r122 >= r84.length()) goto L32;
        int r132 = r84.codePointAt(r122);
        if (r132 == 62) goto L25;
        if (r132 < 32) goto L25;
        if (r132 > 126) goto L25;
        r11.appendCodePoint(r132);
    L31:
        r122 = r122 + Character.charCount(r132);
        r6 = 0;
    L25:
        byte[] r142 = new String(Character.toChars(r132)).getBytes(StandardCharsets.UTF_8);
        int r152 = r142.length;
    L26:
        if (r6 >= r152) goto L31;
        byte r73 = r142[r6];
        r11.append('%');
        String r22 = Integer.toHexString(r73 & 255).toUpperCase();
        if (r22.length() != 1) goto L30;
        r11.append('0');
    L30:
        r11.append(r22);
        r6 = r6 + 1;
        goto L26
    L32:
        r112.put(r93, r11.toString());
        int r62 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13527);
        String r23 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r62, new byte[]{-42, 18, 107, 24, -75, -24, -38, -88, -19, 23, 118, -58, 59, 60, 29, -33, -114, -94, -57, 14, -29, -47, -15, -9, -8, -102, 124, 31, 62, 79, -97, 117});
        int r63 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4050;
        r112.put(r23, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r63, new byte[]{-78, 9, -78, 28, -78, 29, -78, 25, -78, 37, -78, 37, -78, 33, -78, 3, -78, 52, -78, 32, -78, 36, -78, 52, -78, 34, -78, 37}));
        HashMap r24 = new HashMap();
        int r74 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-30058);
        r24.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r74, new byte[]{64, 106, 64, 109, 64, 115, 64, 108}), r34);
        int r64 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9499);
        String r35 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r64, new byte[]{-20, -18, -20, -21, -20, -27});
        int r75 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 4416;
        r24.put(r35, r0.getString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r75, new byte[]{-110, -36, -110, -39, -110, -41})));
        JSONObject r36 = new JSONObject();
        int r65 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 6441;
        String r66 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r65, new byte[]{82, -16, 82, -24, 82, -12, 82, -17, 82, -18, 82, -23, 82, -18, 82, -29, 82, -18, 82, -30});
        int r85 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2773);
        r36.put(r66, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r85, new byte[]{75, 57, 37, -53, 18, -65, 9, 3}));
        int r67 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11910);
        String r42 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r67, new byte[]{-61, 32, -61, 37, -61, 48, -61, 37});
        int r68 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 31705;
        r36.put(r42, r0.getString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r68, new byte[]{-48, -48, -48, -57, -48, -48, -48, -48, -48, -34, -48, -41})));
        String r04 = new String(oOo0Oo0oO0Oo0O0Oo0(r36), StandardCharsets.UTF_8);
        int r43 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24892;
        r24.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r43, new byte[]{0, 0, 0, 23, 0, 0, 0, 0, 0, 14, 0, 7}), r04);
        StringBuilder r05 = new StringBuilder();
        r05.append(O0o0oOoOo0oOoO0o0O);
        int r37 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2890);
        r05.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r37, new byte[]{100, -93, 100, -21, 100, -21, 100, -5, 100, -21, 100, -31, 100, -43, 100, -70, 100, -68, 100, -68, 100, -27, 100, -40, 100, -19, 100, -12, 100, -16, 100, -17}));
        JSONObject r113 = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(r05.toString(), r112, r24).o0OoO0oO0oOoO0O0oO());
        int r06 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11161);
        r34 = r113.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r06, new byte[]{23, -89, 11, -101, -123, -104}));
        goto L33
    }

    public String searchContent(String r4, boolean r5) {
        LinkedHashMap r52 = this.O0OoO0OoOoOo0oO0oO;
        int r0 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16519);
        if (r52.containsKey(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r0, new byte[]{-79, -105, -79, -70, -79, -71, -79, -68, -79, -71, -79, -76})) == true) goto L5;
        homeContent(true);
    L5:
        HashMap<String, String> r53 = new HashMap();
        int r1 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24201);
        r53.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(r1, new byte[]{-87, -38, -87, -62, -87, -52, -87, -48}), r4);
        int r12 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29875);
        String r42 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(r12, new byte[]{-110, 121, -55, 96, 100, -22});
        int r13 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7132;
        return categoryContent(r42, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(r13, new byte[]{-96, 9}), true, r53);
    }
}
