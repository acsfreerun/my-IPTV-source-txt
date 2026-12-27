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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class HuyaLive extends Spider {
    public static int O0o0oOoOo0oOoO0o0O = 1444101846;
    public JSONObject O0OoO0OoOoOo0oO0oO;

    public HuyaLive() {
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-9360), new byte[]{-57, 125, -57, 96, -57, 99, -57, 102, -57, 98, -57, 42, -57, 60, -57, 61, -57, 113, -57, 117, -57, 105, -57, 123, -57, 55, -57, 123, -57, 127, -57, 116, -57, 43, -57, 108, -57, 114, -57, 127, -57, 96, -57, 46, -57, 96, -57, 109, -57, 96});
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 11315, new byte[]{83, -97, 83, -125, 83, -125, 83, -121, 83, -124, 83, -51, 83, -40, 83, -40, 83, -128, 83, -128, 83, -128, 83, -39, 83, -97, 83, -126, 83, -114, 83, -106, 83, -39, 83, -108, 83, -104, 83, -102});
        StringBuilder sb = new StringBuilder(75);
        sb.append("嚺嚪嚣嚵嚽囟嚣嚜嚔嚟嚗嚎嚍囓囏囍囒囓囐囑囖囕囍嚺嚫嚻嚸囁嚞嚌嚳嚈嚪嚶囶囦囦囮囤囥囪囫图嚶嚸嚹嚵嚾嚫嚢嚬囨嚙嚔嚀嚎团嚿嚺嚨嚠嚼囪囿嚜嚀嚅嚟嚆嚙嚁嚌嚃嚍嚑");
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26428, sb.toString());
    }

    public static String O0OoO0OoOoOo0oO0oO(JSONObject jSONObject, ArrayList arrayList) throws JSONException {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            JSONObject jSONObject2 = (JSONObject) obj;
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3016), new byte[]{120, 96, 120, 102, 120, 111, 120, 84, 120, 126, 120, 118, 120, 96}), jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-11722), new byte[]{88, 125, 88, 77, 88, 106, 88, 96, 88, 90, 88, 119, 88, 126, 88, 107})));
            jSONObject3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17504), new byte[]{29, 39, 29, 34, 29, 37, 29, 46, 29, 2, 29, 37, 29, 47, 29, 46, 29, 51}), jSONObject.optInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 17824, new byte[]{103, -55, -77, -100, 89, -127, 44, -102, 22, 31, 11, 116, 5, -16, 2, -85, -127, 2, -64, -53})));
            jSONObject3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22686), new byte[]{43, 80, 21, -27, -118, -70, -59, 1, 98, -45, -79, 52, 88, -30, -84, 55, -42, 70, -21, 112}), jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24170, new byte[]{32, 45, 16, 124, 8, 99, 4, 121, 2, 96, 1, 99, 0, -20, -128, 14, 64, 65, -96, 125, 80, 109})));
            jSONObject3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 15840, new byte[]{-2, 56, -2, 59, -2, 47, -2, 56, -2, 41, -2, 35, -2, 58, -2, 42, -2, 50, -2, 20, -2, 43, -2, 39}), jSONObject.optLong(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4178, new byte[]{-83, -126, -83, -66, -83, -100, -83, -117, -83, -99, -83, -117, -83, -128, -83, -102, -83, -117, -83, -100, -83, -69, -83, -121, -83, -118})));
            jSONObject3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-7298), new byte[]{-7, 71, -7, 76, -7, 69, -7, 74, -7, 74, -7, 65, -7, 72, -7, 109, -7, 64}), jSONObject.optLong(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14868, new byte[]{11, -112, 11, -65, 11, -108, 11, -99, 11, -110, 11, -110, 11, -103, 11, -112, 11, -75, 11, -104})));
            jSONObject3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 22006, new byte[]{-96, -78, -96, -76, -96, -93, -96, -126, -96, -87, -96, -96, -96, -81, -96, -81, -96, -92, -96, -83, -96, -120, -96, -91}), jSONObject.optLong(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-10014), new byte[]{20, -16, 10, 29, 5, 82, -126, -15, -63, 10, 96, -52, 48, 51, 24, 71, -116, 122, -58, 111, -29, 105, 113, -53, 56, -91})));
            jSONObject3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16301, new byte[]{124, 40, 124, 34, 124, 56, 124, 27, 124, 60, 124, 34}), jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-30870), new byte[]{-81, -60, -81, -16, -81, -39, -81, -62, -81, -26, -81, -64, -81, -35})));
            jSONObject3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19154, new byte[]{-19, -14, -19, -7, -19, -32, -19, -42, -19, -2, -19, -27, -19, -5, -19, -48, -19, -13, -19, -7, -19, -5}), jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10854, new byte[]{-1, -35, -1, -24, -1, -62, -1, -40, -1, -17, -1, -64, -1, -38, -1, -57, -1, -19, -1, -63, -1, -54, -1, -53})));
            jSONObject3.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28097), new byte[]{10, -17, 10, -21, 10, -12, 10, -46, 10, -11, 10, -21}), jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 18115, new byte[]{-39, -95, -39, -102, -39, -66, -39, -95, -39, -121, -39, -96, -39, -66})));
            jSONObject3.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 19552, new byte[]{-113, 67, -113, 70, -113, 90, -113, 105, -113, 65, -113, 90, -113, 68, -113, 111, -113, 76, -113, 70, -113, 68}), jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 8140, new byte[]{-124, 83, -124, 105, -124, 78, -124, 80, -124, 101, -124, 75, -124, 82, -124, 78, -124, 107, -124, 70, -124, 78, -124, 78})));
            jSONObject3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4781, new byte[]{65, 19, 32, -47, 16, 40, 8, 124, -124, 118, 66, 127, 33, 96}), jSONObject2.optInt(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26110, new byte[]{-102, -113, -102, -91, -102, -115, -102, -111, -102, -80, -102, -126, -102, -108, -102, -124}), 0));
            jSONObject3.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13931, new byte[]{-107, 84, 74, -14, 37, 57, -110, -12, 73, 50, -92, -35, -46, 49, -23, 100, 116, -12, 58, 39, -99, 64}), jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-3753), new byte[]{-71, 90, -71, 109, -71, 64, -71, 90, -71, 89, -71, 69, -71, 72, -71, 80, -71, 103, -71, 72, -71, 68, -71, 76}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 10679, new byte[]{23, -88, 49, 13})));
            arrayList2.add(jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17323), new byte[]{-111, -48, 72, -107, -92, 1, 82, 71, 41, 106, -108, -31, -54, 39, -27, 90, 114, -33, -71, 41, -36, -55, 110, 55}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 8750, new byte[]{-119, -97, 24, 59})) + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 5884, new byte[]{-19, 38}) + oO0O0O0O0oOoO0O0Oo.o0o0o0oOoO0oOo0OoO(jSONObject3.toString().getBytes()));
        }
        return TextUtils.join(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-16227), new byte[]{6, -20}), arrayList2);
    }

    public static void o0OoO0oO0oOoO0O0oO(ArrayList arrayList, LinkedHashMap linkedHashMap, JSONArray jSONArray) {
        for (int i = 0; jSONArray != null && i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15367), new byte[]{-51, -34, -51, -24, -51, -58, -51, -35, -51, -39, -51, -60, -51, -54, -51, -45, -51, -21, -51, -59, -51, -54, -51, -61}));
                if (!strOptString.isEmpty() && !linkedHashMap.containsKey(strOptString)) {
                    linkedHashMap.put(strOptString, Boolean.TRUE);
                    arrayList.add(jSONObjectOptJSONObject);
                }
            }
        }
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws IllegalAccessException, JSONException, ClassNotFoundException, IllegalArgumentException {
        String str3 = (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(map, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8685, new byte[]{-8, 26, -8, 21, -8, 27}), this.O0OoO0OoOoOo0oO0oO.optString(str));
        StringBuilder sb = new StringBuilder();
        sb.append(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1240, O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(79, "虯䍷ꇵ킰栓됊\uda37\ued23盱무\uddd6滾㜀ᯁඣ蚌䍘⇘邲젃\ue418\uf278祬볥\ude2b\uef44瞾㮸鶌亂Ꝇ폑\ue9e3璣㨞鵍컸\ue702珎릠\udc9d\uee52睞㯲鷳亀꜖反ꦐ咇ꨁ핞\uead1\uf527竔봧\udeeb\uef2d\uf7fa箴㶍Ẑ轜䟉⎿ᆈࢶ萗쉑愣タ顡䱄♰鍥짡\ue48b爅㤍")));
        sb.append(str3);
        JSONArray jSONArray = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oOo0oO0oOo0Oo0o0oO(new byte[]{113, 90, -72, -50, -36, 62, -18, 72, 119, 114, 59, -74}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22079, sb, str2), null, null)).optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3197, new byte[]{30, 99, 15, 98, -121, -11, -61, -95})).getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 29617, new byte[]{109, -6, 54, -82, -101, 19, -51, -46, 102, -86}));
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
            oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26678, new byte[]{7, 69, 7, 70, 7, 88, 7, 80, 7, 88, 7, 92, 7, 86, 7, 96, 7, 82, 7, 83, 7, 82})));
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29095), new byte[]{-124, -2, 66, 37, 33, 81, -112, -32, 72, 38, 36, 64, 18, 103, 9, 106, 4, -16, -126, 43, 65, 78, 32, -2})));
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8324), new byte[]{-37, 98, -37, 115, -37, 97, -37, 119, -37, 112, -37, 122, -37, 100, -37, 126, -37, 118, -37, 108})));
            String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5278), new byte[]{-115, 27, 70, -40, -93, 47, 81, -52, 40, -70, -108, 40, -54, 90, -27, 111, -14, -29, -7, 50}));
            if (!strOptString.isEmpty()) {
                oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(oO0O0O0O0oOoO0O0Oo.o0OoOoOo0O0OoOoOo0(Integer.parseInt(strOptString)));
            }
            arrayList.add(oo0o0o0o0oooo0o0oo);
        }
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(str2, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(arrayList), 0, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0372 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0302  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String detailContent(java.util.List<java.lang.String> r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.HuyaLive.detailContent(java.util.List):java.lang.String");
    }

    public String homeContent(boolean z) throws InterruptedException {
        int i;
        int i2;
        ArrayList arrayList = new ArrayList();
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 27011, new byte[]{118, -3}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-6602), new byte[]{9, 120, 24, 16, 12, -11, 20, -86}), null);
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1712477548;
        O0o0oOoOo0oOoO0o0O = (iO0o0o0oOoO0oOo0OoO != -1530608753 ? iO0o0o0oOoO0oOo0OoO != -125453732 ? iO0o0o0oOoO0oOo0OoO != 1712477548 ? O0o0oOoOo0oOoO0o0O + 46 : O0o0oOoOo0oOoO0o0O + 162 : O0o0oOoOo0oOoO0o0O + 88 : O0o0oOoOo0oOoO0o0O + 210) & (-2);
        arrayList.add(o0ooo0oo0oooo0o0oo);
        switch ((-1967540199) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -1967540199:
                i = O0o0oOoOo0oOoO0o0O + 218;
                break;
            case -1644693466:
                i = O0o0oOoOo0oOoO0o0O + 104;
                break;
            case -1406676135:
                i = O0o0oOoOo0oOoO0o0O + 160;
                break;
            case 1719348013:
                i = ((O0o0oOoOo0oOoO0o0O + 72) & (-2)) + 154;
                break;
            default:
                i = O0o0oOoOo0oOoO0o0O + 60;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i & (-2);
        String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-4466), new byte[]{14, -77});
        byte[] bArr = {125, -16, -31, -27, -120, -1, 118, 5};
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27086;
        int iO0O0oO0O0oO0O0o0Oo2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-182356588);
        O0o0oOoOo0oOoO0o0O = (iO0O0oO0O0oO0O0o0Oo2 != -1452158390 ? iO0O0oO0O0oO0O0o0Oo2 != -182356588 ? O0o0oOoOo0oOoO0o0O + 150 : O0o0oOoOo0oOoO0o0O + 204 : ((O0o0oOoOo0oOoO0o0O + 216) & (-2)) + 138) & (-2);
        com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo2 = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(strO0o0oO0o0O0O0OoOo0, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0O0oO0O0oO0O0o0Oo, bArr), null);
        switch (1781449426 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case 438258085:
                i2 = O0o0oOoOo0oOoO0o0O + 132;
                break;
            case 469281748:
                i2 = ((O0o0oOoOo0oOoO0o0O + 162) & (-2)) + 48;
                break;
            case 1781449426:
                i2 = O0o0oOoOo0oOoO0o0O + 170;
                break;
            case 1893697849:
                i2 = O0o0oOoOo0oOoO0o0O + 110;
                break;
            default:
                i2 = O0o0oOoOo0oOoO0o0O + 238;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i2 & (-2);
        arrayList.add(o0ooo0oo0oooo0o0oo2);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31713), new byte[]{92, -71});
        byte[] bArr2 = {82, -97, 102, -16, 113, 39, 111, -14};
        int iO0O0oO0O0oO0O0o0Oo3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 9246;
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-1269624807);
        O0o0oOoOo0oOoO0o0O = (iO0Oo0o0O0o0o0o0O0o != -1269624807 ? iO0Oo0o0O0o0o0o0O0o != 1944684426 ? O0o0oOoOo0oOoO0o0O + 126 : ((O0o0oOoOo0oOoO0o0O + 220) & (-2)) + 160 : O0o0oOoOo0oOoO0o0O + 18) & (-2);
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(strOO0o0o0O0O0oOoOo0o, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0O0oO0O0oO0O0o0Oo3, bArr2), null));
        int iO0o0o0oOoO0oOo0OoO2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 893400346;
        O0o0oOoOo0oOoO0o0O = (iO0o0o0oOoO0oOo0OoO2 != -1930405400 ? iO0o0o0oOoO0oOo0OoO2 != 893400346 ? O0o0oOoOo0oOoO0o0O + 212 : O0o0oOoOo0oOoO0o0O + 198 : ((O0o0oOoOo0oOoO0o0O + 162) & (-2)) + 170) & (-2);
        byte[] bArr3 = {59, -41};
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-22723);
        int iO0o0o0oOoO0oOo0OoO3 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-1864996456);
        O0o0oOoOo0oOoO0o0O = (iO0o0o0oOoO0oOo0OoO3 != -1864996456 ? iO0o0o0oOoO0oOo0OoO3 != -1404930234 ? iO0o0o0oOoO0oOo0OoO3 != 1929200884 ? O0o0oOoOo0oOoO0o0O + 136 : O0o0oOoOo0oOoO0o0O + 180 : ((O0o0oOoOo0oOoO0o0O + 218) & (-2)) + 82 : O0o0oOoOo0oOoO0o0O + 216) & (-2);
        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0o0oOoOo0oOoO0o0O, bArr3), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17740), new byte[]{41, -28, 119, -70, 69, -36, -39, 74}), null));
        this.O0OoO0OoOoOo0oO0oO = new JSONObject();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CountDownLatch countDownLatch = new CountDownLatch(arrayList.size());
        int iO0Oo0o0O0o0o0o0O0o2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 149797029;
        O0o0oOoOo0oOoO0o0O = (iO0Oo0o0O0o0o0o0O0o2 != -1948292120 ? iO0Oo0o0O0o0o0o0O0o2 != 149797029 ? iO0Oo0o0O0o0o0o0O0o2 != 1948010287 ? O0o0oOoOo0oOoO0o0O + 100 : O0o0oOoOo0oOoO0o0O + 172 : O0o0oOoOo0oOoO0o0O + 50 : ((O0o0oOoOo0oOoO0o0O + 118) & (-2)) + 242) & (-2);
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            int i5 = i4 + 1;
            AwInit.O0o0oOoOo0oOoO0o0O.execute(new com.github.catvod.spider.merge.Oo0O0O0o0oOoO0o0Oo.o0OoO0oO0oOoO0O0oO(this, concurrentHashMap, (com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO) arrayList.get(i4), countDownLatch, 4));
            int i6 = O0o0oOoOo0oOoO0o0O;
            if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i6, 58, 7, 1, i6) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) == 0) {
                int iO0o0o0oOoO0oOo0OoO4 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29362264);
                O0o0oOoOo0oOoO0o0O = (iO0o0o0oOoO0oOo0OoO4 != -598629504 ? iO0o0o0oOoO0oOo0OoO4 != -29362264 ? O0o0oOoOo0oOoO0o0O + 144 : O0o0oOoOo0oOoO0o0O + 108 : O0o0oOoOo0oOoO0o0O + 246) & (-2);
            }
            i4 = i5;
        }
        countDownLatch.await();
        int size2 = arrayList.size();
        while (i3 < size2) {
            Object obj = arrayList.get(i3);
            i3++;
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo3 = (com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO) obj;
            if (concurrentHashMap.containsKey(o0ooo0oo0oooo0o0oo3.o0OoO0oO0oOoO0O0oO())) {
                linkedHashMap.put(o0ooo0oo0oooo0o0oo3.o0OoO0oO0oOoO0O0oO(), (List) concurrentHashMap.get(o0ooo0oo0oooo0o0oo3.o0OoO0oO0oOoO0O0oO()));
            }
            O0o0oOoOo0oOoO0o0O = 80;
            if ((com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 7) == 0) {
                int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1854872664);
                O0o0oOoOo0oOoO0o0O = (iOOoO0O0O0o0oOoOoO0 != -1854872664 ? iOOoO0O0O0o0oOoOoO0 != -495041177 ? O0o0oOoOo0oOoO0o0O + 252 : O0o0oOoOo0oOoO0o0O + 184 : O0o0oOoOo0oOoO0o0O + 182) & (-2);
            }
        }
        return O0oOoOoO0O0O0O0o0O.oO0OoOoO0o0Oo0Oo0o(arrayList, linkedHashMap);
    }

    public void init(Context context, String str) {
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-1510835859);
        O0o0oOoOo0oOoO0o0O = (iO0o0oOoOo0oOoO0o0O != -1510835859 ? iO0o0oOoOo0oOoO0o0O != -320490690 ? O0o0oOoOo0oOoO0o0O + 240 : ((O0o0oOoOo0oOoO0o0O + 68) & (-2)) + 210 : O0o0oOoOo0oOoO0o0O + 118) & (-2);
        super.init(context, str);
    }

    public String liveContent(String str) {
        return com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2377), new byte[0]);
    }

    public final O0o0oOoOo0oOoO0o0O oOo0Oo0oO0Oo0O0Oo0(String str) throws JSONException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 101518763;
        O0o0oOoOo0oOoO0o0O = (iO0O0oO0O0oO0O0o0Oo != -1123737201 ? iO0O0oO0O0oO0O0o0Oo != 101518763 ? O0o0oOoOo0oOoO0o0O + 224 : O0o0oOoOo0oOoO0o0O + 188 : ((O0o0oOoOo0oOoO0o0O + 206) & (-2)) + 38) & (-2);
        StringBuilder sb = new StringBuilder();
        byte[] bArr = {85, 114, -86, -7, -43, 50, -22, -45, 117, 34, -70, -110, 93, 123, -82, -123, 87, 57, 43, -61, 21, -93, 10, -113, 5, 91, -126, -39, 65, 57, -96, -64, -48, 121, 104, 67, -76, 96, 90, 115, -83, 100, 86, -84, 43, 34, -107, -49, -54, -67, 101, 71, 50, -40, 25, 51, -116, -37, 70, 51, -93, 72, -47, -6, 104, -92, -76, 3, -38, 91, -19, 126, 118, -93, 59, 33, -99, -62, 78, -68, -89, 13, 83, -101, 41, -72, -108, -104, 74, 5, 37, 72, -110, -47, -55, 39, 100, -47, -78, 54, -39, 22, -20, -10, -10, 63, -5, 86, -3, -31, 126, -99, 63, 29, 31, -62, -113, -68, 71, -47};
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27782;
        switch (167250335 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
            case -1381042878:
                i = ((O0o0oOoOo0oOoO0o0O + 100) & (-2)) + 68;
                break;
            case -540186566:
                i = ((O0o0oOoOo0oOoO0o0O + 190) & (-2)) + 220;
                break;
            case 167250335:
                i = O0o0oOoOo0oOoO0o0O + 128;
                break;
            case 1902390592:
                i = ((O0o0oOoOo0oOoO0o0O + 36) & (-2)) + 30;
                break;
            default:
                i = O0o0oOoOo0oOoO0o0O + 196;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i & (-2);
        sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0o0oOoOo0oOoO0o0O, bArr));
        switch ((-172834031) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) {
            case -2002758318:
                i2 = O0o0oOoOo0oOoO0o0O + 136;
                break;
            case -1644553157:
                i2 = ((O0o0oOoOo0oOoO0o0O + 126) & (-2)) + 142;
                break;
            case -416614314:
                i2 = ((O0o0oOoOo0oOoO0o0O + 20) & (-2)) + 24;
                break;
            case -172834031:
                i2 = O0o0oOoOo0oOoO0o0O + 144;
                break;
            case 466027668:
                i2 = ((O0o0oOoOo0oOoO0o0O + 240) & (-2)) + 200;
                break;
            default:
                i2 = O0o0oOoOo0oOoO0o0O + 216;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i2 & (-2);
        sb.append(str);
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-918014221);
        O0o0oOoOo0oOoO0o0O = (iOOoO0O0O0o0oOoOoO0 != -918014221 ? iOOoO0O0O0o0oOoOoO0 != 517714364 ? iOOoO0O0O0o0oOoOoO0 != 1723453198 ? O0o0oOoOo0oOoO0o0O + 24 : ((O0o0oOoOo0oOoO0o0O + 74) & (-2)) + 64 : ((O0o0oOoOo0oOoO0o0O + 30) & (-2)) + 250 : O0o0oOoOo0oOoO0o0O + 158) & (-2);
        String string = sb.toString();
        int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 397903599;
        O0o0oOoOo0oOoO0o0O = (iO0o0o0oOoO0oOo0OoO != -1510951949 ? iO0o0o0oOoO0oOo0OoO != -17497802 ? iO0o0o0oOoO0oOo0OoO != 397903599 ? O0o0oOoOo0oOoO0o0O + 34 : O0o0oOoOo0oOoO0o0O + 76 : ((O0o0oOoOo0oOoO0o0O + 210) & (-2)) + 174 : ((O0o0oOoOo0oOoO0o0O + 146) & (-2)) + 194) & (-2);
        JSONObject jSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(string, null, null));
        byte[] bArr2 = {-56, 106, 100, 102, 50, 119, -103, 96};
        int iO0Oo0o0O0o0o0o0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17140);
        switch ((-894119585) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) {
            case -894119585:
                i3 = O0o0oOoOo0oOoO0o0O + 112;
                break;
            case -697188795:
                i3 = ((O0o0oOoOo0oOoO0o0O + 102) & (-2)) + 8;
                break;
            case -626650132:
                i3 = ((O0o0oOoOo0oOoO0o0O + 106) & (-2)) + 240;
                break;
            case 148041530:
                i3 = O0o0oOoOo0oOoO0o0O + 220;
                break;
            case 932285552:
                i3 = O0o0oOoOo0oOoO0o0O + 30;
                break;
            default:
                i3 = O0o0oOoOo0oOoO0o0O + 86;
                break;
        }
        O0o0oOoOo0oOoO0o0O = i3 & (-2);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0Oo0o0O0o0o0o0O0o, bArr2));
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        while (jSONArrayOptJSONArray != null) {
            int iO0O0oO0O0oO0O0o0Oo2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1493911567;
            O0o0oOoOo0oOoO0o0O = (iO0O0oO0O0oO0O0o0Oo2 != 1296454037 ? iO0O0oO0O0oO0O0o0Oo2 != 1493911567 ? O0o0oOoOo0oOoO0o0O + 138 : O0o0oOoOo0oOoO0o0O + 46 : O0o0oOoOo0oOoO0o0O + 100) & (-2);
            if (i6 >= jSONArrayOptJSONArray.length()) {
                return new O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 147, new byte[]{-10, 27, -5, 87, -3, -5}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26145), new byte[]{-63, 23, -63, 25, -63, 20}), arrayList);
            }
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i6);
            if (jSONObjectOptJSONObject == null) {
                if ((com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (((((r4 + 80) * (r4 + 80)) * 7) - 1) - O0o0oOoOo0oOoO0o0O)) == 0) {
                    switch (1496203058 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) {
                        case -2141318525:
                            i5 = ((O0o0oOoOo0oOoO0o0O + 220) & (-2)) + 94;
                            break;
                        case 311235632:
                            i5 = ((O0o0oOoOo0oOoO0o0O + 184) & (-2)) + 176;
                            break;
                        case 810787894:
                            i5 = ((O0o0oOoOo0oOoO0o0O + 66) & (-2)) + 72;
                            break;
                        case 1496203058:
                            i5 = O0o0oOoOo0oOoO0o0O + 134;
                            break;
                        default:
                            i5 = O0o0oOoOo0oOoO0o0O + 206;
                            break;
                    }
                    O0o0oOoOo0oOoO0o0O = i5 & (-2);
                }
            } else {
                long jOptDouble = (long) jSONObjectOptJSONObject.optDouble(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28301), new byte[]{33, 122, -112, -25, 72, 35}), 0.0d);
                String strOptString = jSONObjectOptJSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24919, new byte[]{-52, 33, -52, 38, -52, 41, -52, 32, -52, 4, -52, 54, -52, 44, -52, 45, -52, 0, -52, 46, -52, 33, -52, 40}));
                if (jOptDouble > 0) {
                    if (strOptString.isEmpty()) {
                        if ((com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (((((r4 + 18) * (r4 + 18)) * 7) - 1) - O0o0oOoOo0oOoO0o0O)) == 0) {
                            switch (394636835 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o()) {
                                case -349551246:
                                    i4 = ((O0o0oOoOo0oOoO0o0O + 102) & (-2)) + 240;
                                    break;
                                case -313379286:
                                    i4 = ((O0o0oOoOo0oOoO0o0O + 32) & (-2)) + 40;
                                    break;
                                case -35120963:
                                    i4 = O0o0oOoOo0oOoO0o0O + 222;
                                    break;
                                case 394636835:
                                    i4 = O0o0oOoOo0oOoO0o0O + 50;
                                    break;
                                case 927658683:
                                    i4 = ((O0o0oOoOo0oOoO0o0O + 60) & (-2)) + 138;
                                    break;
                                default:
                                    i4 = O0o0oOoOo0oOoO0o0O + 140;
                                    break;
                            }
                            O0o0oOoOo0oOoO0o0O = i4 & (-2);
                        }
                    } else {
                        if (i6 == 0) {
                            this.O0OoO0OoOoOo0oO0oO.put(str, String.valueOf(jOptDouble));
                        }
                        arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0OoO0OoOoOo0oO0oO(strOptString, String.valueOf(jOptDouble)));
                    }
                }
            }
            i6++;
            if ((((O0o0oOoOo0oOoO0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                int iO0o0oOoOo0oOoO0o0O2 = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-543721038);
                O0o0oOoOo0oOoO0o0O = (iO0o0oOoOo0oOoO0o0O2 != -1960824942 ? iO0o0oOoOo0oOoO0o0O2 != -543721038 ? iO0o0oOoOo0oOoO0o0O2 != 1498607918 ? O0o0oOoOo0oOoO0o0O + 42 : O0o0oOoOo0oOoO0o0O + 32 : O0o0oOoOo0oOoO0o0O + 120 : O0o0oOoOo0oOoO0o0O + 66) & (-2);
            }
        }
        return new O0o0oOoOo0oOoO0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 147, new byte[]{-10, 27, -5, 87, -3, -5}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-26145), new byte[]{-63, 23, -63, 25, -63, 20}), arrayList);
    }

    public String playerContent(String str, String str2, List<String> list) throws NumberFormatException {
        int i;
        JSONObject jSONObject = new JSONObject(oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(str2));
        String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30951), new byte[]{73, -73, 73, -79, 73, -76, 73, -94, 73, -95, 73, -84, 73, -116, 73, -94, 73, -95, 73, -88}));
        long jOptLong = jSONObject.optLong(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6917, new byte[]{-19, -36, -10, -92, -5, 14, -3, -58, -2, -65, -1, 3, 127, -62, 63, -66, 31, -97, 15, -93, 7, -110, -125, -103}));
        int iOptInt = jSONObject.optInt(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-10231), new byte[]{54, 8, 54, 2, 54, 28, 54, 59, 54, 15, 54, 27, 54, 9}), 0);
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 22506, new byte[]{-102, -79, -102, -83, -102, -83, -102, -87, -102, -29, -102, -10, -102, -10, -102, -82, -102, -84, -102, -87, -102, -9, -102, -79, -102, -84, -102, -96, -102, -72, -102, -9, -102, -70, -102, -74, -102, -76});
        byte[] bArrHuyaWup = MyCrypto.huyaWup(strOptString.getBytes(), oO0Oo0o0oO0o0Oo0Oo.o0o0oO0o0O0O0OoOo0());
        O0OoOoO0OoO0o0O0Oo o0OoOoO0OoO0o0O0Oo = new O0OoOoO0OoO0o0O0Oo();
        o0OoOoO0OoO0o0O0Oo.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-7552), new byte[]{30, -61, 30, -28, 30, -15, 30, -25, 30, -65, 30, -46, 30, -9, 30, -12, 30, -16, 30, -21}), com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26347), O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(75, "勤ﵧﻌ＋￬\ufffbﾾﾝ羔㾙ᾑ辈䞌⏓ᇌ࣏яȏį肿쁷怑〸顗책\ue652獑릨岰⸃靯쯽\ue5b4犃㥕\u1c8e蹬䜗ꎧ击⣕鑂쨟\ue573狨㤡\u1ccaา蝁䏵ꆦ탌\ue82d\uf46a縉絅㺯ἷ迓䞱⎆ᆇࣜяȐ脬삺\ue069瀓㠿鰽츽\ue73b玷맩")));
        o0OoOoO0OoO0o0O0Oo.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14045, new byte[]{-113, 44, -113, 16, -113, 8, -113, 7, -113, 14, -113, 8}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11288), new byte[]{-1, -12, -1, -23, -1, -22, -1, -17, -1, -21, -1, -93, -1, -75, -1, -76, -1, -7, -1, -69, -1, -2, -1, -30, -1, -23, -1, -16, -1, -68, -1, -16, -1, -29, -1, -32}));
        o0OoOoO0OoO0o0O0Oo.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-15439), new byte[]{-54, 109, -27, 120, 114, -27, 57, 49, 28, -57, -114, 63, -57, 92, 99, -71, -79, -98, -40, -100, -20, 2, -10, 92}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-26958), new byte[]{99, -101, 49, -115, 24, -114, -116, 19, 70, 86, 35, 124, -111, -18, -56, -77, 100, 10, 50, 94, 25, 118, -116, -93, 70, 62, -93, 14, 81, -26, -88, -67, -44, 20}));
        o0OoOoO0OoO0o0O0Oo.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11770, new byte[]{-119, -73, -60, -105, -30, 31, -15, 89, -8, -20, 124, 42, -66, 85}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-491), new byte[]{50, 29, 50, 1, 50, 1, 50, 5, 50, 6, 50, 79, 50, 90, 50, 90, 50, 24, 50, 91, 50, 29, 50, 0, 50, 12, 50, 20, 50, 91, 50, 22, 50, 26, 50, 24, 50, 90}));
        byte[] bArr = O0O0o0OoOo0oO0oO0o.oOo0oOoOo0Oo0Oo0O0(strOO0o0o0O0O0oOoOo0o, bArrHuyaWup, o0OoOoO0OoO0o0O0Oo).O0OoO0OoOoOo0oO0oO;
        if (bArr == null) {
            bArr = new byte[0];
        }
        String str3 = new String(MyCrypto.huyaWs(bArr, oO0Oo0o0oO0o0Oo0Oo.o0o0oO0o0O0O0OoOo0()), StandardCharsets.UTF_8);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str4 : str3.split(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-7828), new byte[]{6, 68}))) {
            if (!str4.isEmpty()) {
                int iIndexOf = str4.indexOf(61);
                if (iIndexOf < 0) {
                    linkedHashMap.put(str4, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 3480, new byte[0]));
                } else {
                    linkedHashMap.put(str4.substring(0, iIndexOf), str4.substring(iIndexOf + 1));
                }
            }
        }
        if (linkedHashMap.containsKey(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-31199), new byte[]{56, -104, 56, -110}))) {
            String str5 = (String) oO0O0O0O0oOoO0O0Oo.oO0OoOoO0o0Oo0Oo0o(linkedHashMap, com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-18192), new byte[]{-66, 126, -66, 105, -66, 100, -66, 109, -66, 120}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5685), new byte[]{-125, -93, -125, -65, -125, -80, -125, -87, -125, -112, -125, -66, -125, -82, -125, -109, -125, -90, -125, -70, -125, -92}));
            try {
                i = Integer.parseInt((String) linkedHashMap.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-20237), new byte[]{-86, 53})));
            } catch (Exception unused) {
                i = 0;
            }
            boolean z = i == 103;
            long jCurrentTimeMillis = System.currentTimeMillis() + jOptLong;
            String strOoO0oOoO0O0Oo0oO0o = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(jCurrentTimeMillis + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15796, new byte[]{79, -82}) + str5 + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-14643), new byte[]{-96, -17}) + i);
            long j = jOptLong & 4294967295L;
            long j2 = (jOptLong & (-4294967296L)) | (((j << 8) | (j >>> 24)) & 4294967295L);
            long j3 = z ? jOptLong : j2;
            String strOOo0Oo0oO0Oo0O0Oo0 = oO0O0O0O0oOoO0O0Oo.oOo0Oo0oO0Oo0O0Oo0((String) linkedHashMap.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18951), new byte[]{-71, 26, -36, -45})));
            String str6 = oO0O0O0O0oOoO0O0Oo.O0o0oOoOo0oOoO0o0O(strOOo0Oo0oO0Oo0O0Oo0).split(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-13885), new byte[]{-87, -109}))[0];
            String str7 = (String) linkedHashMap.get(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28466), new byte[]{-100, -75, 78, 18, 39, 100, -109, -15, -55, -95, 100, -125}));
            StringBuilder sbOO0oO0oOo0oO0oO0Oo = O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(str6);
            sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8605), new byte[]{-2, 28}));
            sbOO0oO0oOo0oO0oO0Oo.append(j3);
            sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 8916, new byte[]{-119, 29}));
            sbOO0oO0oOo0oO0oO0Oo.append(strOptString);
            sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14465, new byte[]{35, 51}));
            sbOO0oO0oOo0oO0oO0Oo.append(strOoO0oOoO0O0Oo0oO0o);
            sbOO0oO0oOo0oO0oO0Oo.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6352, new byte[]{-69, 109}));
            sbOO0oO0oOo0oO0oO0Oo.append(str7);
            String strOoO0oOoO0O0Oo0oO0o2 = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.OoO0oOoO0O0Oo0oO0o(sbOO0oO0oOo0oO0oO0Oo.toString());
            String strValueOf = String.valueOf((long) (((new Random().nextDouble() + (((long) ((r4.nextDouble() + Long.parseLong(str7, 16)) * 1000.0d)) % 10000000000L)) * 1000.0d) % 4.294967295E9d));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16099), new byte[]{29, 116, 29, 112, 29, 80, 29, 102, 29, 96, 29, 113, 29, 102, 29, 119}), strOoO0oOoO0O0Oo0oO0o2);
            linkedHashMap2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 7963, new byte[]{113, -48, -72, -96, -36, 61, -18, 93, 119, 119, -69, -24}), str7);
            linkedHashMap2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 17443, new byte[]{100, 19, -78, 85, -39, 105, -20, -27, 118, 34}), String.valueOf(jCurrentTimeMillis));
            linkedHashMap2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4193, new byte[]{12, 118, 6, 126, -125, 124, 65, -14, 32, -92}), str5);
            linkedHashMap2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30917), new byte[]{13, -112, 13, -126, 13, -106}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22903), new byte[]{64, -26}));
            linkedHashMap2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-10186), new byte[]{82, 124, 82, 105}), (String) linkedHashMap.get(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 27113, new byte[]{-72, -113, -72, -101})));
            linkedHashMap2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14011, new byte[]{69, 56, 34, -62}), oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(strOOo0Oo0oO0Oo0O0Oo0));
            linkedHashMap2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 17424, new byte[]{125, 112}), String.valueOf(i));
            if (z) {
                linkedHashMap2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14908, new byte[]{91, -95, 91, -67, 91, -80}), String.valueOf(jOptLong));
                linkedHashMap2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21291), new byte[]{-103, -122, 76, -116, -90, 21, -45, 90}), strValueOf);
            } else {
                linkedHashMap2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 14952, new byte[]{-112, 78}), String.valueOf(j2));
            }
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                if (entry.getValue() != null) {
                    if (sb.length() > 0) {
                        sb.append('&');
                    }
                    sb.append((String) entry.getKey());
                    sb.append('=');
                    sb.append((String) entry.getValue());
                }
            }
            str3 = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-8958), new byte[]{37, 13, 37, 6, 37, 31, 37, 61, 37, 29, 37, 2})));
        O0OoO0OoOoOo0oO0oO.O0OoO0o0o0oOo0oO0O(new byte[]{16, -87}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-16229), sb2, strOptString);
        sb2.append(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 11438, new byte[]{115, 10, 115, 67, 115, 74, 115, 81, 115, 31}));
        sb2.append(str3);
        String strO0OoOoO0OoO0o0O0Oo = O0OoO0OoOoOo0oO0oO.O0OoOoO0OoO0o0O0Oo(new byte[]{59, -35, 59, -103, 59, -106, 59, -100, 59, -102, 59, -99, 59, -64, 59, -50, 59, -59, 59, -58}, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-11893), sb2);
        if (iOptInt > 0) {
            strO0OoOoO0OoO0o0O0Oo = O0OoO0OoOoOo0oO0oO.o0Oo0o0O0o0o0o0O0o(new byte[]{-30, 24, -30, 76, -30, 95, -30, 74, -30, 87, -30, 81, -30, 3}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 29508, O0OoO0OoOoOo0oO0oO.oO0oO0oOo0oO0oO0Oo(strO0OoOoO0OoO0o0O0Oo), iOptInt);
        }
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-27582), new byte[]{-20, -52, -20, -53, -20, -34, -20, -56, -20, -112, -20, -35, -20, -40, -20, -37, -20, -33, -20, -60}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8270), O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(75, "\u0d45ൕ൜ൊൂഠ൜ൣ൫ൠ൨൱൲ബരലഭബയമഩപല\u0d45ൔൄോൡ൳ൌ൷ൕ\u0d49ഉങങ\u0d11ഛചകഔഁ\u0d49േെൊുൔ൝\u0d53ഗ൦൫ൿ൱ഝീ\u0d45ൗൟൃകഀൣൿൺൠ൹൦ൾ൳ർ൲൮")));
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-22959), new byte[]{24, -44, -116, 47, -58, 71, -29, 112, 113, -30, 56, -85}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-5481), new byte[]{-8, -4, -4, 62, -2, 81, -1, 98, 127, -6, 63, -2, -97, -51, -49, -34, 103, -113, 51, -117, -103, -119, -52, -47, 102, 23, 51, 74, 25, -26, -116, -82, -58, 73, -29, 80, 113, -10, 56, -95}));
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(strO0OoOoO0OoO0o0O0Oo);
        o0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o(map);
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String searchContent(String str, boolean z, String str2) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        String strOptString;
        if (!str2.equals(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-18552), new byte[]{65, 74}))) {
            return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 167, new byte[0]);
        }
        String str3 = null;
        JSONObject jSONObjectOptJSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8332, new byte[]{33, 57, 33, 37, 33, 37, 33, 33, 33, 34, 33, 107, 33, 126, 33, 126, 33, 34, 33, 52, 33, 48, 33, 35, 33, 50, 33, 57, 33, 127, 33, 50, 33, 53, 33, 63, 33, 127, 33, 57, 33, 36, 33, 40, 33, 48, 33, 127, 33, 50, 33, 62, 33, 60, 33, 110, 33, 60, 33, 108, 33, 2, 33, 52, 33, 48, 33, 35, 33, 50, 33, 57, 33, 119, 33, 53, 33, 62, 33, 108, 33, 54, 33, 52, 33, 37, 33, 2, 33, 52, 33, 48, 33, 35, 33, 50, 33, 57, 33, 18, 33, 62, 33, 63, 33, 37, 33, 52, 33, 63, 33, 37, 33, 119, 33, 32, 33, 108}) + oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(str) + com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24718), new byte[]{-89, 53, -45, -4, 105, -83, -76, -122, -38, 76, 109, 8, 54, -70, 27, 56, 13, -102, -122, -25, -61, 79, -31, -64, 112, -93, -72, 29, 92, 11, 46, 54, 23, 56, -117, -96, -59, -81, -30, -120, 113, 6, -72, -35, 92, 47, 46, 90, -105, 118, 75, -1, 37, -96, 18, -33, -119, 65, 68, -98, 34, 46, 17, 65, -120, -32, 68, 56, 34, 24, -111, 32, 72, -71, 36, 98, -110, 81, -55, 101, -28, -23, -14, 54, -7, 86, -4, -84, -2, 120}), null, null)).optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 28368, new byte[]{2, 65, 1, 124, 0, -1, 0, 54, -128, 76, 64, 127, -96, 123, -48, 97}));
        int i = 8;
        if (jSONObjectOptJSONObject == null) {
            jSONArrayOptJSONArray = null;
        } else {
            jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-23197), new byte[]{43, 18})).optJSONArray(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-19682), new byte[]{115, -49, 115, -59, 115, -54, 115, -37}));
        }
        if (jSONObjectOptJSONObject == null) {
            jSONArrayOptJSONArray2 = null;
        } else {
            jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONObject(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-31477), new byte[]{111, -29})).optJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13390, new byte[]{-79, -34, -79, -43, -79, -39, -79, -55}));
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < jSONArrayOptJSONArray.length()) {
            JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i2);
            String strOptString2 = jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 27232, new byte[]{-87, 0, -87, 7, -87, 8, -87, 1, -87, 60, -87, 17, -87, 2, -87, 18, -87, 10, -87, 11, -87, 3, -87, 31, -87, 3, -87, 5, -87, 29}));
            String strOptString3 = jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 13582, new byte[]{42, -48, 42, -41, 42, -40, 42, -47, 42, -20, 42, -37, 42, -33, 42, -60, 42, -51, 42, -47, 42, -39, 42, -55, 42, -40, 42, -50, 42, -48, 42, -41, 42, -55}));
            if (strOptString3.isEmpty()) {
                strOptString3 = jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 20920, new byte[]{34, -81, 34, -88, 34, -89, 34, -82, 34, -109, 34, -65, 34, -95, 34, -96, 34, -83, 34, -113, 34, -93, 34, -82, 34, -95}));
            }
            long jOptLong = jSONObject.optLong(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 7770, new byte[]{-87, -64, -87, -35, -87, -45}));
            byte[] bArr = new byte[i];
            // fill-array-data instruction
            bArr[0] = -21;
            bArr[1] = 72;
            bArr[2] = -21;
            bArr[3] = 72;
            bArr[4] = -21;
            bArr[5] = 88;
            bArr[6] = -21;
            bArr[7] = 85;
            long jOptLong2 = jSONObject.optLong(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8936, bArr));
            if (jSONArrayOptJSONArray2 != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= jSONArrayOptJSONArray2.length()) {
                        strOptString = null;
                        break;
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i3);
                    if (jSONObjectOptJSONObject2 != null) {
                        if (jSONObjectOptJSONObject2.optLong(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 10017, new byte[]{-41, -9, 107, -88, -75, -124})) == jOptLong) {
                            if (jSONObjectOptJSONObject2.optLong(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10798, new byte[]{111, -97, 111, -97, 111, -113, 111, -126})) == jOptLong2) {
                                strOptString = jSONObjectOptJSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-20355), new byte[]{-74, -68, -74, -96, -74, -93, -74, -96, -74, -107, -74, -94, -74, -84}));
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i3++;
                }
            } else {
                strOptString = str3;
            }
            com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo();
            if (strOptString == null || strOptString.isEmpty()) {
                strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 11265, new byte[]{-14, 107, 121, 99, 60, -23, -98, 46, -49, 126, 103, -7, 51, -84}));
            }
            oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(strOptString);
            oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(strOptString3);
            oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(strOptString2);
            oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(oO0O0O0O0oOoO0O0Oo.o0OoOoOo0O0OoOoOo0(jSONObject.optInt(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1045, new byte[]{114, 92, -71, 124, -36, -29, 110, 34, 55, 124, 27, -27, -115, -89, -58, -112, 99, 19, -79, -43, -40, -125, 108, 13, -74, 88, -37, 110, 109, -29, -74, -78}), 0)));
            arrayList.add(oo0o0o0o0oooo0o0oo);
            i2++;
            str3 = null;
            i = 8;
        }
        return oO0o0O0oOoOoO0OoOo.O0O0o0OoOo0oO0oO0o(str2, oO0o0O0oOoOoO0OoOo.O0oOoOoO0O0O0O0o0O(arrayList), 0, 20, 0);
    }

    public String searchContent(String str, boolean z) {
        return searchContent(str, z, com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11385), new byte[]{116, 20}));
    }
}
