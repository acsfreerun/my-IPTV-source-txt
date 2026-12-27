package com.github.catvod.spider;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.github.catvod.crawler.Spider;
import com.github.catvod.spider.merge.O0OoO0o0o0oOo0oO0O.O0OoO0OoOoOo0oO0oO;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.O0oOoOoO0O0O0O0o0O;
import com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.oO0O0O0O0oOoO0O0Oo;
import com.github.catvod.spider.merge.OoO0oO0O0oO0O0oO0o.O0O0o0OoOo0oO0oO0o;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4b8e28f4013653a2bc1b52ad3b87ce144fc768d26f6b4e7e723be74fb7545e32 */
/* loaded from: D:\z工作\爬虫\测试\aowu-source-work\aowu-real-classes.dex */
public class DMqingk extends Spider {
    public String O0OoO0OoOoOo0oO0oO;
    public final String O0o0oOoOo0oOoO0o0O;
    public final HashMap O0oOoOoO0O0O0O0o0O;

    public DMqingk() {
        com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-14643), new byte[]{-76, -3, 90, 62, -83, 81, -42, -30, 107, 58, 53, -98, 26, -3, 13, 70, -122, -43, 67, 42, -95, -60, 80, -8, -88, 24, -44, 90, -22, 104, -11, 108, -6, -24, -3, 42, -2, -113, 127, 51, 63, -53});
        this.O0OoO0OoOoOo0oO0oO = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.OoO0O0OoOo0oOoO0Oo(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-14863), new byte[]{-37, -51, -37, -59, -37, -38, -37, -63, -37, -14, -37, -56, -37, -58, -37, -54}));
        this.O0o0oOoOo0oOoO0o0O = UUID.randomUUID().toString().replace(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-1210), new byte[]{-117, 78}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-156), new byte[0]));
        this.O0oOoOoO0O0O0O0o0O = new HashMap();
    }

    public static ArrayList o0OoO0oO0oOoO0O0oO(JSONArray jSONArray) throws IllegalAccessException, JSONException, ClassNotFoundException, IllegalArgumentException {
        com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < jSONArray.length()) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
            if (!com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0o0o0O0O0OoO0oOo0(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 16503, new byte[]{-73, 31, -73, 10, -73, 12, -73, 24})))) {
                oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-32697), new byte[]{-24, -78, -24, -65})));
                oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 22201, new byte[]{119, 75, 59, -10, -99, -69, -50, -117, -25, 22})));
                oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9561, new byte[]{46, -33, -105, 49, 75, -39, 37, -78, 18, -103})));
                String strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 13693, new byte[]{-42, -8, -42, -1, -42, -22, -42, -1, -42, -2, -42, -8, -42, -33, -42, -18, -42, -13, -42, -1}));
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 27651, new byte[]{105, 100, 105, 104, 105, 126, 105, 110, 105, 127, 105, 121, 105, 75, 105, 127, 105, 105, 105, 114, 105, 109, 105, 103, 105, 97, 105, 73, 105, 103, 105, 101, 105, 125, 105, 117}));
                }
                oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(strOptString);
                arrayList.add(oo0o0o0o0oooo0o0oo);
            }
            i++;
            if ((27 ^ com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0()) == 0) {
                com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo();
            }
        }
        return arrayList;
    }

    public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) throws JSONException {
        HashMap map2 = new HashMap();
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 21295, new byte[]{-29, -127, 113, -103, 56, -101, -100, 27}), str2);
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 25945, new byte[]{-44, 51, -44, 40, -44, 56, -44, 38}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-23556), new byte[]{-67, 21, -67, 23}));
        map2.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-30154), new byte[]{0, -37, 0, -48, 0, -33, 0, -36, 0, -46, 0, -37, 0, -38}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-7659), new byte[]{46, 57, 46, 63, 46, 56, 46, 40}));
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 9347, new byte[]{116, 35, 58, 71, 29, 102, -114, -2, -57, 8, 99, -51, -79, -75, -40, -115}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13729, new byte[]{110, 58, 110, 55, 110, 34, 110, 51, 110, 37, 110, 34}));
        map2.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12329), new byte[]{-99, -24, -99, -11, -99, -21, -99, -20, -99, -37, -99, -5, -99, -18, -99, -1}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 3021, new byte[]{45, -84, -106, -98, -53, 3, 101, -34}));
        map2.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 13375, new byte[]{-64, 125, 96, 110, -80, 115, 88, 102, -84, 102, -42, 111, 107, 114, 53, -7, 26, -119, 13, 4}), str);
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(o0OoO0oO0oOoO0O0oO(new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 25801, new byte[]{-11, -69, -11, -90, -11, -91, -11, -96, -11, -92, -11, -20, -11, -6, -11, -5, -11, -70, -11, -86, -11, -80, -11, -10, -11, -84, -11, -79, -11, -81, -11, -67, -11, -83, -11, -85, -11, -17, -11, -93, -11, -92, -11, -23, -11, -74, -11, -85, -11, -71, -11, -85, -11, -89, -11, -95, -11, -30, -11, -83, -11, -96, -11, -65, -11, -36, -11, -109, -11, -127, -11, -103, -11, -40, -11, -128, -11, -100, -11, -112, -11, -98, -11, -107}), map2, oOo0Oo0oO0Oo0O0Oo0())).getJSONObject(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-24587), new byte[]{-109, 50, -109, 55, -109, 34, -109, 55})).getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 1514, new byte[]{-56, 15, -56, 24, -56, 30, -56, 18, -56, 15, -56, 25, -56, 14}))));
    }

    public String detailContent(List<String> list) throws JSONException, IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        StringBuilder sb = new StringBuilder();
        sb.append(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 30742, new byte[]{-49, 46, -25, -41, 115, -91, -71, -104, 92, -121, 46, 64, 23, 18, 11, -79, 5, -82, -126, -105, -63, 26, 96, -105, -80, 47, 88, 65, -84, 101, 86, 106, 43, 107, 21, -21, 10, -17, -123, 3, -62, -45, -31, 119, -16, -33, -8, 57, -4, 89, -2, 116, 127, 100, -65, -20, 95, -17, 47, -126, 23, -99, -117, -117, 69, -45, -94, -97, -47, 15, 104, -42, 52, 112, -102, 89, 77, 126, 38, -17, 19, 32, 9, -51, -124, -2}));
        sb.append(list.get(0));
        JSONObject jSONObject = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(O0OoO0OoOoOo0oO0oO.oO0o0o0O0O0oOoOo0o(new byte[]{-24, -85, -12, 50, 122, 77, 61, 113, 30, -15, -113, 105, -57, -46, -29, -80, -15, -113, 120, -111}, com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 14609, sb), null, oOo0Oo0oO0Oo0O0Oo0())).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 22908, new byte[]{-75, -74, 90, -120, -83, 0, 86, -37}));
        JSONObject jSONObject2 = jSONObject.getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 1215, new byte[]{-40, 10, -20, 82, -10, 111, 123, 108, -67, -17, -34, -81}));
        oO0O0O0O0oOoO0O0Oo oo0o0o0o0oooo0o0oo = new oO0O0O0O0oOoO0O0Oo();
        oo0o0o0o0oooo0o0oo.OoO0oOoO0O0Oo0oO0o(jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-5811), new byte[]{-113, 37, -113, 41})));
        oo0o0o0o0oooo0o0oo.oO0o0o0O0O0oOoOo0o(jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 4724, new byte[]{-104, 105, -52, 103, 102, 115, 51, 111, -103, -28})));
        oo0o0o0o0oooo0o0oo.o0Oo0o0O0o0o0o0O0o(jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 768, new byte[]{100, -43, 50, 52, 25, 91, 12, -13, -122, 57})));
        oo0o0o0o0oooo0o0oo.oO0oO0oOo0oO0oO0Oo(jSONObject2.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-13507), new byte[]{87, 68, 87, 67, 87, 86, 87, 67, 87, 66, 87, 68, 87, 99, 87, 82, 87, 79, 87, 67})));
        oo0o0o0o0oooo0o0oo.oO0o0O0oOoOoO0OoOo(jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 10206, new byte[]{-104, 54, -104, 34, -104, 39, -104, 50})));
        oo0o0o0o0oooo0o0oo.o0O0oO0O0oO0O0o0Oo(jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-29559), new byte[]{98, 48, 98, 55, 98, 44, 98, 45, 98, 38, 98, 52, 98, 60})));
        oo0o0o0o0oooo0o0oo.o0o0o0O0O0OoO0oOo0(jSONObject2.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-11729), new byte[]{-36, -119, -18, 29, 119, 93, -69, -20})));
        oo0o0o0o0oooo0o0oo.o0o0o0OoOo0o0oO0oO(jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 14783, new byte[]{68, 126, 68, 108, 68, 120, 68, 125})));
        oo0o0o0o0oooo0o0oo.o0OoOoOo0O0OoOoOo0(jSONObject2.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-27476), new byte[]{48, 50, 48, 62, 48, 38, 48, 48, 48, 49, 48, 39, 48, 63, 48, 35})));
        JSONArray jSONArray = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-9962), new byte[]{19, 93, 19, 72, 19, 81, 19, 75, 19, 87, 19, 92, 19, 93, 19, 75}));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < jSONArray.length()) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i);
            arrayList.add(jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-17174), new byte[]{-114, 123, -114, 102, -114, 123, -114, 99, -114, 106})) + com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 23730, new byte[]{59, -4}) + jSONObject3.optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-31291), new byte[]{-23, 55, -23, 34, -23, 59, -23, 33, -23, 61, -23, 54, -23, 55, -23, 27, -23, 54})));
            i++;
            if ((63 ^ com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O()) == 0) {
                com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();
            }
        }
        JSONArray jSONArray2 = jSONObject.getJSONArray(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 13070, new byte[]{-14, -15, -7, 44, 124, -63, -66, 41, 95, 100, 47, -3, -105, -92, -53, -128, -27, -127}));
        HashMap map = this.O0oOoOoO0O0O0O0o0O;
        map.clear();
        ArrayList arrayList2 = new ArrayList();
        int length = jSONArray2.length();
        for (int i2 = 0; i2 < length; i2++) {
            String strOptString = jSONArray2.getJSONObject(i2).optString(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-15096), new byte[]{51, 125, 51, 113, 51, 122, 51, 123}));
            String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-17371), new byte[]{91, -61, -121, -74, 88, -118, 68, 38});
            if (length != 1) {
                strO0o0oO0o0O0O0OoOo0 = String.format(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26073, new byte[]{-97, -61, 67, -73, -100, -120, -128, 37, -50, -83, -50, -85, -50, -66, -50, -68, -50, -22}), Integer.valueOf(i2 + 1));
            }
            map.put(strO0o0oO0o0O0O0OoOo0, strOptString);
            arrayList2.add(strO0o0oO0o0O0O0OoOo0);
        }
        oo0o0o0o0oooo0o0oo.O0oOoO0O0Oo0OoOo0o(TextUtils.join(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 19189, new byte[]{53, 38}), arrayList));
        oo0o0o0o0oooo0o0oo.oO0OoOoO0o0Oo0Oo0o(TextUtils.join(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4175), new byte[]{107, -42, 107, -42, 107, -42}), arrayList2));
        return O0oOoOoO0O0O0O0o0O.O0oOo0OoOo0o0o0o0o(oo0o0o0o0oooo0o0oo);
    }

    public String homeContent(boolean z) throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0oOoO0O0Oo0OoOo0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 2671, O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(79, "똺孝균횺\ueb16\uf588\ufaf6絃뻗弫⿄៸讘얚\ue288焜㣐鰶츁杴㏨᧪\u0c91蘞䍊⇽Ⴀࠎ萞䉺Ⅱჵ衬쑀扠ㅡ颫찡晀㍤᧭貣옍\ue343燡룣尒⹁\u177c௩\u05f9芗䄈\u20c8္\u085d萪䉽Ⅼღࠤ葏숶慧냪\ud82e汘㙕᭦跥욠挍㇕颼챑\ue642獩㧸鲣")), null, oOo0Oo0oO0Oo0O0Oo0())).getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-12276), new byte[]{46, 84, 46, 81, 46, 68, 46, 81}));
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            arrayList.add(new com.github.catvod.spider.merge.O0oOo0OoOo0o0o0o0o.o0OoO0oO0oOoO0O0oO(jSONObject.optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 13267, new byte[]{-81, -122, 87, -109})), jSONObject.optString(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 10485, new byte[]{-63, 25, -63, 23, -63, 24, -63, 17})), null));
        }
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(arrayList);
    }

    public void init(Context context, String str) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        super.init(context, str);
        com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
        String str2 = this.O0OoO0OoOoOo0oO0oO;
        com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O();
        if (TextUtils.isEmpty(str2)) {
            StringBuilder sb = new StringBuilder();
            int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 18166;
            com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o();
            String strO0o0oO0o0O0O0OoOo0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iOOoO0O0O0o0oOoOoO0, new byte[]{-87, -37, -87, -58, -87, -40, -87, -54, -87, -62, -87, -60, -87, -125});
            com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();
            sb.append(strO0o0oO0o0O0O0OoOo0);
            com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o();
            byte[] bArr = new byte[24];
            new SecureRandom().nextBytes(bArr);
            com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O();
            String[] strArr = com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.o0OoO0oO0oOoO0O0oO;
            String strEncodeToString = Base64.encodeToString(bArr, 10);
            com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
            String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 1800, new byte[]{110, -117});
            com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0();
            String strOO0o0o0O0O0oOoOo0o = com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 231, new byte[0]);
            com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
            sb.append(strEncodeToString.replace(strOO0o0O0O0o0o0oOo0o, strOO0o0o0O0O0oOoOo0o));
            this.O0OoO0OoOoOo0oO0oO = sb.toString();
            com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.o0OoO0oO0oOoO0O0oO.oOo0oOoOo0Oo0Oo0O0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 23089, new byte[]{59, 50, 59, 58, 59, 37, 59, 62, 59, 13, 59, 55, 59, 57, 59, 53}), this.O0OoO0OoOoOo0oO0oO);
        }
    }

    public final HashMap oOo0Oo0oO0Oo0O0Oo0() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        HashMap map = new HashMap();
        com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O();
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-2722), new byte[]{-66, 26, 95, 68, -81, -2, 87, -65, -85, -53, 85, -110, 42, -98, -107, 25, -54, -48, -27, 43}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-17553), new byte[]{-88, 125, -44, 125, 106, 124, 53, 115, 26, -84, -115, 114, -58, -114, -29, 97, 113, -103, 56, -12, -100, 66, 78, 81, -89, 123, -45, -1, -23, -78, -12, -39, 122, 24, 61, 87, 30, -75}));
        int iOOoO0O0O0o0oOoOoO0 = com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 19491;
        com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(iOOoO0O0O0o0oOoOoO0, new byte[]{9, 16, 9, 68, 9, 25, 9, 4, 9, 30, 9, 12, 9, 0, 9, 6, 9, 77, 9, 0, 9, 18, 9, 19, 9, 73, 9, 19, 9, 3, 9, 21, 9, 11, 9, 16, 9, 21, 9, 21}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 26149, new byte[]{53, 68, 53, 91, 53, 68, 53, 91, 53, 68, 53, 94, 53, 67}));
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o();
        int iO0o0oOoOo0oOoO0o0O = com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28780);
        com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
        String strOO0o0O0O0o0o0oOo0o = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(iO0o0oOoOo0oOoO0o0O, new byte[]{-55, 8, -28, -107, 114, 47, 57, 65, -100, -27, 78, 42, 39, 75, -109, -5, 73, -28, 36, -123, 18, 2, -119, 73, -60, -79, 98, 62, 49, 70, -104, -16, -52, 34, 102, 69, 51, 117, 25, -20});
        com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO();
        String strOO0o0O0O0o0o0oOo0o2 = com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-28690), new byte[]{-77, 46, -39, -55, 108, -66, -74, 71, -37, 71, 109, -11, -74, -65, -37, 7, 109, -35, 54, -80, 27, 66, -115, -41, 70, -85, 35, 29});
        com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o();
        map.put(strOO0o0O0O0o0o0oOo0o, strOO0o0O0O0o0o0oOo0o2);
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-11662), new byte[]{-54, 125, -54, 41, -54, 116, -54, 105, -54, 115, -54, 97, -54, 109, -54, 107, -54, 32, -54, 109, -54, 107, -54, 35, -54, 121, -54, 122, -54, 100, -54, 124, -54, 124, -54, 112, -54, 114, -54, 100}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-5508), new byte[]{-109, -103, 73, -103, -92, -106, 82, 27, -87, 86, -44, -6}));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 1418, new byte[]{18, 42, 18, 126, 18, 35, 18, 62, 18, 36, 18, 54, 18, 58, 18, 60, 18, 119, 18, 41, 18, 49, 18, 42, 18, 53, 18, 114, 18, 58, 18, 49, 18, 35, 18, 36, 18, 51}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-8304), new byte[]{3, -110, 3, -110, 3, -112, 3, -102}));
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-13899), new byte[]{-53, 69, 101, -4, -78, -89, 89, 16, 44, -41, -106, 55, 75, 88, -91, -69, -46, -65, 105, 28, -76, -62, -38, 60}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-4037), new byte[]{-39, -71, -20, -100, -10, 6, 123, 87, -67, -12, -34, -83, 111, 6, -73, -57, 91, -80, 45, -125, -106, -104, 75, 84, -91, -41, 82, -83, 41, 0, 20, -39}));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 28098, new byte[]{-22, -78, -22, -26, -22, -69, -22, -90, -22, -68, -22, -82, -22, -94, -22, -92, -22, -17, -22, -79, -22, -87, -22, -78, -22, -83, -22, -22, -22, -88, -22, -96, -22, -84, -22, -66, -22, -76}), com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ (-2150), new byte[]{37, -121, 37, -122, 37, -101, 37, -124, 37, -120, 37, -123}));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 21319, new byte[]{-60, 5, -60, 80, -60, 14, -60, 18, -60, 15, -60, 28, -60, 19, -60, 20, -60, 80, -60, 13, -60, 17, -60, 28, -60, 9, -60, 27, -60, 18, -60, 15, -60, 16}), com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ 4255, new byte[]{114, 11, 57, 91, -100, -2, -50, 63, -25, 73, 115, -6, -71, -83}));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-22408), new byte[]{-66, -52, -66, -103, -66, -57, -66, -37, -66, -58, -66, -43, -66, -38, -66, -35, -66, -103, -66, -45, -66, -63, -66, -47, -66, -57, -66, -64, -66, -103, -66, -33, -66, -47, -66, -51}), this.O0o0oOoOo0oOoO0o0O);
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ (-31305), new byte[]{23, 23, 23, 67, 23, 30, 23, 3, 23, 25, 23, 11, 23, 7, 23, 1, 23, 74, 23, 2, 23, 0, 23, 18, 23, 10, 23, 1, 23, 4, 23, 77, 23, 22, 23, 26}), this.O0OoO0OoOoOo0oO0oO);
        return map;
    }

    public String playerContent(String str, String str2, List<String> list) throws JSONException {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0o0o0oOoO0oOo0OoO() ^ 21292, new byte[]{8, 11, 8, 61, 8, 61, 8, 63, 8, 47, 8, 57, 8, 45}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-8873), new byte[]{-113, 86, -113, 75, -113, 72, -113, 77, -113, 73, -113, 1, -113, 23, -113, 22, -113, 65, -113, 64, -113, 67, -113, 27, -113, 65, -113, 92, -113, 66, -113, 80, -113, 64, -113, 70, -113, 2, -113, 67, -113, 79, -113, 95, -113, 7}));
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 23810, new byte[]{64, 113, 64, 87, 64, 65, 64, 86, 64, 9, 64, 101, 64, 67, 64, 65, 64, 74, 64, 80}), com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-28271), O0OoO0OoOoOo0oO0oO.o0OoO0o0Oo0o0o0OoO(125, "\u05ffל\u05caטךכו֚֏֕ֈ֖֙רוד׆\u05ccחגֆשװօ֛֛ֆ֙֕֏\u05fbׄ\u05fcֶ֥֤֪ׯֳֻ֢֡יש\u05ee׳\u05f9\u05caקס\u05cbרײֱֶׇֻֽֿ֥֧ׅ֦֮֨־ּםז֛֝֞֟כֿ֜֝֔֓הׂ֠ֈ֓։֊ց\u05caכןאׇמׁל׃ע׳փְְֶּ֦\u05f5\u05ee\u05eb\u05eeװ\u05ecת\u05fdև֧֧\u05ee\u05f7׳\u05fc\u05eb\u05faץ\u05f8ק\u05fe")));
        StringBuilder sb = new StringBuilder();
        O0OoO0OoOoOo0oO0oO.o0Oo0oO0o0oO0OoO0o(new byte[]{35, -57, 17, -93, 8, -97, -124, 5, -62, 73, 97, 39, -80, -95, 88, 104, 44, 66, 22, 97, -117, 97, -59, -86, -30, -79, 113, 14, 56, -62, -100, 57, -50, 66, -25, 127, -13, -91, 121, -90, 60, -127, -98, 94, 79, 75, 39, -13, 19, -68, 9, -122, -124, -99, 66, 16, -95, 17, -48, -3, 104, 34, -76, 84, -38, 60, -19, 104, 118, -12, -69, 43, 93, -114, 46, -90, 23, 1, 11, -48, 5, -65, -126, -126, 65, 89, 32, -34, -112, 45, -56, 71, -28, 100, 114, 100, 57, 97, 28, -25, 14, 110}, com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25078, sb, str2);
        sb.append(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-12108), new byte[]{94, -90, 94, -7, 94, -27, 94, -24, 94, -16, 94, -74, 94, -27, 94, -32, 94, -25, 94, -20, 94, -54, 94, -26, 94, -19, 94, -20, 94, -76, 94, -24, 94, -25, 94, -32, 94, -28, 94, -20, 94, -42, 94, -29, 94, -7, 94, -42, 94, -28, 94, -70, 94, -4, 94, -79}));
        String strOptString = new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(sb.toString(), null, map)).getJSONObject(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 25323, new byte[]{63, 70, -97, -16, -49, -68, -25, -123})).optString(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-32254), new byte[]{89, -58, 44, -73, 22, 12, 11, 79, 5, -50, 2, -65, -127, 10}));
        O0oOoOoO0O0O0O0o0O o0oOoOoO0O0O0O0o0O = new O0oOoOoO0O0O0O0o0O();
        o0oOoOoO0O0O0O0o0O.o0o0o0O0O0OoO0oOo0(strOptString);
        o0oOoOoO0O0O0O0o0O.oO0o0O0O0o0o0oOo0o(map);
        return o0oOoOoO0O0O0O0o0O.toString();
    }

    public String searchContent(String str, boolean z) {
        HashMap map = new HashMap();
        map.put(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ (-4803), new byte[]{113, 16, 113, 30, 113, 2, 113, 12, 113, 20, 113, 9, 113, 31}), com.github.catvod.spider.merge.oOoO0Oo0o0O0o0o0o0.oO0O0O0O0oOoO0O0Oo.O0OoO0OoOoOo0oO0oO(str));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-12341), new byte[]{-91, -12, -91, -23, -91, -9, -91, -16, -91, -50, -91, -19, -91, -27, -91, -27}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-12895), new byte[]{115, -101, 115, -115, 115, -121, 115, -113, 115, -101, 115, -115, 115, -127, 115, -115, 115, -124, 115, -65, 115, -109, 115, -115, 115, -107, 115, -111, 115, -117, 115, -121, 115, -117}));
        map.put(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.O0o0oOoOo0oOoO0o0O() ^ 6507, new byte[]{-52, -26, -52, -30, -52, -27, -52, -32, -52, -6}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ (-22903), new byte[]{72, 34, 72, 39}));
        map.put(com.github.catvod.spider.merge.O0oOoOoO0O0O0O0o0O.o0OoO0oO0oOoO0O0oO.oO0o0O0O0o0o0oOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-2200), new byte[]{9, 25, 4, -35, -126, 59, -63, 93, -32, -14, 112, 63}), com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.o0o0oO0o0O0O0OoOo0(com.github.catvod.spider.merge.Oo0O0o0oO0o0oOoOo0.o0OoO0oO0oOoO0O0oO.o0Oo0o0O0o0o0o0O0o() ^ 26215, new byte[]{-85, 72}));
        return O0oOoOoO0O0O0O0o0O.O0oOoO0O0Oo0OoOo0o(o0OoO0oO0oOoO0O0oO(new JSONObject(O0O0o0OoOo0oO0oO0o.Oo0Oo0o0oOoO0O0o0o(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.Oo0Oo0o0O0Oo0O0O0o.o0OoO0oO0oOoO0O0oO.o0O0oO0O0oO0O0o0Oo() ^ 6080, new byte[]{-114, 27, -114, 7, -114, 7, -114, 3, -114, 0, -114, 73, -114, 92, -114, 92, -114, 18, -114, 3, -114, 26, -114, 93, -114, 0, -114, 28, -114, 1, -114, 18, -114, 29, -114, 26, -114, 93, -114, 16, -114, 16, -114, 92, -114, 0, -114, 28, -114, 1, -114, 18, -114, 29, -114, 26, -114, 94, -114, 16, -114, 30, -114, 0, -114, 92, -114, 18, -114, 3, -114, 26, -114, 92, -114, 5, -114, 26, -114, 23, -114, 22, -114, 28, -114, 92, -114, 0, -114, 22, -114, 18, -114, 1, -114, 16, -114, 27}), map, oOo0Oo0oO0Oo0O0Oo0())).getJSONArray(com.github.catvod.spider.merge.O0OoO0OoOoOo0oO0oO.o0OoO0oO0oOoO0O0oO.oO0o0o0O0O0oOoOo0o(com.github.catvod.spider.merge.O0o0oOoOo0oOoO0o0O.o0OoO0oO0oOoO0O0oO.oOoO0O0O0o0oOoOoO0() ^ (-10174), new byte[]{-70, 10, -70, 15, -70, 26, -70, 15}))));
    }
}
