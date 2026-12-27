package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0o0oOoOo0oOoO0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class DMmshan extends Spider {
    public static int O0o0oOoOo0oOoO0o0O = 1494992012;
    public final Map O0OoO0OoOoOo0oO0oO;

    public DMmshan() {
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9765), new byte[]{-83, 105, -42, -12, 107, 52, 53, -48, -102, -22, 77, 71, 38, -101, 19, 98, -119, -104, 68, -8, -94, 89, -47, 5, -24, -93, -12, 99, -6, 20, 125, 32, -66, -71, 95, 106, -81, -109, -41, -24, -21, -39, 117, -50, 58, -62, 29, 77, 14, -114, -121, 108});
        this.O0OoO0OoOoOo0oO0oO = Collections.singletonMap(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31444), new byte[]{-12, 83, 122, 96, -67, 108, 94, -10, -81, 111, 87, -64, 43, -73, 21, -115, 10, -102, 5, 14}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21265, new byte[]{104, 111, 104, 74, 104, 89, 104, 95, 104, 4, 104, 24, 104, 5, 104, 26, 104, 26, 104, 11, 104, 3, 104, 79, 104, 74, 104, 89, 104, 95, 104, 17, 104, 66, 104, 68, 104, 2}));
    }

    public static ArrayList O0OoO0OoOoOo0oO0oO(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
            oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24584, new byte[]{105, 61, 105, 48})));
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14204), new byte[]{60, -78, 60, -82, 60, -80, 60, -87, 60, -89})));
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(oOo0Oo0oO0Oo0O0Oo0(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-16359), new byte[]{-29, -119, -15, -107, -8, -99}))));
            oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15111, new byte[]{-1, -1, -1, -93, -1, -114, 127, -112, 63, -118, 31, -105, -113, -115})));
            arrayList.add(oo0o0o0o0oooo0o0oo);
        }
        return arrayList;
    }

    public static JSONObject o0OoO0oO0oOoO0O0oO() {
        int i;
        switch ((-1451529342) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -1451529342:
                i = O0o0oOoOo0oOoO0o0O + 242;
                break;
            case -1445363771:
                i = O0o0oOoOo0oOoO0o0O + 62;
                break;
            case 1739036500:
                i = O0o0oOoOo0oOoO0o0O + 24;
                break;
            case 2102108932:
                i = O0o0oOoOo0oOoO0o0O + 72;
                break;
            default:
                i = O0o0oOoOo0oOoO0o0O + 66;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i & (-2);
        byte[] bArr = new byte[0];
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-19028);
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1803594316;
        O0o0oOoOo0oOoO0o0O = (iO0o0oOoOo0oOoO0o0O != -449092 ? iO0o0oOoOo0oOoO0o0O != 1031734626 ? iO0o0oOoOo0oOoO0o0O != 1803594316 ? O0o0oOoOo0oOoO0o0O + 86 : O0o0oOoOo0oOoO0o0O + 136 : O0o0oOoOo0oOoO0o0O + 142 : ((O0o0oOoOo0oOoO0o0O + 220) & (-2)) + 118) & (-2);
        return new JSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0Oo0o0O0o0o0o0O0o, bArr));
    }

    public static String oOo0Oo0oO0Oo0O0Oo0(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 25541, new byte[0]);
        }
        if (!str.contains(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 304, new byte[]{98, -123, 98, -113, 98, -106, 98, -128, 98, -124, 98, -118}))) {
            return str;
        }
        StringBuilder sbOO0oO0oOo0oO0oO0Oo = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str);
        sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 30258, new byte[]{11, 2, 11, 16, 11, 39, 11, 36, 11, 39, 11, 48, 11, 39, 11, 48, 11, 127, 11, 42, 11, 54, 11, 54, 11, 50, 11, 49, 11, 120, 11, 109, 11, 109, 11, 47, 11, 45, 11, 52, 11, 43, 11, 39, 11, 108, 11, 38, 11, 45, 11, 55, 11, 32, 11, 35, 11, 44, 11, 108, 11, 33, 11, 45, 11, 47, 11, 109, 11, 2, 11, 23, 11, 49, 11, 39, 11, 48, 11, 111, 11, 3, 11, 37, 11, 39, 11, 44, 11, 54, 11, 127}));
        StringBuilder sb = new StringBuilder(125);
        sb.append("㷟㷼㷪㷸㷺㷻㷵㶺㶯㶵㶨㶹㶶㷈㷵㷳㷦㷬㷷㷲㶦㷉㷐㶥㶻㶻㶦㶹㶵㶯㷛㷤㷜㶅㶄㶊㶖㷏㶂㶁㶓㶛㷹㷉㷎㷓㷙㷪㷇㷁㷫㷈㷒㶈㶑㶖㶝㶅㶛㶟㶎㶇㷧㷥㶆㶞㶜㷽㷶㶻㶽㶾㶿㷻㶟㶼㶽㶴㶳㷴㷢㶀㶨㶳㶩㶪㶡㷪㷻㷿㷰㷧㷾㷡㷼㷣㷂㷓㶣㶐㶐㶖㶆㶜㷕㷎㷋㷎㷐㷌㷊㷝㶧㶇㶇㷎㷗㷓㷜㷋㷚㷅㷘㷇㷞");
        sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30335), sb.toString()));
        return sbOO0oO0oOo0oO0oO0Oo.toString();
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27961, new byte[]{-22, -21, -11, 3, -6, -63, 125, 40, -66, -125, -33, 53, -17, -54, -9, -95, 123, -113, 61, -110, -98, -107, 79, 15, 39, -57, -109, -16, -55, -120, 100, -110, -78, 15, -39, 107, 108, -9, 54, 43, -101, 66, -51, -4, -26, -123, 115, 13, 57, -63, -100, -83});
        HashMap map2 = new HashMap();
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-24265), new byte[]{51, -43, 51, -56, 51, -42, 51, -47}), (String) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 12620, new byte[]{-86, -114, -86, -109, -86, -115, -86, -118}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 29249, new byte[]{-108, 118, -106, -57})));
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-27015), new byte[]{-126, -86, -126, -88, -126, -67, -126, -84, -126, -82, -126, -90, -126, -69, -126, -80}), str);
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12803), new byte[]{-53, -46, -53, -47, -53, -39, -53, -60, -53, -44, -53, -61}), (String) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 9403, new byte[]{76, 43, 38, 67, 19, 125, -119, -5, 68, -95, -94, 17}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3136), new byte[]{114, 78, -127, 123})));
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28529, new byte[]{-108, 74, -108, 86, -108, 82, -108, 65}), (String) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-4071), new byte[]{123, -80, 61, -127, 30, -109, -113, 11}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-29545), new byte[]{-102, -102, 117, 17})));
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23920, new byte[]{59, -96, 29, -119, 14, -109, 7, 31, 3, -13, 1, -79}), str2);
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19713), new byte[]{-80, 57, -80, 41, -80, 44, -80, 47, -80, 30, -80, 37, -80, 53, -80, 43}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1938), new byte[]{-40, 127, -40, 125}));
        O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 16481, new byte[]{-127, 90, -127, 71, -127, 68, -127, 65, -127, 12, -127, 24, -127, 27, -127, 13, -127, 15, -127, 21, -127, 10, -127, 9, -127, 7, -127, 17, -127, 14, -127, 14, -127, 18, -127, 13, -127, 17, -127, 24, -127, 23, -127, 29, -127, 28, -127, 21, -127, 26, -127, 24}).concat(strOO0o0O0O0o0o0oOo0o), map2, this.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(O0OoO0OoOoOo0oO0oO(o0OoO0oO0oOoO0O0oO().getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15526, new byte[]{105, 39, 105, 34, 105, 55, 105, 34}))));
    }

    public String detailContent(List<String> list) throws JSONException {
        int i;
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5782), new byte[]{-124, 70, -62, 85, 97, 106, -80, -3, -40, 105, -20, 85, 118, 120, -69, 108, -35, -31, -18, -83, 119, 78, 59, -41, -99, -67, -50, -104, -25, 50, 115, -34, -71, -87, -36, -113, -18, 30, -9, 87});
        HashMap map = new HashMap();
        int i2 = 0;
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27850), new byte[]{25, -6, 25, -27, 25, -24, 25, -23, 25, -29, 25, -59, 25, -24}), list.get(0));
        O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 16146, new byte[]{104, -21, -76, 53, -38, 84, -19, 96, 118, -78, -69, 107, -35, -115, -18, -23, -9, 93, 123, -102, 61, -24, -98, -35, 79, 79, 39, -107, -109, -17, -55, -35, -28, -57, -14, 85, -7, 12, 124, -89, 62, 126, -97, 29, -49, -85, -25, -7, 115, -44, 57, -63}).concat(strOO0o0O0O0o0o0oOo0o), map, this.O0OoO0OoOoOo0oO0oO);
        JSONObject jSONObject = o0OoO0oO0oOoO0O0oO().getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 23132, new byte[]{-5, 16, -5, 21, -5, 0, -5, 21}));
        String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1501, new byte[]{-68, 113, -68, 109, -68, 115, -68, 106, -68, 100}));
        oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
        oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 12861, new byte[]{81, -84, 81, -95})));
        oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(strOptString);
        oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(oOo0Oo0oO0Oo0O0Oo0(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5347, new byte[]{12, 32, 6, 65, 3, 119}))));
        oo0o0o0o0oooo0o0oo.o0O0oO0O0oO0O0o0Oo(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30643), new byte[]{-18, -22, -18, -22, -18, -1, -18, -18, -18, -8, -18, -30, -18, -8, -18, -3, -18, -17, -18, -24, -18, -22})));
        oo0o0o0o0oooo0o0oo.oO0o0O0oOoOoO0OoOo(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-27728), new byte[]{-29, 10, -15, -34, 120, -72, -68, 28})));
        oo0o0o0o0oooo0o0oo.o0OoO0o0Oo0o0o0OoO(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20517, new byte[]{-24, 22, -12, 88, -6, 105, -3, 97, 126, -11})));
        oo0o0o0o0oooo0o0oo.o0OoOoOo0O0OoOoOo0(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 30560, new byte[]{-82, 118, -82, 123, -82, 96, -82, 119, -82, 113, -82, 102, -82, 125, -82, 96})));
        oo0o0o0o0oooo0o0oo.o0o0o0O0O0OoO0oOo0(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13737, new byte[]{126, 39, 126, 59, 126, 63, 126, 44})));
        oo0o0o0o0oooo0o0oo.o0o0o0OoOo0o0oO0oO(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 4234, new byte[]{103, 1, -77, -62, -39, -67, -20, -115})));
        JSONArray jSONArray = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22986, new byte[]{-44, -128, -44, -107, -44, -116, -44, -106, -44, -118, -44, -127, -44, -128, -44, -87, -44, -116, -44, -106, -44, -111}));
        ArrayList arrayList = new ArrayList();
        while (i2 < jSONArray.length()) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
            arrayList.add(jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 21717, new byte[]{-25, -108, -25, -119, -25, -108, -25, -116, -25, -123})) + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10148), new byte[]{-122, 84}) + jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20568, new byte[]{-107, 32, 74, -64})) + com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5457), new byte[]{82, -90, 82, -90}) + com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(strOptString.getBytes(StandardCharsets.UTF_8)));
            i2++;
            if ((((O0o0oOoOo0oOoO0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                switch ((-2108123206) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
                    case -2108123206:
                        i = O0o0oOoOo0oOoO0o0O + 160;
                        break;
                    case -911732026:
                        i = ((O0o0oOoOo0oOoO0o0O + 250) & (-2)) + 84;
                        break;
                    case 1089256737:
                        i = ((O0o0oOoOo0oOoO0o0O + 210) & (-2)) + 238;
                        break;
                    case 1488599413:
                        i = O0o0oOoOo0oOoO0o0O + 164;
                        break;
                    case 1911300951:
                        i = ((O0o0oOoOo0oOoO0o0O + 154) & (-2)) + 58;
                        break;
                    default:
                        i = O0o0oOoOo0oOoO0o0O + 224;
                        break;
                }
                O0o0oOoOo0oOoO0o0O = i & (-2);
            }
        }
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11250), new byte[]{-81, -85, -14, 74, 109, -65, -47, 119}));
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(TextUtils.join(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 30703, new byte[]{-80, -65}), arrayList));
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    public String homeContent(boolean z) throws JSONException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        switch (977566030 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -1762068789:
                i = ((O0o0oOoOo0oOoO0o0O + 176) & (-2)) + 140;
                break;
            case -795113396:
                i = ((O0o0oOoOo0oOoO0o0O + 222) & (-2)) + 32;
                break;
            case -30362369:
                i = O0o0oOoOo0oOoO0o0O + 30;
                break;
            case 408879337:
                i = O0o0oOoOo0oOoO0o0O + 50;
                break;
            case 977566030:
                i = O0o0oOoOo0oOoO0o0O + 28;
                break;
            default:
                i = O0o0oOoOo0oOoO0o0O + 146;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i & (-2);
        byte[] bArr = {-103, 125, -103, 50, -103, 32, -103, 33, -103, 121, -103, 52, -103, 53, -103, 33, -103, 63, -103, 60, -103, 55, -103, 43, -103, 39, -103, 112, -103, 59, -103, 56, -103, 54, -103, 15, -103, 41, -103, 50, -103, 50};
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 30833;
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1741345857);
        O0o0oOoOo0oOoO0o0O = (iOOoO0O0O0o0oOoOoO0 != -1741345857 ? iOOoO0O0O0o0oOoOoO0 != 1005043041 ? O0o0oOoOo0oOoO0o0O + 2 : ((O0o0oOoOo0oOoO0o0O + 206) & (-2)) + 238 : O0o0oOoOo0oOoO0o0O + 128) & (-2);
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iO0Oo0o0O0o0o0o0O0o, bArr);
        byte[] bArr2 = {59, 97, 29, -16, -114, -74, 71, 17, 35, -118, -111, -9, -56, -61, -28, 78, 114, 14, -71, 51, -36, -68, 110, 119, 55, 26, 27, -65, -115, -6, -58, -41, 99, 66, -79, -105, -40, -19, 108, 87, -74, 6, -37, 33, 109, -75, -74, -10, -37, 83, 109, -126};
        int iO0Oo0o0O0o0o0o0O0o2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1994753431;
        O0o0oOoOo0oOoO0o0O = (iO0Oo0o0O0o0o0o0O0o2 != 435662354 ? iO0Oo0o0O0o0o0o0O0o2 != 1994753431 ? O0o0oOoOo0oOoO0o0O + 2 : O0o0oOoOo0oOoO0o0O + 166 : ((O0o0oOoOo0oOoO0o0O + 168) & (-2)) + 244) & (-2);
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 5717, bArr2);
        switch ((-1277566435) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1479377099:
                i2 = O0o0oOoOo0oOoO0o0O + 150;
                break;
            case -1277566435:
                i2 = O0o0oOoOo0oOoO0o0O + 34;
                break;
            case -388618217:
                i2 = ((O0o0oOoOo0oOoO0o0O + 204) & (-2)) + 224;
                break;
            case 1687649835:
                i2 = ((O0o0oOoOo0oOoO0o0O + 8) & (-2)) + 154;
                break;
            case 1694859979:
                i2 = ((O0o0oOoOo0oOoO0o0O + 234) & (-2)) + 240;
                break;
            default:
                i2 = O0o0oOoOo0oOoO0o0O + 40;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i2 & (-2);
        O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(strOO0o0O0O0o0o0oOo0o.concat(strO0o0oO0o0O0O0OoOo0), new HashMap(), this.O0OoO0OoOoOo0oO0oO);
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-915763709);
        O0o0oOoOo0oOoO0o0O = (iO0o0oOoOo0oOoO0o0O != -915763709 ? iO0o0oOoOo0oOoO0o0O != 275101400 ? iO0o0oOoOo0oOoO0o0O != 2000632856 ? O0o0oOoOo0oOoO0o0O + 110 : O0o0oOoOo0oOoO0o0O + 106 : ((O0o0oOoOo0oOoO0o0O + 34) & (-2)) + 146 : O0o0oOoOo0oOoO0o0O + 230) & (-2);
        JSONObject jSONObjectO0OoO0oO0oOoO0O0oO = o0OoO0oO0oOoO0O0oO();
        String strOO0o0O0O0o0o0oOo0o2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-31640), new byte[]{48, -31, 24, 35, 12, 85, 6, 113});
        int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 607395106;
        O0o0oOoOo0oOoO0o0O = (iO0o0oOoOo0oOoO0o0O2 != -249229456 ? iO0o0oOoOo0oOoO0o0O2 != 502553177 ? iO0o0oOoOo0oOoO0o0O2 != 607395106 ? O0o0oOoOo0oOoO0o0O + 178 : O0o0oOoOo0oOoO0o0O + 82 : O0o0oOoOo0oOoO0o0O + 172 : O0o0oOoOo0oOoO0o0O + 238) & (-2);
        JSONArray jSONArray = jSONObjectO0OoO0oO0oOoO0O0oO.getJSONArray(strOO0o0O0O0o0o0oOo0o2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i6 = 0;
        JSONArray jSONArray2 = null;
        while (true) {
            int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-278764238);
            O0o0oOoOo0oOoO0o0O = (iO0O0oO0O0oO0O0o0Oo != -857050940 ? iO0O0oO0O0oO0O0o0Oo != -278764238 ? O0o0oOoOo0oOoO0o0O + 48 : O0o0oOoOo0oOoO0o0O + 104 : O0o0oOoOo0oOoO0o0O + 214) & (-2);
            if (i6 >= jSONArray.length()) {
                if (jSONArray2 != null) {
                    int i7 = 0;
                    while (i7 < jSONArray2.length()) {
                        String strOptString = jSONArray2.optString(i7);
                        if (!com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17453, new byte[]{76, 30, -115, -97}).equals(strOptString)) {
                            arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(strOptString, strOptString, null));
                            linkedHashMap.put(strOptString, new ArrayList(arrayList2));
                        } else if ((O0o0oOoOo0oOoO0o0O + 1) % 2 == 0) {
                            int iO0o0oOoOo0oOoO0o0O3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-470283399);
                            O0o0oOoOo0oOoO0o0O = (iO0o0oOoOo0oOoO0o0O3 != -470283399 ? iO0o0oOoOo0oOoO0o0O3 != 162666634 ? iO0o0oOoOo0oOoO0o0O3 != 1284606405 ? O0o0oOoOo0oOoO0o0O + 116 : O0o0oOoOo0oOoO0o0O + 246 : ((O0o0oOoOo0oOoO0o0O + 18) & (-2)) + 174 : O0o0oOoOo0oOoO0o0O + 46) & (-2);
                        }
                        i7++;
                        O0o0oOoOo0oOoO0o0O = 126;
                        if ((52 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                            switch (1398521240 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
                                case -1374849976:
                                    i3 = O0o0oOoOo0oOoO0o0O + 2;
                                    break;
                                case 1398521240:
                                    i3 = O0o0oOoOo0oOoO0o0O + 82;
                                    break;
                                case 1471112573:
                                    i3 = ((O0o0oOoOo0oOoO0o0O + 152) & (-2)) + 78;
                                    break;
                                case 1555497861:
                                    i3 = O0o0oOoOo0oOoO0o0O + 242;
                                    break;
                                case 1839769617:
                                    i3 = O0o0oOoOo0oOoO0o0O + 178;
                                    break;
                                default:
                                    i3 = O0o0oOoOo0oOoO0o0O + 94;
                                    break;
                            }
                            O0o0oOoOo0oOoO0o0O = i3 & (-2);
                        }
                    }
                }
                return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(arrayList, linkedHashMap);
            }
            JSONObject jSONObject = jSONArray.getJSONObject(i6);
            byte[] bArr3 = {-62, -109, -62, -99, -62, -127};
            switch (236485493 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
                case -927358457:
                    i4 = ((O0o0oOoOo0oOoO0o0O + 252) & (-2)) + 152;
                    break;
                case 236485493:
                    i4 = O0o0oOoOo0oOoO0o0O + 12;
                    break;
                case 962072409:
                    i4 = ((O0o0oOoOo0oOoO0o0O + 230) & (-2)) + 98;
                    break;
                case 1027013810:
                    i4 = O0o0oOoOo0oOoO0o0O + 20;
                    break;
                default:
                    i4 = O0o0oOoOo0oOoO0o0O + 174;
                    break;
            }
            O0o0oOoOo0oOoO0o0O = i4 & (-2);
            String strOptString2 = jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25508), bArr3));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9757), new byte[]{-29, -11, -29, -29, -29, -19, -29, -11, -29, -30, -29, -11}));
            if (com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27510, new byte[]{-98, 95, -98, 93, -98, 72, -98, 89, -98, 91, -98, 83, -98, 78, -98, 69}).equals(strOptString2)) {
                O0o0oOoOo0oOoO0o0O = 38;
                if ((31 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                    int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 47243378;
                    O0o0oOoOo0oOoO0o0O = (iO0o0o0oOoO0oOo0OoO != -644987071 ? iO0o0o0oOoO0oOo0OoO != 47243378 ? iO0o0o0oOoO0oOo0OoO != 260559009 ? O0o0oOoOo0oOoO0o0O + 254 : ((O0o0oOoOo0oOoO0o0O + 8) & (-2)) + 122 : O0o0oOoOo0oOoO0o0O + 58 : ((O0o0oOoOo0oOoO0o0O + 88) & (-2)) + 154) & (-2);
                }
                jSONArray2 = jSONArrayOptJSONArray;
            } else if (!TextUtils.isEmpty(strOptString2) && jSONArrayOptJSONArray != null) {
                if (jSONArrayOptJSONArray.length() == 0) {
                    int i8 = O0o0oOoOo0oOoO0o0O;
                    if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i8, 26, 7, 1, i8) ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                        switch (38414075 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
                            case -1942519237:
                                i5 = ((O0o0oOoOo0oOoO0o0O + 52) & (-2)) + 252;
                                break;
                            case -1811868624:
                                i5 = ((O0o0oOoOo0oOoO0o0O + 184) & (-2)) + 212;
                                break;
                            case -500028639:
                                i5 = O0o0oOoOo0oOoO0o0O + 236;
                                break;
                            case -341958709:
                                i5 = O0o0oOoOo0oOoO0o0O + 76;
                                break;
                            case 38414075:
                                i5 = O0o0oOoOo0oOoO0o0O + 90;
                                break;
                            default:
                                i5 = O0o0oOoOo0oOoO0o0O + 238;
                                break;
                        }
                        O0o0oOoOo0oOoO0o0O = i5 & (-2);
                    }
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
                        String strOptString3 = jSONArrayOptJSONArray.optString(i9);
                        if (!com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 2191, new byte[]{94, 106, -97, -22}).equals(strOptString3)) {
                            arrayList3.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(strOptString3, strOptString3));
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        arrayList2.add(new O0o0oOoOo0oOoO0o0O(strOptString2, jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 20527, new byte[]{13, 50, 13, 60, 13, 51, 13, 58}), strOptString2), arrayList3));
                    }
                }
            }
            i6++;
        }
    }

    public String homeVideoContent() throws JSONException {
        String strConcat = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10390), new byte[]{27, 63, 13, -33, -122, -95, 67, 26, 33, -113, -112, -11, -56, 66, 100, 14, 50, 46, 25, 35, -116, -76, -58, 115, -29, 24, 113, -66, 56, -6, -100, 87, 78, 2, -89, 55, 83, -67, 41, -1, -108, -46, 74, 75, 37, 0, 18, -84, 9, 126, 4, -108}).concat(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-15226), new byte[]{52, -13, 52, -68, 52, -82, 52, -81, 52, -9, 52, -83, 52, -69, 52, -71, 52, -5, 52, -78, 52, -77, 52, -93, 52, -100, 52, -72, 52, -95, 52, -89}));
        HashMap map = new HashMap();
        Map map2 = this.O0OoO0OoOoOo0oO0oO;
        O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(strConcat, map, map2);
        String string = o0OoO0oO0oOoO0O0oO().getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14125, new byte[]{83, -16, -87, -85, -44, -111, -22, 19})).getJSONObject(0).getString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-32545), new byte[]{-62, 100, -62, 104}));
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-25879), new byte[]{-66, -12, 95, 12, 47, -58, 23, -85, 11, -62, 5, -128, 2, -110, -127, 25, 64, -37, -96, 48, -48, 0, 104, 112, 52, 110, 26, 113, 13, 78, 6, -24, -125, 51, 65, -44});
        HashMap map3 = new HashMap();
        map3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-25706), new byte[]{81, 73, 81, 92, 81, 95, 81, 116, 81, 89}), string);
        O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13852, new byte[]{23, -124, 23, -104, 23, -104, 23, -100, 23, -42, 23, -61, 23, -61, 23, -44, 23, -39, 23, -62, 23, -34, 23, -36, 23, -43, 23, -62, 23, -34, 23, -33, 23, -36, 23, -62, 23, -35, 23, -43, 23, -35, 23, -42, 23, -44, 23, -36, 23, -36, 23, -33}).concat(strOO0o0O0O0o0o0oOo0o), map3, map2);
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(O0OoO0OoOoOo0oO0oO(o0OoO0oO0oOoO0O0oO().getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-10791), new byte[]{41, 104, 20, -25, -118, 55, -59, 64})).getJSONObject(0).getJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-19281), new byte[]{22, 99, 22, 125, 22, 115, 22, 115, 22, 126, 22, 92, 22, 122, 22, 97, 22, 105}))));
    }

    public void init(Context context, String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        super.init(context, str);
        byte[] bArr = {-119, 18, -119, 93, -119, 79, -119, 78, -119, 22, -119, 81, -119, 85, -119, 83, -119, 65, -119, 27, -119, 80, -119, 83, -119, 69, -119, 113, -119, 67, -119, 66, -119, 110, -119, 67, -119, 65, -119, 72, -119, 64, -119, 79};
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1444924945;
        O0o0oOoOo0oOoO0o0O = (iO0o0o0oOoO0oOo0OoO != -1889586412 ? iO0o0o0oOoO0oOo0OoO != -1221863560 ? iO0o0o0oOoO0oOo0OoO != 1444924945 ? O0o0oOoOo0oOoO0o0O + 14 : O0o0oOoOo0oOoO0o0O + 134 : ((O0o0oOoOo0oOoO0o0O + 128) & (-2)) + 162 : O0o0oOoOo0oOoO0o0O + 166) & (-2);
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-8876), bArr);
        HashMap map = new HashMap();
        byte[] bArr2 = {1, 27, 1, 26, 1, 9, 1, 22, 1, 28, 1, 26, 1, 54, 1, 27};
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2807);
        switch ((-2061848232) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -2061848232:
                i = O0o0oOoOo0oOoO0o0O + 56;
                break;
            case -1212298205:
                i = ((O0o0oOoOo0oOoO0o0O + 76) & (-2)) + 172;
                break;
            case -1210930138:
                i = O0o0oOoOo0oOoO0o0O + 198;
                break;
            case 58233265:
                i = O0o0oOoOo0oOoO0o0O + 124;
                break;
            case 901494295:
                i = ((O0o0oOoOo0oOoO0o0O + 170) & (-2)) + 132;
                break;
            default:
                i = O0o0oOoOo0oOoO0o0O + 36;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i & (-2);
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0o0oOoOo0oOoO0o0O, bArr2), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0oOo0OoOo0o0o0o0o());
        StringBuilder sb = new StringBuilder();
        switch (1415381641 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -2104331958:
                i2 = ((O0o0oOoOo0oOoO0o0O + 62) & (-2)) + 168;
                break;
            case -2081802023:
                i2 = O0o0oOoOo0oOoO0o0O + 132;
                break;
            case -982918455:
                i2 = ((O0o0oOoOo0oOoO0o0O + 44) & (-2)) + 204;
                break;
            case 1320146982:
                i2 = ((O0o0oOoOo0oOoO0o0O + 104) & (-2)) + 198;
                break;
            case 1415381641:
                i2 = O0o0oOoOo0oOoO0o0O + 24;
                break;
            default:
                i2 = O0o0oOoOo0oOoO0o0O + 144;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i2 & (-2);
        byte[] bArr3 = {99, 116, 99, 104, 99, 104, 99, 108, 99, 38, 99, 51, 99, 51, 99, 36, 99, 41, 99, 50, 99, 46, 99, 44, 99, 37, 99, 50, 99, 46, 99, 47, 99, 44, 99, 50, 99, 45, 99, 37, 99, 45, 99, 38, 99, 36, 99, 44, 99, 44, 99, 47};
        int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6321;
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1288630708);
        O0o0oOoOo0oOoO0o0O = (iO0Oo0o0O0o0o0o0O0o != -1288630708 ? iO0Oo0o0O0o0o0o0O0o != -1194152409 ? O0o0oOoOo0oOoO0o0O + 120 : O0o0oOoOo0oOoO0o0O + 168 : O0o0oOoOo0oOoO0o0O + 142) & (-2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0o0oOoOo0oOoO0o0O2, bArr3);
        switch (1371351102 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
            case -2043212582:
                i3 = O0o0oOoOo0oOoO0o0O + 46;
                break;
            case -463620765:
                i3 = O0o0oOoOo0oOoO0o0O + 238;
                break;
            case 1371351102:
                i3 = O0o0oOoOo0oOoO0o0O + 186;
                break;
            case 1624705376:
                i3 = O0o0oOoOo0oOoO0o0O + 248;
                break;
            default:
                i3 = O0o0oOoOo0oOoO0o0O + 118;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i3 & (-2);
        sb.append(strOO0o0o0O0O0oOoOo0o);
        switch (1399430663 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -1428835100:
                i4 = O0o0oOoOo0oOoO0o0O + 12;
                i5 = i4 & (-2);
                break;
            case -1418613904:
                i4 = ((O0o0oOoOo0oOoO0o0O + 242) & (-2)) + 136;
                i5 = i4 & (-2);
                break;
            case 184243040:
                i4 = O0o0oOoOo0oOoO0o0O + 100;
                i5 = i4 & (-2);
                break;
            case 1399430663:
                i4 = O0o0oOoOo0oOoO0o0O + 144;
                i5 = i4 & (-2);
                break;
            case 1799097894:
                i5 = (O0o0oOoOo0oOoO0o0O + 44) & (-2);
                break;
            default:
                i4 = O0o0oOoOo0oOoO0o0O + 16;
                i5 = i4 & (-2);
                break;
        }
        O0o0oOoOo0oOoO0o0O = i5;
        sb.append(strO0o0oO0o0O0O0OoOo0);
        O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(sb.toString(), map, this.O0OoO0OoOoOo0oO0oO);
    }

    public String playerContent(String str, String str2, List<String> list) throws JSONException {
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-9122), new byte[]{-122, 85, -122, 27, -122, 10, -122, 10, -122, 85, -122, 31, -122, 10, -122, 19, -122, 9, -122, 21, -122, 30, -122, 31, -122, 85, -122, 16, -122, 2});
        HashMap map = new HashMap();
        String[] strArrSplit = str2.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 20935, new byte[]{-118, -57, 69, 3}));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 9773, new byte[]{101, -117, 101, -108, 101, -103, 101, -104, 101, -110, 101, -87, 101, -108, 101, -119, 101, -111, 101, -104}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(strArrSplit[1])));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 30714, new byte[]{-128, -93, -128, -73, -128, -83, -128, -74, -128, -83, -128, -89, -128, -91, -128, -120, -128, -86}), strArrSplit[0]);
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-28425), new byte[]{-126, 97, -126, 97, -126, 113, -126, 111, -126, 98, -126, 101, -126, 74, -126, 102}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0oOo0OoOo0o0o0o0o());
        O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14180, new byte[]{26, -40, -115, 44, -58, -40, -29, 38, -15, -111, -8, -6, 124, 69, 62, 13, -97, 47, -49, -93, -25, -12, -13, -45, 121, -56, 60, -42, 30, 78, -113, 13, -57, -81, -29, -31, -15, -42, -8, -54, 124, 72, -66, 6, -33, 38, 111, -65, -73, -9, 91, -48}).concat(strOO0o0o0O0O0oOoOo0o), map, this.O0OoO0OoOoOo0oO0oO);
        JSONObject jSONObject = o0OoO0oO0oOoO0O0oO().getJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1901, new byte[]{-34, -44, -34, -48, -34, -58, -34, -46}));
        Map map2 = (Map) com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15183, new byte[]{-68, -43, -68, -55, -68, -60, -68, -36, -68, -19, -68, -64, -68, -60, -68, -63, -68, -64, -68, -41})), Map.class);
        if (map2 == null) {
            map2 = new HashMap();
        }
        String strOptString = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9499), new byte[]{-110, -17, -55, 43, 100, -44, -78, 60, -39, 69, -20, -31, -10, 62, -5, 76, -3, -3, 126, -89, 63, 40, 31, -37, -113, -86, 71, -104})).getJSONObject(0).optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-28169), new byte[]{-125, 114, -125, 116, -125, 105}));
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(strOptString);
        o0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o(map2);
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String searchContent(String str, boolean z) {
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2066, new byte[]{-13, 27, 121, -5, -68, -67, -34, 22, 111, 28, 55, -17, 27, -91, 13, -126, 6, -106, 3, 22, -127, -109, -64, -83, 96, 10, 48, 86, -104, 105, 76, 110, -90, 110});
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18821, new byte[]{90, -31, 90, -17, 90, -13, 90, -35, 90, -27, 90, -8, 90, -18}), str);
        O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 357, new byte[]{-56, -36, -56, -63, -56, -62, -56, -57, -56, -118, -56, -98, -56, -99, -56, -117, -56, -119, -56, -109, -56, -116, -56, -113, -56, -127, -56, -105, -56, -120, -56, -120, -56, -108, -56, -117, -56, -105, -56, -98, -56, -111, -56, -101, -56, -102, -56, -109, -56, -100, -56, -98}).concat(strOO0o0O0O0o0o0oOo0o), map, this.O0OoO0OoOoOo0oO0oO);
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(O0OoO0OoOoOo0oO0oO(o0OoO0oO0oOoO0O0oO().getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-6417), new byte[]{-34, -38, -34, -33, -34, -54, -34, -33}))));
    }
}
