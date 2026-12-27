package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.Oo0OoO0O0o0OoO0O0o;
import com.github.catvod.spider.merge.oOo0O0Oo0o0oOoOo0O.oO0oO0oOo0oO0oO0Oo;
import com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.O0O0o0OoOo0oO0oO0o;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class AppMq extends Spider {
    public static int O0oOoOoO0O0O0O0o0O = 1912915870;
    public final com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.o0OoO0oO0oOoO0O0oO O0OoO0OoOoOo0oO0oO = new com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.o0OoO0oO0oOoO0O0oO();
    public final JSONObject O0o0oOoOo0oOoO0o0O;

    public AppMq() {
        this.O0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() != 0 ? null : com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oOo0Oo0oO0Oo0O0Oo0.o0OoOoOo0O0OoOoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23098), new byte[]{-43, 19, -43, 42, -43, 45, -43, 52}));
    }

    public static String O0OoO0OoOoOo0oO0oO(String str) {
        try {
            ArrayList arrayListO0O0o0OoOo0oO0oO0o = null;
            if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() == 0) {
                arrayListO0O0o0OoOo0oO0oO0o = O0O0o0OoOo0oO0oO0o.O0O0o0OoOo0oO0oO0o(str, String.class);
            }
            if (arrayListO0O0o0OoOo0oO0oO0o == null) {
                return com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 2279, new byte[0]);
            }
            return O0OoO0OoOoOo0oO0oO.O0oOo0OoOo0o0o0o0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4733, new byte[]{-111, 57, 72, -93, 36, 102}), arrayListO0O0o0OoOo0oO0oO0o);
        } catch (Exception unused) {
            return com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-17033), new byte[0]);
        }
    }

    public static JSONObject o0OoO0oO0oOoO0O0oO(JSONObject jSONObject) throws JSONException {
        return new JSONObject(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO(jSONObject.getJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 11681, new byte[]{-46, -84, -23, 5, 116, -58, -70, 56})).getString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23277, new byte[]{-103, -90}))));
    }

    public final ArrayList O0o0oOoOo0oOoO0o0O(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (!com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0O0o0OoOo0oO0oO0o(jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-23643), new byte[]{21, 82, 21, 92, 21, 82, 21, 65, 21, 70})))) {
                arrayList.add(new oO0O0O0O0oOoO0O0Oo(jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 11144, new byte[]{56, 101, 56, 105})), jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 1320, new byte[]{86, -97, 86, -111, 86, -98, 86, -105})), oOo0Oo0oO0Oo0O0Oo0(jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-14404), new byte[]{-59, 92, -30, -1, -15, 40}))), jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2722), new byte[]{-66, 29, 95, 82, -81, -10, 87, -84, -85, -108, 85, -104, 42, -118}))));
            } else if ((((O0oOoOoO0O0O0O0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o()) == 0) {
                int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-338336563);
                O0oOoOoO0O0O0O0o0O = (iO0O0oO0O0oO0O0o0Oo != -338336563 ? iO0O0oO0O0oO0O0o0Oo != 490526355 ? iO0O0oO0O0oO0O0o0Oo != 1496157982 ? O0oOoOoO0O0O0O0o0O + 60 : ((O0oOoOoO0O0O0O0o0O + 236) & (-2)) + 194 : ((O0oOoOoO0O0O0O0o0O + 104) & (-2)) + 254 : O0oOoOoO0O0O0O0o0O + 84) & (-2);
            }
        }
        return arrayList;
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException {
        map.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12438, new byte[]{107, 58, 53, -34, -102, -93, -51, 12, -26, -21, 115, 51, -71, -55}), str);
        if (!map.containsKey(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-7227), new byte[]{-113, -15, -113, -20, -113, -6, -113, -5, -113, -20}))) {
            map.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21289), new byte[]{-101, -99, -51, -117, -26, -104, -13, 27, -7, -51}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4935), new byte[]{120, -120, 120, -107, 120, -111, 120, -103}));
        }
        map.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-26307), new byte[]{31, -84, 31, -68, 31, -71, 31, -70}), str2);
        map.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-3630), new byte[]{-77, -34, -77, -60, -77, -41, -77, -56}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-16093), new byte[]{123, 64, 123, 66}));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14331), new byte[]{-5, -110}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-29605), new byte[]{7, -45, -125, -113, -63, -79}));
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15816, new byte[]{-82, 16}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-12930), new byte[]{-126, 104, 65, 66, 32, -31, -112, 33, -56, 11, 100, 100, 50, 56, 25, 43, -116, -12, 70, 46, -93, 68, -47, -65, 104, -92, -76, 13, 90, 65, -83, 109}));
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 17738, new byte[]{-56, 45}), com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() != 0 ? null : com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.Oo0O0o0oO0o0oOoOo0(map, false));
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(O0o0oOoOo0oOoO0o0O(o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(this.O0OoO0OoOoOo0oO0oO, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 8108, new byte[]{68, 111, 68, 32, 68, 50, 68, 42, 68, 107, 68, 51, 68, 119, 68, 104, 68, 50, 68, 48}), jSONObject)).getJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 5665, new byte[]{77, -11, 77, -16, 77, -27, 77, -16})).getJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-2117), new byte[]{103, -92, 103, -95, 103, -69, 103, -68}))));
    }

    public String detailContent(List<String> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int i = 6;
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-9564), new byte[]{83, -48}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-3286), new byte[]{-55, 20, -28, -20, -14, 0}));
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 6846, new byte[]{101, 40}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 22057, new byte[]{29, 54, 29, 120, 29, 105, 29, 112, 29, 54, 29, 111, 29, 40, 29, 54, 29, 111, 29, 118, 29, 125, 29, 54, 29, 125, 29, 124, 29, 109, 29, 120, 29, 112, 29, 117, 29, 54}) + list.get(0));
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 12691, new byte[]{20, 82}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15192), new byte[0]));
        int i2 = 8;
        JSONObject jSONObject2 = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(this.O0OoO0OoOoOo0oO0oO, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9191, new byte[]{-12, 19, -12, 93, -12, 76, -12, 85, -12, 19, -12, 74, -12, 13, -12, 19, -12, 70, -12, 69}), jSONObject)).getJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-18458), new byte[]{-121, 62, -121, 58, -121, 44, -121, 56}));
        JSONObject jSONObject3 = jSONObject2.getJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 4624, new byte[]{-4, 70, 126, 99, 63, 110, 31, -24}));
        oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.O0OoO0OoOoOo0oO0oO(oo0o0o0o0oooo0o0oo, jSONObject3.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 7080, new byte[]{82, 106, 82, 103})));
        com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.O0oOoOoO0O0O0O0o0O(oo0o0o0o0oooo0o0oo, jSONObject3.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15638, new byte[]{18, -47, 18, -33, 18, -48, 18, -39})));
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0o0oOoOo0oOoO0o0O(oo0o0o0o0oooo0o0oo, oOo0Oo0oO0Oo0O0Oo0(jSONObject3.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15967), new byte[]{127, -127, 127, -103, 127, -112}))));
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(oo0o0o0o0oooo0o0oo, jSONObject3.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1120, new byte[]{-57, -55, -57, -33, -57, -44, -57, -39, -57, -51, -57, -43, -57, -50})));
        String strO0OoO0OoOoOo0oO0oO = O0OoO0OoOoOo0oO0oO(jSONObject3.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 12102, new byte[]{52, -38, -102, 48, 77, 79, -90, -28, 83, 56})));
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0 && com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) {
            oo0o0o0o0oooo0o0oo.oO0o0O0oOoOoO0OoOo(strO0OoO0OoOoOo0oO0oO);
        }
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(oo0o0o0o0oooo0o0oo, jSONObject3.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-21999), new byte[]{110, -69, 110, -75, 110, -84, 110, -85, 110, -69})));
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo, jSONObject3.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-507), new byte[]{96, -80, 48, 1, 24, 83, -116, 107})));
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0(oo0o0o0o0oooo0o0oo, jSONObject3.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 31149, new byte[]{32, -20, 32, -2, 32, -22, 32, -17})));
        String strO0OoO0OoOoOo0oO0oO2 = O0OoO0OoOoOo0oO0oO(jSONObject3.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 26325, new byte[]{-43, -27, -43, -25, -43, -16, -43, -21, -43, -10})));
        if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) {
            oo0o0o0o0oooo0o0oo.o0OoO0o0Oo0o0o0OoO(strO0OoO0OoOoOo0oO0oO2);
        }
        com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(oo0o0o0o0oooo0o0oo, O0OoO0OoOoOo0oO0oO(jSONObject3.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 8610, new byte[]{124, 25, 124, 20, 124, 15, 124, 24, 124, 30, 124, 9, 124, 18, 124, 15}))));
        JSONArray jSONArray = jSONObject2.getJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-9310), new byte[]{121, -7, 121, -27, 121, -24, 121, -16, 121, -42, 121, -18, 121, -5, 121, -26, 121, -4, 121, -7, 121, -6}));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        while (i3 < jSONArray.length()) {
            JSONObject jSONObject4 = jSONArray.getJSONObject(i3);
            byte[] bArr = new byte[i2];
            // fill-array-data instruction
            bArr[0] = -63;
            bArr[1] = 46;
            bArr[2] = -63;
            bArr[3] = 32;
            bArr[4] = -63;
            bArr[5] = 47;
            bArr[6] = -63;
            bArr[7] = 38;
            String strOptString = jSONObject4.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-21048), bArr));
            if (i3 == 0) {
                if (strOptString.contains(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-15860), new byte[]{60, 32, 60, 127}))) {
                    byte[] bArr2 = new byte[i2];
                    // fill-array-data instruction
                    bArr2[0] = 35;
                    bArr2[1] = 68;
                    bArr2[2] = 34;
                    bArr2[3] = -17;
                    bArr2[4] = 118;
                    bArr2[5] = -121;
                    bArr2[6] = 118;
                    bArr2[7] = -8;
                    strOptString = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-27133), bArr2);
                }
            }
            arrayList2.add(strOptString);
            byte[] bArr3 = new byte[i2];
            // fill-array-data instruction
            bArr3[0] = -87;
            bArr3[1] = 100;
            bArr3[2] = -87;
            bArr3[3] = 112;
            bArr3[4] = -87;
            bArr3[5] = 109;
            bArr3[6] = -87;
            bArr3[7] = 111;
            jSONObject4.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 31846, bArr3));
            JSONArray jSONArray2 = jSONObject4.getJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-15998), new byte[]{35, -8, 35, -19, 35, -12, 35, -18, 35, -14, 35, -7, 35, -8, 35, -18}));
            ArrayList arrayList3 = new ArrayList();
            int i4 = 0;
            while (i4 < jSONArray2.length()) {
                JSONObject jSONObject5 = jSONArray2.getJSONObject(i4);
                JSONObject jSONObject6 = new JSONObject();
                byte[] bArr4 = new byte[i];
                // fill-array-data instruction
                bArr4[0] = 21;
                bArr4[1] = 57;
                bArr4[2] = 21;
                bArr4[3] = 62;
                bArr4[4] = 21;
                bArr4[5] = 32;
                String strO0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-4338), bArr4);
                byte[] bArr5 = new byte[i];
                // fill-array-data instruction
                bArr5[0] = -23;
                bArr5[1] = -29;
                bArr5[2] = -23;
                bArr5[3] = -28;
                bArr5[4] = -23;
                bArr5[5] = -6;
                jSONObject6.put(strO0O0o0OoOo0oO0oO0o, jSONObject5.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 13410, bArr5)));
                jSONObject6.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-26261), new byte[]{-77, -28}), i3 + 1);
                i4++;
                jSONObject6.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 23191, new byte[]{109, -50}), i4);
                jSONObject6.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 11073, new byte[]{-80, -30, -80, -17}), list.get(0));
                arrayList3.add(jSONObject5.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-30604), new byte[]{-122, -106, -122, -103, -122, -107, -122, -99})) + com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14362, new byte[]{-29, 36}) + com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.O0oOo0OoOo0o0o0o0o(jSONObject6.toString().getBytes(StandardCharsets.UTF_8)));
                int i5 = O0oOoOoO0O0O0O0o0O;
                if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i5, 112, 7, 1, i5) ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o()) == 0) {
                    int iOo0Oo0o0O0Oo0O0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 903623992;
                    O0oOoOoO0O0O0O0o0O = (iOo0Oo0o0O0Oo0O0O0o != 903623992 ? iOo0Oo0o0O0Oo0O0O0o != 1447084180 ? O0oOoOoO0O0O0O0o0O + 14 : ((O0oOoOoO0O0O0O0o0O + 172) & (-2)) + 148 : O0oOoOoO0O0O0O0o0O + 238) & (-2);
                }
                i = 6;
            }
            String strO0oO0oO0O0oO0O0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22062, new byte[]{9, 114});
            if (strO0oO0oO0O0oO0O0O0o == null) {
                Oo0OoO0O0o0OoO0O0o.O0OoO0OoOoOo0oO0oO("delimiter");
                return null;
            }
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList3.iterator();
            if (it.hasNext()) {
                while (true) {
                    sb.append((CharSequence) it.next());
                    if (!it.hasNext()) {
                        break;
                    }
                    sb.append((CharSequence) strO0oO0oO0O0oO0O0O0o);
                }
            }
            arrayList.add(sb.toString());
            i3++;
            if ((((O0oOoOoO0O0O0O0o0O + 1) % 2) ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO()) == 0) {
                int iO0o0o0oOoO0oOo0OoO = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-665351803);
                O0oOoOoO0O0O0O0o0O = (iO0o0o0oOoO0oOo0OoO != -1521210917 ? iO0o0o0oOoO0oOo0OoO != -665351803 ? iO0o0o0oOoO0oOo0OoO != 105298867 ? O0oOoOoO0O0O0O0o0O + 146 : ((O0oOoOoO0O0O0O0o0O + 20) & (-2)) + 22 : O0oOoOoO0O0O0O0o0O + 110 : O0oOoOoO0O0O0O0o0O + 176) & (-2);
            }
            i = 6;
            i2 = 8;
        }
        String strO0O0o0OoOo0oO0oO0o2 = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19450, new byte[]{-90, -43, -90, -43, -90, -43});
        if (strO0O0o0OoOo0oO0oO0o2 == null) {
            Oo0OoO0O0o0OoO0O0o.O0OoO0OoOoOo0oO0oO("delimiter");
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            while (true) {
                sb2.append((CharSequence) it2.next());
                if (!it2.hasNext()) {
                    break;
                }
                sb2.append((CharSequence) strO0O0o0OoOo0oO0oO0o2);
            }
        }
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(oo0o0o0o0oooo0o0oo, sb2.toString());
        String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-3803), new byte[]{-57, 114, -29, -113, -15, -15});
        if (strOO0o0o0O0O0oOoOo0o == null) {
            Oo0OoO0O0o0OoO0O0o.O0OoO0OoOoOo0oO0oO("delimiter");
            return null;
        }
        StringBuilder sb3 = new StringBuilder();
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            while (true) {
                sb3.append((CharSequence) it3.next());
                if (!it3.hasNext()) {
                    break;
                }
                sb3.append((CharSequence) strOO0o0o0O0O0oOoOo0o);
            }
        }
        com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0O0oO0O0oO0O0o0Oo(oo0o0o0o0oooo0o0oo, sb3.toString());
        return com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.OoO0oOoO0O0Oo0oO0o(oo0o0o0o0oooo0o0oo);
    }

    public String homeContent(boolean z) throws JSONException {
        JSONObject jSONObject;
        String strO0oO0oO0O0oO0O0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 4886, new byte[]{60, -52, 60, -125, 60, -111, 60, -119, 60, -56, 60, -112, 60, -44, 60, -53, 60, -125, 60, -123, 60, -124, 60, -115});
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0 && com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) {
            com.github.catvod.spider.merge.O0oOo0Oo0oO0oOo0O0.o0OoO0oO0oOoO0O0oO o0ooo0oo0oooo0o0oo = this.O0OoO0OoOoOo0oO0oO;
            o0ooo0oo0oooo0o0oo.getClass();
            jSONObject = new JSONObject(o0ooo0oo0oooo0o0oo.O0oOoOoO0O0O0O0o0O(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31257), new byte[]{63, 4, -97, -28, 79, -124}), o0ooo0oo0oooo0o0oo.O0O0o0OoOo0oO0oO0o(strO0oO0oO0O0oO0O0O0o), new byte[0], null).toString());
        } else {
            jSONObject = null;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2878, new byte[]{-34, -59, 111, 49, 55, -36, 27, -75}));
        JSONArray jSONArray = jSONObject2.getJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-24839), new byte[]{44, -92, 22, 14, -117, 86, -59, -18, -30, -92, -15, 9, 120, -35, 60, 42})).getJSONObject(0).getJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9795), new byte[]{95, -76, 95, -88, 95, -70, 95, -77, 95, -86}));
        JSONArray jSONArray2 = jSONObject2.getJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-26761), new byte[]{-123, -2, -123, -22, -123, -22, -123, -6}));
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray2.length(); i++) {
            JSONObject jSONObject3 = jSONArray2.getJSONObject(i);
            if (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15937, new byte[]{-69, 25}).equals(jSONObject3.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14644), new byte[]{53, -8, 26, -91, -115, 9, -58, -42})))) {
                arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(jSONObject3.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 15914, new byte[]{105, -26, 105, -23, 105, -12, 105, -39, 105, -11, 105, -7, 105, -13, 105, -25})), jSONObject3.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-20579), new byte[]{105, 101, 105, 121, 105, 103, 105, 126, 105, 112})), null));
            } else {
                int i2 = O0oOoOoO0O0O0O0o0O;
                if ((O0OoO0OoOoOo0oO0oO.oOoO0O0O0o0oOoOoO0(i2, 30, 7, 1, i2) ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                    int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-359491916);
                    O0oOoOoO0O0O0O0o0O = (iO0O0oO0O0oO0O0o0Oo != -359491916 ? iO0O0oO0O0oO0O0o0Oo != 1267886644 ? O0oOoOoO0O0O0O0o0O + 168 : O0oOoOoO0O0O0O0o0O + 158 : O0oOoOoO0O0O0O0o0O + 76) & (-2);
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            String strO0OoO0oO0oOoO0O0oO = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() != 0 ? null : ((com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO) obj).o0OoO0oO0oOoO0O0oO();
            linkedHashMap.put(strO0OoO0oO0oOoO0O0oO, AwInit.O0o0oOoOo0oOoO0o0O.submit(new oO0oO0oOo0oO0oO0Oo(this, strO0OoO0oO0oOoO0O0oO, 0)));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            try {
                linkedHashMap2.put((String) entry.getKey(), (List) ((Future) entry.getValue()).get());
            } catch (ExecutionException unused) {
            }
        }
        return com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0OoOo0o0oO0oO(arrayList, O0o0oOoOo0oOoO0o0O(jSONArray), linkedHashMap2);
    }

    public void init(Context context, String str) throws IllegalStateException, JSONException, NoSuchAlgorithmException, InvalidKeyException {
        int i;
        JSONObject jSONObject = this.O0o0oOoOo0oOoO0o0O;
        super.init(context, str);
        switch (109881355 ^ com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo()) {
            case -1065724163:
                i = ((O0oOoOoO0O0O0O0o0O + 244) & (-2)) + 170;
                break;
            case -608233679:
                i = ((O0oOoOoO0O0O0O0o0O + 176) & (-2)) + 232;
                break;
            case 109881355:
                i = O0oOoOoO0O0O0O0o0O + 120;
                break;
            case 526891336:
                i = O0oOoOoO0O0O0O0o0O + 108;
                break;
            case 532313683:
                i = O0oOoOoO0O0O0O0o0O + 150;
                break;
            default:
                i = O0oOoOoO0O0O0O0o0O + 56;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i & (-2);
        try {
            int iO0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-2100114732);
            if (iO0O0o0OoOo0oO0oO0o == -2100114732) {
                O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 224) & (-2);
            } else if (iO0O0o0OoOo0oO0oO0o != -351434705) {
                O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 30) & (-2);
            } else {
                O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 236) & (-2)) + 178) & (-2);
            }
            StringBuilder sb = new StringBuilder();
            byte[] bArr = {-45, -9, -23, -85, 116, -107, 58, 21};
            switch (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-206837885)) {
                case -616713180:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 6) & (-2);
                    break;
                case -206837885:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 52) & (-2);
                    break;
                case 1707979858:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 96) & (-2);
                    break;
                case 1997502639:
                    O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 10) & (-2)) + 196) & (-2);
                    break;
                default:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 76) & (-2);
                    break;
            }
            int iO0O0o0OoOo0oO0oO0o2 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-4418);
            switch (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 917485882) {
                case 328390874:
                    O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 138) & (-2)) + 14) & (-2);
                    break;
                case 917485882:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 82) & (-2);
                    break;
                case 1566590921:
                    O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 30) & (-2)) + 222) & (-2);
                    break;
                case 1580103986:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 184) & (-2);
                    break;
                case 2035866145:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 218) & (-2);
                    break;
                default:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 12) & (-2);
                    break;
            }
            String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(iO0O0o0OoOo0oO0oO0o2, bArr);
            switch (com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-445776123)) {
                case -445776123:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 116) & (-2);
                    break;
                case -388861811:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 24) & (-2);
                    break;
                case -113104711:
                    O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 198) & (-2)) + 164) & (-2);
                    break;
                case 1205333984:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 88) & (-2);
                    break;
                case 1421366287:
                    O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 178) & (-2)) + 224) & (-2);
                    break;
                default:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 222) & (-2);
                    break;
            }
            String strOptString = jSONObject.optString(strOO0o0o0O0O0oOoOo0o);
            int iO0O0o0OoOo0oO0oO0o3 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 553169865;
            if (iO0O0o0OoOo0oO0oO0o3 == 553169865) {
                O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 162) & (-2);
            } else if (iO0O0o0OoOo0oO0oO0o3 != 2084860540) {
                O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 100) & (-2);
            } else {
                O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 120) & (-2);
            }
            sb.append(strOptString);
            byte[] bArr2 = {-82, -120, -82, -23, -82, -63, -82, -119};
            switch (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 201652808) {
                case -1683400885:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 210) & (-2);
                    break;
                case -951817975:
                    O0oOoOoO0O0O0O0o0O = ((O0oOoOoO0O0O0O0o0O & (-2)) + 128) & (-2);
                    break;
                case -762078384:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 248) & (-2);
                    break;
                case -582210049:
                    O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 192) & (-2)) + 210) & (-2);
                    break;
                case 201652808:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 246) & (-2);
                    break;
                default:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 124) & (-2);
                    break;
            }
            int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19443;
            switch (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-1891720353)) {
                case -2033418438:
                    O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 62) & (-2)) + 224) & (-2);
                    break;
                case -1891720353:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 168) & (-2);
                    break;
                case -1749175114:
                    O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 38) & (-2)) + 84) & (-2);
                    break;
                case 1217911780:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 114) & (-2);
                    break;
                case 1399422713:
                    O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 200) & (-2)) + 162) & (-2);
                    break;
                default:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 6) & (-2);
                    break;
            }
            String strO0oO0oO0O0oO0O0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(iOOoO0O0O0o0oOoOoO0, bArr2);
            switch (com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 1112836880) {
                case -2134077726:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 72) & (-2);
                    break;
                case 1112836880:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 102) & (-2);
                    break;
                case 1119412096:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 212) & (-2);
                    break;
                case 1549549275:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 26) & (-2);
                    break;
                case 2097515670:
                    O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 188) & (-2)) + 130) & (-2);
                    break;
                default:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 8) & (-2);
                    break;
            }
            sb.append(strO0oO0oO0O0oO0O0O0o);
            long jCurrentTimeMillis = System.currentTimeMillis();
            switch (com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 1053983340) {
                case -1717263081:
                    O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 218) & (-2)) + 80) & (-2);
                    break;
                case -1244312030:
                    O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 194) & (-2)) + 192) & (-2);
                    break;
                case 20392669:
                    O0oOoOoO0O0O0O0o0O = (((O0oOoOoO0O0O0O0o0O + 224) & (-2)) + 224) & (-2);
                    break;
                case 1053983340:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 78) & (-2);
                    break;
                case 1759598664:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 62) & (-2);
                    break;
                default:
                    O0oOoOoO0O0O0O0o0O = (O0oOoOoO0O0O0O0o0O + 232) & (-2);
                    break;
            }
            sb.append(jCurrentTimeMillis);
            String string = sb.toString();
            String strOo0Oo0o0oOoO0O0o0o = null;
            if (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() == 0) {
                strOo0Oo0o0oOoO0O0o0o = com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(string, null, null);
            }
            if (TextUtils.isEmpty(strOo0Oo0o0oOoO0O0o0o)) {
                jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13815, new byte[]{-120, -109, -60, 18, 98, 77, -79, 107}), strOo0Oo0o0oOoO0O0o0o.trim());
            }
        } catch (JSONException unused) {
        }
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1085127817;
        O0oOoOoO0O0O0O0o0O = ((iO0O0oO0O0oO0O0o0Oo == 1082142934 || iO0O0oO0O0oO0O0o0Oo == 1085127817) ? O0oOoOoO0O0O0O0o0O + 88 : O0oOoOoO0O0O0O0o0O + 150) & (-2);
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() == 0 && com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() == 0) {
            this.O0OoO0OoOoOo0oO0oO.O0o0oOoOo0oOoO0o0O(jSONObject);
        }
    }

    public final String oOo0Oo0oO0Oo0O0Oo0(String str) {
        int i;
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-1768648449);
        O0oOoOoO0O0O0O0o0O = (iOOoO0O0O0o0oOoOoO0 != -1768648449 ? iOOoO0O0O0o0oOoOoO0 != 1481442335 ? O0oOoOoO0O0O0O0o0O + 12 : ((O0oOoOoO0O0O0O0o0O + 192) & (-2)) + 90 : O0oOoOoO0O0O0O0o0O + 236) & (-2);
        int iO0O0oO0O0oO0O0o0Oo = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1998445687);
        O0oOoOoO0O0O0O0o0O = (iO0O0oO0O0oO0O0o0Oo != -1998445687 ? iO0O0oO0O0oO0O0o0Oo != 2085685219 ? O0oOoOoO0O0O0O0o0O + 16 : O0oOoOoO0O0O0O0o0O + 132 : O0oOoOoO0O0O0O0o0O + 242) & (-2);
        byte[] bArr = {7, -122, 7, -101, 7, -104, 7, -99};
        int iOo0Oo0o0O0Oo0O0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 19620;
        int iOOoO0O0O0o0oOoOoO02 = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-418138294);
        O0oOoOoO0O0O0O0o0O = (iOOoO0O0O0o0oOoOoO02 != -1754636685 ? iOOoO0O0O0o0oOoOoO02 != -418138294 ? iOOoO0O0O0o0oOoOoO02 != -266986339 ? O0oOoOoO0O0O0O0o0O + 120 : ((O0oOoOoO0O0O0O0o0O + 204) & (-2)) + 42 : O0oOoOoO0O0O0O0o0O + 148 : O0oOoOoO0O0O0O0o0O + 210) & (-2);
        String strO0oO0oO0O0oO0O0O0o = com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(iOo0Oo0o0O0Oo0O0O0o, bArr);
        switch ((-1086945821) ^ com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o()) {
            case -1086945821:
                i = O0oOoOoO0O0O0O0o0O + 134;
                break;
            case 926310105:
                i = ((O0oOoOoO0O0O0O0o0O + 148) & (-2)) + 56;
                break;
            case 1263273715:
                i = O0oOoOoO0O0O0O0o0O + 106;
                break;
            case 1477661352:
                i = ((O0oOoOoO0O0O0O0o0O + 210) & (-2)) + 90;
                break;
            default:
                i = O0oOoOoO0O0O0O0o0O + 38;
                break;
        }
        O0oOoOoO0O0O0O0o0O = i & (-2);
        if (str.startsWith(strO0oO0oO0O0oO0O0O0o)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        byte[] bArr2 = {86, 73, 86, 79, 86, 80, 86, 86};
        int iO0O0o0OoOo0oO0oO0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-942009138);
        O0oOoOoO0O0O0O0o0O = (iO0O0o0OoOo0oO0oO0o != -942009138 ? iO0O0o0OoOo0oO0oO0o != 865448270 ? O0oOoOoO0O0O0O0o0O + 150 : ((O0oOoOoO0O0O0O0o0O + 192) & (-2)) + 250 : O0oOoOoO0O0O0O0o0O + 4) & (-2);
        sb.append(this.O0o0oOoOo0oOoO0o0O.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-17269), bArr2)));
        sb.append(str);
        return sb.toString();
    }

    public String playerContent(String str, String str2, List<String> list) throws JSONException {
        JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.O0OoO0OoOoOo0oO0oO(str2));
        String strOptString = jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14926), new byte[]{71, -48, 71, -41, 71, -55}));
        boolean zFind = false;
        if (com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() == 0 && com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() == 0) {
            String[] strArr = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO;
            if (!strOptString.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-21843), new byte[]{22, 17, 22, 22, 22, 8, 22, 89, 22, 12, 22, 16, 22, 16, 22, 20}))) {
                if (!strOptString.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 17962, new byte[]{11, 20, 11, 80, 11, 73}))) {
                    if (!strOptString.contains(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-24366), new byte[]{24, -46, -116, 29, -58, 76, 99, 108}))) {
                        if (!strOptString.contains(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 6464, new byte[]{-128, -64, -128, -122, -128, -102, -128, -125, -128, -126}))) {
                            zFind = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO.matcher(strOptString).find();
                        }
                    }
                }
            }
        }
        if (zFind) {
            return com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0O0o0oO0o0oOoOo0(com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(), strOptString));
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 29911, new byte[]{-61, -49}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1003), new byte[]{-15, -124, -8, -92, 124, 36}));
        jSONObject2.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 9177, new byte[]{-120, 114}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-14961), new byte[]{61, -73, 61, -7, 61, -24, 61, -15, 61, -73, 61, -18, 61, -87, 61, -73, 61, -18, 61, -9, 61, -4, 61, -73, 61, -24, 61, -12, 61, -7, 61, -31, 61, -73}) + jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 948, new byte[]{104, 9, 104, 5})) + com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-25362), new byte[]{-90, 100}) + jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-25744), new byte[]{39, 120})) + com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-8955), new byte[]{-15, 69}) + jSONObject.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ 11413, new byte[]{31, 32})));
        JSONObject jSONObject3 = o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(this.O0OoO0OoOoOo0oO0oO, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 9516, new byte[]{-37, -87, -19, -94, -10, -111, 123, 25, -67, -105, 94, -86, 47, 95, -105, -104, -53, -95, 101, -108}), jSONObject2)).getJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ (-4802), new byte[]{119, 28, 119, 25, 119, 12, 119, 25})).getJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 12550, new byte[]{36, -99, 36, -120, 36, -111, 36, -117, 36, -105, 36, -100, 36, -99}));
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0OO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.o0o0o0oOoOo0Oo0OoO.oOo0Oo0oO0Oo0O0Oo0.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0O0O0O0oOoO0O0Oo(), jSONObject3.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o() ^ 6427, new byte[]{44, -113, 44, -119, 44, -108})));
        Map map = (Map) (com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() != 0 ? null : O0O0o0OoOo0oO0oO0o.oO0o0O0O0o0o0oOo0o(jSONObject3.optString(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 24623, new byte[]{61, 84, 61, 88, 61, 95, 61, 91, 61, 93, 61, 75, 61, 73})), Map.class));
        if (map != null) {
            com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(o0oOoOoO0O0O0O0o0OO0o0oO0o0O0O0OoOo0, map);
        }
        return com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0O0o0oO0o0oOoOo0(o0oOoOoO0O0O0O0o0OO0o0oO0o0O0O0OoOo0);
    }

    public String searchContent(String str, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-29694), new byte[]{116, -92}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-11445), new byte[]{-71, 121, -71, 122, -71, 104}));
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-21054), new byte[]{-43, 58}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 22433, new byte[]{12, -67, 12, -13, 12, -30, 12, -5, 12, -67, 12, -28, 12, -93, 12, -67, 12, -31, 12, -9, 12, -13, 12, -32, 12, -15, 12, -6}));
        jSONObject.put(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-1308), new byte[]{3, -52}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 14211, new byte[]{125, -88, -66, -106, 95, 77}) + com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(str) + com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 25068, new byte[]{-70, -38, -70, -115, -70, -97, -70, -104, -70, -99, -70, -60, -70, -53}));
        return com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.o0OoOoOo0O0OoOoOo0(O0o0oOoOo0oOoO0o0O(o0OoO0oO0oOoO0O0oO(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0OoO0o0Oo0o0o0OoO(this.O0OoO0OoOoOo0oO0oO, com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 15225, new byte[]{-48, -68, -48, -14, -48, -29, -48, -6, -48, -68, -48, -27, -48, -94, -48, -68, -48, -23, -48, -22}), jSONObject)).getJSONObject(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.O0O0o0OoOo0oO0oO0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-21730), new byte[]{113, -80, 113, -75, 113, -96, 113, -75})).getJSONArray(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0oO0oO0O0oO0O0O0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.Oo0Oo0o0O0Oo0O0O0o() ^ (-16367), new byte[]{30, 46, 30, 42, 30, 51, 30, 53}))));
    }
}
