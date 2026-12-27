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
import java.io.IOException;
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
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class Gaze extends Spider {
    public static String O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26274), new byte[]{8, 107, -124, 117, -62, 116, 97, 112, 48, -13, 24, 122, 12, 15, -122, 63, 67, 111, -95, -27, -48, -72, 104, 4, 52, 30, -102, 106, -51, 105, 102, -30});
    public static int O0oOoOoO0O0O0O0o0O = 1127004196;
    public LinkedHashMap O0OoO0OoOoOo0oO0oO = oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(O0o0oOoOo0oOoO0o0O);

    public static String o0OoO0oO0oOoO0O0oO(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : str.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8307), new byte[]{35, -107}))) {
            String strTrim = str2.trim();
            if (!strTrim.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 3457, new byte[]{12, 49, 12, 23, 12, 63, 12, 35, 12, 41, 12, 113}))) {
                if (!strTrim.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17489, new byte[]{-106, 33, 75, 115, -91, -30, -46, -92, 105, 14, -76, -41, -38, 55, 109, 17}))) {
                    if (sb.length() > 0) {
                        sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11676, new byte[]{-17, -19, -9, -53}));
                    }
                    sb.append(strTrim);
                }
            }
        }
        return sb.toString();
    }

    public static byte[] oOo0Oo0oO0Oo0O0Oo0(JSONObject jSONObject) {
        return oO0Oo0o0oO0o0Oo0Oo.O0OoO0OoOoOo0oO0oO(oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(jSONObject.toString().getBytes(StandardCharsets.UTF_8)), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21212), new byte[]{104, 109, -76, 100, 90, 120, 45, 100}), null);
    }

    public static Object[] proxy(Map<String, String> map) throws JSONException, IOException {
        String str = O0o0oOoOo0oOoO0o0O + oO0O0O0O0oOoO0O0Oo.O0oOoOoO0O0O0O0o0O(map.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14930), new byte[]{101, -125, 101, -123, 101, -104})));
        String[] strArrSplit = str.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1798, new byte[]{18, -69}));
        String strOOo0Oo0oO0Oo0O0Oo0 = oO0O0O0O0oOoO0O0Oo.oOo0Oo0oO0Oo0O0Oo0(strArrSplit[strArrSplit.length - 1].replace(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25706), new byte[]{-63, 78}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23783, new byte[]{-84, 63, -42, 63, -21, 68})));
        byte[] bArrBytes = O0O0o0OoOo0oO0oO0o.O0OoO0oO0oO0o0o0o0(str, Collections.singletonMap(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23396), new byte[]{-44, -118, -22, 28, 117, 82, -70, -23, 93, 96, -82, -25, 87, 52, -85, -52, -43, -70, -22, -98}), com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15859), O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(125, "ᄳᄑᄄᄗᄒᄒᄟᅑᅋᅐᅎᅞᅖᄩᄗᄐᄚᄑᄉᄍᅞᄰᄪᅞᅏᅎᅐᅎᅅᅞᄩᄗᄐᅈᅊᅅᅞᄆᅈᅊᅗᅞᄿᄎᄎᄒᄛᄩᄛᄜᄵᄗᄊᅑᅋᅍᅉᅐᅍᅈᅞᅖᄵᄶᄪᄳᄲᅒᅞᄒᄗᄕᄛᅞᄹᄛᄝᄕᄑᅗᅞᄽᄖᄌᄑᄓᄛᅑᅏᅊᅆᅐᅎᅐᅎᅐᅎᅞᄭᄟᄘᄟᄌᄗᅑᅋᅍᅉᅐᅍᅈᅞᄻᄚᄙᅑᅏᅊᅆᅐᅎᅐᅎᅐᅎ")))).body().bytes();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8665, new byte[]{-112, 62, -112, 39, -112, 56, -112, 34, -112, 36, -112, 34, -112, 38, -112, 42, -112, 40, -112, 37}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28386), new byte[]{81, -116, 81, -128, 81, -128}));
        jSONObject.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13159, new byte[]{-28, -13, -28, -4, -28, -16, -28, -8}), strOOo0Oo0oO0Oo0O0Oo0);
        jSONObject.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29870, new byte[]{-15, 114, -8, -22, 124, 49, 62, 67}), oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(bArrBytes));
        return new Object[]{200, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 28285, new byte[]{-115, 92, -115, 77, -115, 77, -115, 81, -115, 84, -115, 94, -115, 92, -115, 73, -115, 84, -115, 82, -115, 83, -115, 18, -115, 75, -115, 83, -115, 89, -115, 19, -115, 92, -115, 77, -115, 77, -115, 81, -115, 88, -115, 19, -115, 80, -115, 77, -115, 88, -115, 90, -115, 72, -115, 79, -115, 81}), new ByteArrayInputStream(oO0O0O0O0oOoO0O0Oo.oO0O0O0O0oOoO0O0Oo(oOo0Oo0oO0Oo0O0Oo0(jSONObject)))};
    }

    public final HashMap O0OoO0OoOoOo0oO0oO() {
        HashMap map = new HashMap(this.O0OoO0OoOoOo0oO0oO);
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18179, new byte[]{69, -80, 34, -106, -111, 18, -56, -54, -28, 58, -14, 65, 121, 99, 60, -90, 30, 17, 15, 91, -121, -31, -61, -83}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 4492, new byte[]{16, 82, 16, 67, 16, 67, 16, 95, 16, 90, 16, 80, 16, 82, 16, 71, 16, 90, 16, 92, 16, 93, 16, 28, 16, 75, 16, 30, 16, 68, 16, 68, 16, 68, 16, 30, 16, 85, 16, 92, 16, 65, 16, 94, 16, 30, 16, 70, 16, 65, 16, 95, 16, 86, 16, 93, 16, 80, 16, 92, 16, 87, 16, 86, 16, 87, 16, 8, 16, 19, 16, 80, 16, 91, 16, 82, 16, 65, 16, 64, 16, 86, 16, 71, 16, 14, 16, 102, 16, 103, 16, 117, 16, 30, 16, 11}));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31690), new byte[]{14, -19, 14, -48, 14, -53, 14, -59, 14, -53, 14, -52}), O0o0oOoOo0oOoO0o0O);
        return map;
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException {
        HashMap map2 = new HashMap();
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21035), new byte[]{-5, 48, -5, 58, -5, 48, -5, 44, -5, 52}), str);
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30291, new byte[]{-115, 7, 70, -42, -93, 53, -47, -40, 104, -72, -76, 31, -38, 71, -19, 99}), (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4484, new byte[]{26, 25, 26, 22, 26, 25, 26, 2, 26, 30, 26, 5, 26, 0, 26, 10}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 5459, new byte[]{-80, -53, -80, -57, -80, -60})));
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23231, new byte[]{61, -30, 61, -9, 61, -15, 61, -55, 61, -9, 61, -28, 61, -28, 61, -51, 61, -53}), (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11207, new byte[]{-73, -112, 91, -118, -83, -98, 86, -104}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19354, new byte[]{124, -65, 124, -77, 124, -80})));
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 30115, new byte[]{42, -92, 42, -75, 42, -77, 42, -79}), str2);
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17961, new byte[]{13, 74, 13, 86, 13, 75, 13, 77}), (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19576), new byte[]{69, 0, 69, 28, 69, 1, 69, 7}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25291, new byte[]{-97, 71, -49, -23, 103, -88, 51, -121, 25, -121, 12, -100, -122, 8, -61, 87, -31, -14, -16, -86})));
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6993, new byte[]{57, -25, -100, -81, -50, 3, 103, 69, -77, -11}), (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25534, new byte[]{106, -24, 53, 40, -102, -64, -51, 36, -26, -59}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13516, new byte[]{-81, 23, -81, 27, -81, 24})));
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29428), new byte[]{105, -79, 105, -83, 105, -77, 105, -86, 105, -92}), (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 16727, new byte[]{-20, 117, -20, 108, -20, 97, -20, 124}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28978, new byte[0])));
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21930), new byte[]{-6, -88, -6, -75, -6, -78, -6, -96, -6, -90}), (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-19432), new byte[]{88, -12, -84, 35, -42, 66, 107, 99, -75, -5}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18498), new byte[]{55, 99, 55, 111, 55, 108})));
        StringBuilder sb = new StringBuilder();
        sb.append(O0o0oOoOo0oOoO0o0O);
        JSONArray jSONArrayOptJSONArray = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0OoOo0OoO0O0Oo0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-27, 29, -14, -1, 121, 37, 60, -54, 30, 39, -113, 76, -57, -26, -29, -107, -15, -120, -8, -99, -4, 15, -2, 85, -1, 123, 127, -29, -65, -82, 95, -112, 47, -123}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24784), sb), O0OoO0OoOoOo0oO0oO(), map2).o0OoO0oO0oOoO0O0oO()).optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-710), new byte[]{111, 49, 111, 48, 111, 53, 111, 47, 111, 40}));
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
            oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8932, new byte[]{-112, 8, -56, 91, -28, 125})));
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-32373), new byte[]{107, 47, 107, 51, 107, 45, 107, 52, 107, 58})));
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30058), new byte[]{64, 124, 64, 112, 64, 105, 64, 122, 64, 109, 64, 64, 64, 118, 64, 114, 64, 120})));
            oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24260), new byte[]{-77, -92, 75, 1, -64, -8}) + jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-17944), new byte[]{-82, 31, 87, 78, -85, -1, 85, -85, -86, -126})));
            arrayList.add(oo0o0o0o0oooo0o0oo);
        }
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.Oo0O0o0oO0o0oOoOo0(arrayList);
        o0oOoOoO0O0O0O0o0O.o0o0o0OoOo0o0oO0oO(1, 0, 0, 0);
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String detailContent(List<String> list) throws JSONException {
        StringBuilder sb = new StringBuilder();
        sb.append(O0o0oOoOo0oOoO0o0O);
        sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21718, new byte[]{-31, -52, -31, -109, -31, -113, -31, -126, -31, -102, -31, -52}));
        sb.append(list.get(0));
        O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0OOoO0O0OoOo0oOoO0Oo = O0O0o0OoOo0oO0oO0o.OoO0O0OoOo0oOoO0Oo(sb.toString(), null, this.O0OoO0OoOoOo0oO0oO);
        List list2 = (List) o0o0oOoOo0oOoO0o0OOoO0O0OoOo0oOoO0Oo.O0o0oOoOo0oOoO0o0O.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14475), new byte[]{12, 27, -122, 65, 67, 102, 33, -92, 16, -121, -120, 13, -60, 94, 98, 115, -79, 101, 88, -29}));
        if (list2 != null) {
            this.O0OoO0OoOoOo0oO0oO.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23519, new byte[]{-105, -62, -53, -81, 101, -113, -78, -101, -39, 17, 108, -39}), o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oO0o0o0O0O0oOoOo0o((String) this.O0OoO0OoOoOo0oO0oO.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15946, new byte[]{-80, 109, -40, 120, 108, 100, 54, 110, 27, 107, 13, -28})), list2)));
        }
        String strO0OoO0oO0oOoO0O0oO = o0o0oOoOo0oOoO0o0OOoO0O0OoOo0oOoO0Oo.o0OoO0oO0oOoO0O0oO();
        oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0oO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(strO0OoO0oO0oOoO0O0oO);
        JSONObject jSONObject = new JSONObject();
        oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo = oo0o0o0o0o0o0ooo0oO0Oo0o0O0o0o0o0O0o.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25620, new byte[]{79, 124, 79, 109, 79, 127, 79, 101, 79, 123, 79, 126, 79, 82, 79, 123, 79, 117, 79, 101, 79, 47, 79, 57, 79, 60, 79, 111, 79, 104, 79, 100, 79, 34, 79, 67}));
        if (oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo != null) {
            String strO0OoO0OoOoOo0oO0oO = oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28252, new byte[]{-114, 6, -57, 72, 99, -2}));
            JSONObject jSONObject2 = new JSONObject();
            String[] strArrSplit = strO0OoO0OoOoOo0oO0oO.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 4808, new byte[]{-92, 31, -46, 30}), 2)[1].split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 17162, new byte[]{78, 61}));
            for (int i = 0; i < strArrSplit.length; i++) {
                String str = strArrSplit[i];
                if (i == strArrSplit.length - 1) {
                    jSONObject2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16320, new byte[]{-90, 72, -90, 74, -90, 79, -90, 79}), str);
                } else {
                    if (str.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1854, new byte[]{88, -112}))) {
                        String[] strArrSplit2 = str.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23454, new byte[]{86, -100}));
                        if (strArrSplit2.length == 2) {
                            jSONObject2.put(strArrSplit2[0], strArrSplit2[1]);
                        }
                    }
                }
            }
            jSONObject = jSONObject2;
        }
        Matcher matcher = Pattern.compile(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10245, new byte[]{-12, 67, -6, 109, -3, 101, 126, -10, -65, 35, -33, -62, -17, -68, 119, -115, 59, -88, 29, -119, 14, -41, 7, 67, -125, -29, 65, -84, -96, -59, 80, 44, -88, 28, -44, 63, -22, 83, 117, 47, 58, -40, -99, 31, -50, -121, -25, 114, 115, -11, 57, -1, -100, -61, 78, 46, -89, 29, 83, -65, -87, -109})).matcher(strO0OoO0oO0oOoO0O0oO);
        if (matcher.find()) {
            jSONObject.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5728, new byte[]{-49, -78, -49, -91, -49, -78, -49, -78, -49, -68, -49, -75}), matcher.group(1));
        }
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
        oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo2 = oo0o0o0o0o0o0ooo0oO0Oo0o0O0o0o0o0O0o.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-18122), new byte[]{51, -10, 51, -86, 51, -73, 51, -81, 51, -10, 51, -68, 51, -11, 51, -66, 51, -76, 51, -67, 51, -96, 51, -10, 51, -88, 51, -11, 51, -22}));
        if (oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo2 != null) {
            OoO0oO0O0oO0O0oO0o ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO = oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo2.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26537), new byte[]{1, -25, -128, -19, -64, 3, 96, 81, -80, 124, -40, 107, 108, 99, -74, 45, -37, 103, -19, -14, 118, -91, 59, 19, -99, -40, -50, -11, -25, 11, -13, -60, 121, -66, 60, -120, 30, 24, 15, 21, -121, -1, -61, -81, 97, -125, -80, -108, 88, 28, -84, 17, -42, 115, 107, 123, -75, -12}));
            if (!ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO.isEmpty()) {
                oo0o0o0o0oooo0o0oo.oO0o0O0oOoOoO0OoOo(ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO.O0oOoOoO0O0O0O0o0O().trim());
            }
            OoO0oO0O0oO0O0oO0o ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO2 = oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo2.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4706, new byte[]{-49, -78, -49, -17}));
            if (!ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO2.isEmpty() && ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO2.O0o0oOoOo0oOoO0o0O() != null) {
                oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO2.O0o0oOoOo0oOoO0o0O().oO0Oo0o0oO0o0Oo0Oo().trim());
            }
            oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo3 = oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo2.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 30325, new byte[]{-85, 24, -43, -110, -22, -68, 117, 14, 58, -45, -99, 60, 78, -56, 39, 120, -109, -55, -55, -76, 100, -114, 50, 18, -103, 95, 76, -80, -90, 62, 83, 85, -87, -6, -44, -92, 106, 5, 53, 64, -102, -32, 77, 98, 38, -60, 19, 50, -119, -51, -60, -77, -30, 15, 113, 24, -72, -9, -36, 57, -18, 85}));
            if (oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo3 != null) {
                oo0o0o0o0oooo0o0oo.o0o0o0OoOo0o0oO0oO(oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo3.oO0Oo0o0oO0o0Oo0Oo().trim());
            }
            oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo4 = oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo2.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2986), new byte[]{-92, 12, -92, 66, -92, 13, -92, 15, -92, 13, -92, 15, -92, 14, -92, 68, -92, 7, -92, 5, -92, 3, -92, 1, -92, 4, -92, 77, -92, 16, -92, 7, -92, 30, -92, 19, -92, 17, -92, 26, -92, 24, -92, 10, -92, 2, -92, 84, -92, 23, -92, 21, -92, 19, -92, 17, -92, 20, -92, 93, -92, 30, -92, 6, -92, 62}));
            if (oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo4 != null) {
                oo0o0o0o0oooo0o0oo.o0o0o0O0O0OoO0oOo0(oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo4.oO0Oo0o0oO0o0Oo0Oo().trim());
            }
            if (oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo2.oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29010, new byte[]{-52, 92})) != null) {
                oo0o0o0o0oooo0o0oo.o0O0oO0O0oO0O0o0Oo(oooo0o0o0o0oooooo0OOo0OoO0O0oO0o0oOo2.oO0Oo0o0oO0o0Oo0Oo().trim());
            }
        }
        ArrayList arrayList = new ArrayList();
        OoO0oO0O0oO0O0oO0o ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO3 = oo0o0o0o0o0o0ooo0oO0Oo0o0O0o0o0o0O0o.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31789), new byte[]{-39, 36, -39, 100, -39, 113, -39, 106, -39, 100, -39, 112, -39, 110, -39, 117, -39, 127, -39, 46, -39, 51, -39, 44, -39, 37, -39, 121, -39, 107, -39, 124, -39, 121, -39, 59, -39, 119, -39, 120, -39, 124, -39, 113, -39, 122}));
        for (int i2 = 0; i2 < ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO3.size(); i2++) {
            o0o0oO0o0O0O0OoOo0 o0o0oo0o0o0o0oooo0 = new o0o0oO0o0O0O0OoOo0();
            JSONObject jSONObject3 = new JSONObject(jSONObject.toString());
            jSONObject3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15692), new byte[]{86, -111, 86, -111, 86, -125}), ((oOoO0O0O0o0oOoOoO0) ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO3.get(i2)).oOo0OoO0O0oO0o0oOo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20527, new byte[]{13, 62, 13, 40, 13, 42, 13, 43, 13, 55, 13, 55})).O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32648), new byte[]{-106, -128, -106, -123, -106, -112, -106, -123, -106, -55, -106, -105, -106, -106, -106, -121})));
            byte[] bytes = jSONObject3.toString().getBytes();
            String[] strArr = oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO;
            o0o0oo0o0o0o0oooo0.oOo0Oo0oO0Oo0O0Oo0 = Base64.encodeToString(bytes, 10);
            o0o0oo0o0o0o0oooo0.o0OoO0oO0oOoO0O0oO = ((oOoO0O0O0o0oOoOoO0) ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO3.get(i2)).oO0Oo0o0oO0o0Oo0Oo().trim();
            arrayList.add(o0o0oo0o0o0o0oooo0);
        }
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oOoO0O0O0o0oOoOoO0(0);
        oooo0o0o0o0oooooo0.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19732), new byte[]{-57, 23, 27, 98, -60, 94, -40, -14}), arrayList);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0 = oooo0o0o0o0oooooo0.oOo0Oo0oO0Oo0O0Oo0();
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.oOo0Oo0oO0Oo0O0Oo0);
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(oo0o0o0o0o0o0ooo0oOOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    public String homeContent(boolean z) {
        int i;
        int i2;
        int i3;
        int i4 = 14;
        switch ((-848074169) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1247937685:
                i = O0oOoOoO0O0O0O0o0O + 220;
                break;
            case -848074169:
                i = O0oOoOoO0O0O0O0o0O + 210;
                break;
            case 920612478:
                i = O0oOoOoO0O0O0O0o0O + 30;
                break;
            case 999607707:
                i = O0oOoOoO0O0O0O0o0O + 14;
                break;
            case 1708108094:
                i = O0oOoOoO0O0O0O0o0O + 156;
                break;
            default:
                i = O0oOoOoO0O0O0O0o0O + 144;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i & (-2);
        this.O0OoO0OoOoOo0oO0oO.remove(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7436, new byte[]{6, -90, 6, -117, 6, -120, 6, -115, 6, -120, 6, -123}));
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StringBuilder sb = new StringBuilder();
        sb.append(O0o0oOoOo0oOoO0o0O);
        O0o0oOoOo0oOoO0o0O o0o0oOoOo0oOoO0o0OOoO0O0OoOo0oOoO0Oo = O0O0o0OoOo0oO0oO0o.OoO0O0OoOo0oOoO0Oo(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-43, 126, -22, -50, 117, 61, -70, -58, 93, 33, 46, -49, 23, 39}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12456, sb), null, this.O0OoO0OoOoOo0oO0oO);
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-355696073);
        O0oOoOoO0O0O0O0o0O = (iOOoO0O0O0o0oOoOoO0 != -355696073 ? iOOoO0O0O0o0oOoOoO0 != -262611711 ? O0oOoOoO0O0O0O0o0O + 186 : ((O0oOoOoO0O0O0O0o0O + 186) & (-2)) + 52 : O0oOoOoO0O0O0O0o0O + 142) & (-2);
        String strO0OoO0oO0oOoO0O0oO = o0o0oOoOo0oOoO0o0OOoO0O0OoOo0oOoO0Oo.o0OoO0oO0oOoO0O0oO();
        byte[] bArr = {60, -29, 60, -83, 60, -93, 60, -90, 60, -92, 60, -92, 60, -80, 60, -80, 60, -21, 60, -111, 60, -67, 60, -27, 60, -14, 60, -107, 60, -71, 60, -31, 60, -120, 60, -82, 60, -118, 60, -92, 60, -6, 60, -10, 60, -6, 60, -120, 60, -126, 60, -6, 60, -125, 60, -12, 60, -15, 60, -2, 60, -122, 60, -88, 60, -50, 60, -33};
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1309;
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1100262167;
        O0oOoOoO0O0O0O0o0O = (iO0o0oOoOo0oOoO0o0O != -1615756428 ? iO0o0oOoOo0oOoO0o0O != 1100262167 ? O0oOoOoO0O0O0O0o0O + 20 : O0oOoOoO0O0O0O0o0O + 56 : O0oOoOoO0O0O0O0o0O + 188) & (-2);
        Matcher matcher = Pattern.compile(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0o0o0oOoO0oOo0OoO, bArr)).matcher(strO0OoO0oO0oOoO0O0oO);
        if (matcher.find()) {
            this.O0OoO0OoOoOo0oO0oO.put(matcher.group(1), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8529, new byte[]{-128, -94, -128, -94, -128, -92, -128, -14, -128, -10, -128, -9, -128, -11, -128, -9, -128, -82, -128, -15, -128, -4, -128, -88, -128, -6, -128, -1, -128, -86, -128, -83, -128, -24, -128, -28, -128, -25, -128, -28, -128, -27, -128, -32, -128, -31, -128, -32, -128, -20, -128, -20, -128, -65, -128, -22, -128, -24, -128, -71, -128, -67, -128, -71, -128, -45, -128, -121, -128, -124, -128, -126, -128, -123, -128, -47, -128, -53, -128, -42, -128, -48, -128, -47}));
        }
        SpiderDebug.log(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5153), new byte[]{-87, -77, -87, -65, -87, -72, -87, -68, -87, -70, -87, -84, -87, -82, -87, -26}) + this.O0OoO0OoOoOo0oO0oO);
        List list = (List) o0o0oOoOo0oOoO0o0OOoO0O0OoOo0oOoO0Oo.O0o0oOoOo0oOoO0o0O.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15166), new byte[]{-70, -61, 93, 45, -82, -48, 87, 127, 43, -22, -107, -69, -54, -123, 101, 30, -78, -45, 89, 56}));
        if (list != null) {
            this.O0OoO0OoOoOo0oO0oO.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11172), new byte[]{-84, -116, -42, 8, -21, 92, 117, -14, 58, -91, 29, 3}), o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.oO0o0o0O0O0oOoOo0o((String) this.O0OoO0OoOoOo0oO0oO.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15486), new byte[]{59, -107, 59, -72, 59, -69, 59, -66, 59, -69, 59, -74})), list)));
        }
        oO0o0O0O0o0o0oOo0o oo0o0o0o0o0o0ooo0oO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o(o0o0oOoOo0oOoO0o0OOoO0O0OoOo0oOoO0Oo.o0OoO0oO0oOoO0O0oO());
        int i5 = 8;
        List listAsList = Arrays.asList(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2560, new byte[]{96, 82, 48, 124, -104, 96, -52, 114, 102, 109, -77, 117, -39, -14, 108, -71}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31072), new byte[]{58, 19, 58, 11, 58, 29, 58, 26}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20616), new byte[]{-71, -55, -71, -43, -71, -56, -71, -50}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 31730, new byte[]{-122, -32, -122, -4, -122, -8, -122, -21, -122, -22}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14375), new byte[]{-109, -85, -109, -90, -109, -88, -109, -65, -109, -89}));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listAsList.iterator();
        while (true) {
            int i6 = 0;
            if (!it.hasNext()) {
                OoO0oO0O0oO0O0oO0o ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO = oo0o0o0o0o0o0ooo0oO0Oo0o0O0o0o0o0O0o.o0OoOo0O0o0OoOoOoO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-4425), new byte[]{102, -40, 102, -101, 102, -112, 102, -103, 102, -124, 102, -101, 102, -42, 102, -56, 102, -42, 102, -40, 102, -112, 102, -97, 102, -102, 102, -126, 102, -109, 102, -124, 102, -37, 102, -97, 102, -126, 102, -109, 102, -101, 102, -42, 102, -56, 102, -42, 102, -105}));
                int size = ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO.size();
                while (i6 < size) {
                    Object obj = ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO.get(i6);
                    i6++;
                    oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo0 = (oOoO0O0O0o0oOoOoO0) obj;
                    String strO0OoO0OoOoOo0oO0oO = oooo0o0o0o0oooooo0.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27032, new byte[]{-55, -7, 100, -84}));
                    if (!strO0OoO0OoOoOo0oO0oO.isEmpty()) {
                        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(strO0OoO0OoOoOo0oO0oO, oooo0o0o0o0oooooo0.oO0Oo0o0oO0o0Oo0Oo().trim(), null));
                        linkedHashMap.put(strO0OoO0OoOoOo0oO0oO, arrayList2);
                    }
                }
                return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(arrayList, linkedHashMap);
            }
            String str = (String) it.next();
            ArrayList arrayList3 = new ArrayList();
            if (str.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13935), new byte[]{23, -88, 23, -75, 23, -78, 23, -96, 23, -90}))) {
                for (int i7 = 2026; i7 > 2014; i7--) {
                    arrayList3.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(String.valueOf(i7)));
                }
                O0oOoOoO0O0O0O0o0O = i4;
                if ((55 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                    int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1806792006);
                    O0oOoOoO0O0O0O0o0O = (iO0o0oOoOo0oOoO0o0O2 != -1806792006 ? iO0o0oOoOo0oOoO0o0O2 != 469034774 ? O0oOoOoO0O0O0O0o0O + 130 : O0oOoOoO0O0O0O0o0O + 52 : O0oOoOoO0O0O0O0o0O + i5) & (-2);
                }
            } else {
                StringBuilder sb2 = new StringBuilder();
                O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{72, -93}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10564), sb2, str);
                sb2.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-22775), new byte[]{83, -5, 83, -27, 83, -5, 83, -11, 83, -67, 83, -78, 83, -73, 83, -81, 83, -66, 83, -87, 83, -10, 83, -78, 83, -81, 83, -66, 83, -74, 83, -5, 83, -27, 83, -5, 83, -70}));
                OoO0oO0O0oO0O0oO0o ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO2 = oo0o0o0o0o0o0ooo0oO0Oo0o0O0o0o0o0O0o.o0OoOo0O0o0OoOoOoO(sb2.toString());
                int size2 = ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO2.size();
                while (i6 < size2) {
                    Object obj2 = ooO0oO0O0oO0O0oO0oO0OoOo0O0o0OoOoOoO2.get(i6);
                    i6++;
                    oOoO0O0O0o0oOoOoO0 oooo0o0o0o0oooooo02 = (oOoO0O0O0o0oOoOoO0) obj2;
                    String strO0OoO0OoOoOo0oO0oO2 = oooo0o0o0o0oooooo02.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 16437, new byte[]{41, 2, 41, 6, 41, 16, 41, 4, 41, 79, 41, 5, 41, 9, 41, 13, 41, 26, 41, 10, 41, 30}));
                    if (!strO0OoO0OoOoOo0oO0oO2.equals(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22862, new byte[]{-58, 78, -58, 66, -58, 65}))) {
                        arrayList3.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(oooo0o0o0o0oooooo02.oO0Oo0o0oO0o0Oo0Oo().trim(), strO0OoO0OoOoOo0oO0oO2));
                        O0oOoOoO0O0O0O0o0O = 92;
                        if ((com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 58) == 0) {
                            int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2098118376);
                            O0oOoOoO0O0O0O0o0O = (iO0O0oO0O0oO0O0o0Oo != -2098118376 ? iO0O0oO0O0oO0O0o0Oo != -24289349 ? O0oOoOoO0O0O0O0o0O + 8 : O0oOoOoO0O0O0O0o0O + 122 : O0oOoOoO0O0O0O0o0O + 138) & (-2);
                        }
                    } else if ((((O0oOoOoO0O0O0O0o0O + 1) % 2) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                        switch (1805860362 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
                            case -1342807390:
                                i2 = O0oOoOoO0O0O0O0o0O + 90;
                                break;
                            case -1157267420:
                                i2 = ((O0oOoOoO0O0O0O0o0O + 250) & (-2)) + 174;
                                break;
                            case 648437668:
                                i2 = ((O0oOoOoO0O0O0O0o0O + 242) & (-2)) + 50;
                                break;
                            case 1423087947:
                                i2 = O0oOoOoO0O0O0O0o0O + 34;
                                break;
                            case 1805860362:
                                i2 = O0oOoOoO0O0O0O0o0O + 230;
                                break;
                            default:
                                i2 = O0oOoOoO0O0O0O0o0O + 12;
                                break;
                        }
                        O0oOoOoO0O0O0O0o0O = i2 & (-2);
                    }
                }
            }
            O0OoO0OoOoOo0oO0oO.o0o0o0O0O0OoO0oOo0(str, str, arrayList3, arrayList2);
            if ((((O0oOoOoO0O0O0O0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) == 0) {
                switch (1663491226 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                    case -2046287956:
                        i3 = ((O0oOoOoO0O0O0O0o0O + 148) & (-2)) + 38;
                        break;
                    case -297250590:
                        i3 = O0oOoOoO0O0O0O0o0O + 236;
                        break;
                    case -268045049:
                        i3 = ((O0oOoOoO0O0O0O0o0O + 250) & (-2)) + 160;
                        break;
                    case 1209325477:
                        i3 = O0oOoOoO0O0O0O0o0O + 110;
                        break;
                    case 1663491226:
                        i3 = O0oOoOoO0O0O0O0o0O + 176;
                        break;
                    default:
                        i3 = O0oOoOoO0O0O0O0o0O + 70;
                        break;
                }
                O0oOoOoO0O0O0O0o0O = i3 & (-2);
            }
            i4 = 14;
            i5 = 8;
        }
    }

    public void init(Context context, String str) {
        int i;
        int i2;
        int i3;
        super.init(context, str);
        switch (773340794 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1752623630:
                i = ((O0oOoOoO0O0O0O0o0O + 162) & (-2)) + 114;
                break;
            case -1196367999:
                i = ((O0oOoOoO0O0O0O0o0O + 94) & (-2)) + 26;
                break;
            case 773340794:
                i = O0oOoOoO0O0O0O0o0O + 56;
                break;
            case 984365975:
                i = O0oOoOoO0O0O0O0o0O + 138;
                break;
            case 1614219816:
                i = ((O0oOoOoO0O0O0O0o0O + 80) & (-2)) + 230;
                break;
            default:
                i = O0oOoOoO0O0O0O0o0O + 222;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i & (-2);
        String strO0OoO0o0Oo0o0o0OoO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(str);
        switch ((-1958757430) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -1958757430:
                i2 = O0oOoOoO0O0O0O0o0O + 86;
                break;
            case 612144021:
                i2 = ((O0oOoOoO0O0O0O0o0O + 146) & (-2)) + 174;
                break;
            case 901381052:
                i2 = ((O0oOoOoO0O0O0O0o0O + 164) & (-2)) + 66;
                break;
            case 1279742638:
                i2 = O0oOoOoO0O0O0O0o0O + 120;
                break;
            default:
                i2 = O0oOoOoO0O0O0O0o0O + 144;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i2 & (-2);
        if (!strO0OoO0o0Oo0o0o0OoO.isEmpty()) {
            String strO0OoO0o0Oo0o0o0OoO2 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoO0o0Oo0o0o0OoO(str);
            int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 749474920;
            O0oOoOoO0O0O0O0o0O = (iO0Oo0o0O0o0o0o0O0o != -1410365656 ? iO0Oo0o0O0o0o0o0O0o != -882180164 ? iO0Oo0o0O0o0o0o0O0o != 749474920 ? O0oOoOoO0O0O0O0o0O + 100 : O0oOoOoO0O0O0O0o0O + 216 : ((O0oOoOoO0O0O0O0o0O + 234) & (-2)) + 168 : ((O0oOoOoO0O0O0O0o0O + 232) & (-2)) + 196) & (-2);
            byte[] bArr = {45, -50};
            int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3683);
            switch (434259045 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                case -349437356:
                    i3 = O0oOoOoO0O0O0O0o0O + 68;
                    break;
                case 434259045:
                    i3 = O0oOoOoO0O0O0O0o0O + 128;
                    break;
                case 1044168297:
                    i3 = ((O0oOoOoO0O0O0O0o0O + 218) & (-2)) + 216;
                    break;
                case 1864992925:
                    i3 = O0oOoOoO0O0O0O0o0O + 230;
                    break;
                default:
                    i3 = O0oOoOoO0O0O0O0o0O + 26;
                    break;
            }
            O0oOoOoO0O0O0O0o0O = i3 & (-2);
            O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.o0oOoO0oOoOoO0OoO0.oOo0Oo0oO0Oo0O0Oo0.o0o0o0oOoO0oOo0OoO(strO0OoO0o0Oo0o0o0OoO2.split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0o0o0oOoO0oOo0OoO, bArr)));
        }
        this.O0OoO0OoOoOo0oO0oO = oO0O0O0O0oOoO0O0Oo.oOo0oO0oOo0Oo0o0oO(O0o0oOoOo0oOoO0o0O);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String playerContent(java.lang.String r17, java.lang.String r18, java.util.List<java.lang.String> r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1038
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.Gaze.playerContent(java.lang.String, java.lang.String, java.util.List):java.lang.String");
    }

    public String searchContent(String str, boolean z) {
        if (!this.O0OoO0OoOoOo0oO0oO.containsKey(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16519), new byte[]{-79, -105, -79, -70, -79, -71, -79, -68, -79, -71, -79, -76}))) {
            homeContent(true);
        }
        HashMap<String, String> map = new HashMap<>();
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-24201), new byte[]{-87, -38, -87, -62, -87, -52, -87, -48}), str);
        return categoryContent(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29875), new byte[]{-110, 121, -55, 96, 100, -22}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7132, new byte[]{-96, 9}), true, map);
    }
}
